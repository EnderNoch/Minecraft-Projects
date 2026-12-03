package pl.endernoch.mods;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.TabButton;
import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.components.tabs.TabManager;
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

	private WideTabBar(int width, TabManager tabManager, ImmutableList<TabButton> buttons, ImmutableList<Tab> tabs) {
		super(0, 0, width, HEIGHT, tabManager, buttons, tabs);
	}

	static WideTabBar of(TabManager tabManager, int width, List<? extends Tab> tabs) {
		ImmutableList.Builder<TabButton> buttons = ImmutableList.builder();
		for (Tab tab : tabs) {
			buttons.add(new MenuTabButton(tabManager, tab, 0, HEIGHT));
		}
		return new WideTabBar(width, tabManager, buttons.build(), ImmutableList.copyOf(tabs));
	}

	@Override
	public void arrangeElements(int width) {
		this.width = width;
		int widestName = 0;
		for (Tab tab : this.tabs) {
			widestName = Math.max(widestName, Minecraft.getInstance().font.width(tab.getTabTitle()));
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
