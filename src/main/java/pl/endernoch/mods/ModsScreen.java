package pl.endernoch.mods;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.tabs.GridLayoutTab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import pl.endernoch.optionsicon.BundleRestart;

/**
 * One tab per mod, in the look of the game's own tabbed screens (Create World, Statistics): at the top of
 * each tab the switch that turns the mod on or off, under it the mod's own settings.
 */
public class ModsScreen extends OptionsSubScreen {
	/** The tab that was open last, so the screen opens on it again. */
	private static int lastTab;

	private final TabManager tabManager = new TabManager(widget -> this.addRenderableWidget(widget), widget -> this.removeWidget(widget));
	private final List<ModuleTab> tabs = new ArrayList<>();
	private WideTabBar tabBar;
	private Button restartButton;

	public ModsScreen(Screen parent) {
		super(parent, Minecraft.getInstance().options, Component.translatable("endernoch-mods.title"));
	}

	@Override
	protected void init() {
		this.tabs.clear();
		for (Module module : Module.values()) {
			this.tabs.add(new ModuleTab(module));
		}
		this.tabBar = WideTabBar.of(this.tabManager, this.width, this.tabs);
		this.addRenderableWidget(this.tabBar);

		LinearLayout footer = this.layout.addToFooter(LinearLayout.horizontal().spacing(8));
		if (BundleConfig.isActive(Module.OPTIONS_ICON)) {
			// Options Icon's Restart Game, so a mod turned on or off works straight away.
			this.restartButton = footer.addChild(Button.builder(Component.translatable("options-icon.restart"), button -> this.restart())
				.width(150)
				.build());
			footer.addChild(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose()).width(150).build());
		} else {
			this.restartButton = null;
			footer.addChild(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose()).width(200).build());
		}
		this.layout.visitWidgets(widget -> {
			widget.setTabOrderGroup(1);
			this.addRenderableWidget(widget);
		});
		this.updateRestartButton();
		this.tabBar.selectTab(Math.clamp(lastTab, 0, this.tabs.size() - 1), false);
		this.repositionElements();
	}

	/** Not used: each tab has a list of its own (see {@link ModuleTab}). */
	@Override
	protected void addOptions() {
	}

	private void updateRestartButton() {
		if (this.restartButton == null) {
			return;
		}
		boolean needed = BundleConfig.restartNeeded();
		boolean inWorld = this.minecraft != null && this.minecraft.level != null;
		this.restartButton.active = needed && !inWorld;
		this.restartButton.setTooltip(Tooltip.create(Component.translatable(
			!needed ? "endernoch-mods.restart.not_needed"
				: inWorld ? "endernoch-mods.restart.in_world"
				: "endernoch-mods.restart.needed")));
	}

	private void restart() {
		this.saveAll();
		BundleRestart.restart();
	}

	@Override
	protected void repositionElements() {
		if (this.tabBar == null) {
			return;
		}
		this.tabBar.arrangeElements(this.width);
		int top = this.tabBar.getRectangle().bottom();
		ScreenRectangle area = new ScreenRectangle(0, top, this.width, this.height - this.layout.getFooterHeight() - top);
		this.layout.setHeaderHeight(top);
		this.layout.arrangeElements();
		this.tabManager.setTabArea(area);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		return this.tabBar != null && this.tabBar.keyPressed(event) || super.keyPressed(event);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
		super.extractRenderState(graphics, mouseX, mouseY, a);
		graphics.blit(RenderPipelines.GUI_TEXTURED, Screen.FOOTER_SEPARATOR, 0, this.height - this.layout.getFooterHeight(), 0.0F, 0.0F, this.width, 2, 32, 2);
	}

	@Override
	protected void extractMenuBackground(GuiGraphicsExtractor graphics) {
		graphics.blit(RenderPipelines.GUI_TEXTURED, CreateWorldScreen.TAB_HEADER_BACKGROUND, 0, 0, 0.0F, 0.0F, this.width, this.layout.getHeaderHeight(), 16, 16);
		this.extractMenuBackground(graphics, 0, this.layout.getHeaderHeight(), this.width, this.height);
	}

	@Override
	public void onClose() {
		for (ModuleTab tab : this.tabs) {
			tab.list.applyUnsavedChanges();
		}
		this.minecraft.gui.setScreen(this.lastScreen);
	}

	@Override
	public void removed() {
		this.saveAll();
	}

	private void saveAll() {
		for (ModuleTab tab : this.tabs) {
			tab.list.applyUnsavedChanges();
			if (tab.page != null) {
				tab.page.save();
			}
		}
		BundleConfig.save();
	}

	private final class ModuleTab extends GridLayoutTab {
		final OptionsList list;
		final ModulePages.Page page;

		ModuleTab(Module module) {
			super(Component.literal(module.displayName));
			this.list = new OptionsList(ModsScreen.this.minecraft, ModsScreen.this.width, ModsScreen.this);
			this.page = ModulePages.of(module, ModsScreen.this);

			String missing = BundleConfig.missingRequirement(module);
			Component description = Component.translatable("endernoch-mods." + module.id + ".description");
			Component tooltip = missing != null
				? Component.translatable("endernoch-mods.enabled.tooltip.missing", description, missing)
				: Component.translatable("endernoch-mods.enabled.tooltip", description);
			OptionInstance<Boolean> enabled = OptionInstance.createBoolean(
				"endernoch-mods.enabled",
				OptionInstance.cachedConstantTooltip(tooltip),
				// Cycle buttons put "Caption: " in front themselves, so only the value is returned here.
				(caption, on) -> Component.translatable(on ? "endernoch-mods.enabled.on" : "endernoch-mods.enabled.off"),
				BundleConfig.isEnabled(module),
				on -> {
					BundleConfig.setEnabled(module, on);
					ModsScreen.this.updateRestartButton();
				}
			);
			this.list.addBig(enabled);
			if (this.page != null) {
				this.list.addHeader(Component.translatable("endernoch-mods.settings"));
				this.page.fill(this.list);
			} else {
				this.list.addHeader(Component.translatable("endernoch-mods.no_settings"));
			}
			this.layout.addChild(this.list, 1, 1);
		}

		@Override
		public void doLayout(ScreenRectangle area) {
			this.list.updateSizeAndPosition(ModsScreen.this.width, ModsScreen.this.layout.getContentHeight(), ModsScreen.this.layout.getHeaderHeight());
			super.doLayout(area);
			ModsScreen.lastTab = ModsScreen.this.tabs.indexOf(this);
		}
	}
}
