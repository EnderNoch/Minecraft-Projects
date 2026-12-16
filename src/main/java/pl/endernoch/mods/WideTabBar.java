package pl.endernoch.mods;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.TabButton;
import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/**
 * The Create World screen's tabs, but as wide as the longest mod name needs: the game squeezes every tab bar
 * into 400 GUI pixels, which cuts five names like "Centered Loading Bar" short. All tabs keep one width, as
 * in the game; only when the window is too narrow for that do they get narrower again.
 */
final class WideTabBar extends MenuTabBar {
	private static final int HEIGHT = 24;
	/** Space left and right of the name inside a tab. */
	private static final int PADDING = 10;
	/** Space left and right of the whole bar, as in the game. */
	private static final int MARGIN = 14;

	private WideTabBar(int width, TabManager tabManager, Builder builder) {
		super(0, 0, width, HEIGHT, tabManager, builder.groups(), builder.name());
	}

	/** Each tab with its name: since 26.4 the name belongs to the tab's button, not to the tab. */
	static WideTabBar of(TabManager tabManager, int width, List<? extends Tab> tabs, Function<Tab, Component> names) {
		Builder builder = new Builder(tabManager, width);
		for (Tab tab : tabs) {
			builder.addTab(new MenuTabButton(tabManager, tab, 0, HEIGHT, names.apply(tab)), tab);
		}
		return new WideTabBar(width, tabManager, builder);
	}

	/** The game's builder for this bar is private to MenuTabBar; this one collects the tabs the same way. */
	private static final class Builder extends TabNavigationBar.Builder {
		Builder(TabManager tabManager, int width) {
			super(tabManager, 0, 0, width, HEIGHT, LinearLayout.Orientation.HORIZONTAL);
		}

		Map<TabNavigationBar.Align, TabNavigationBar.TabGroup> groups() {
			return this.groups;
		}

		Component name() {
			return this.name;
		}
	}

	@Override
	public void arrangeElements(int width) {
		this.width = width;
		int widestName = 0;
		for (TabButton button : this.tabButtons) {
			widestName = Math.max(widestName, Minecraft.getInstance().font.width(button.getMessage()));
		}
		int count = this.tabs.size();
		// The game's width (400 for all tabs) at least, the longest name at most, the window at most.
		int vanilla = (Math.min(400, width) - 2 * MARGIN) / count;
		int fitting = (width - 2 * MARGIN) / count;
		int tabWidth = Mth.roundToward(Math.min(Math.max(vanilla, widestName + 2 * PADDING), fitting), 2);
		for (TabButton button : this.tabButtons) {
			button.setWidth(tabWidth);
		}
		this.layout.arrangeElements();
		this.layout.setX(Mth.roundToward((width - tabWidth * count) / 2, 2));
		this.layout.setY(0);
	}
}
