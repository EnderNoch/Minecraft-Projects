package pl.endernoch.mods;

import net.minecraft.client.gui.components.OptionsList;
import net.minecraft.client.gui.screens.Screen;

/**
 * Each mod's own settings, taken straight from its settings screen: the same options, labels and saving as
 * when the mod is installed on its own, so nothing is written twice. The mods' screens fill
 * {@code this.list} in {@code addOptions()}; these subclasses hand them the list of the bundle's tab instead.
 */
final class ModulePages {
	private ModulePages() {
	}

	interface Page {
		/** Adds the mod's options to the tab's list. */
		void fill(OptionsList list);

		/** Writes the mod's settings file (what its own screen does when it closes). */
		void save();
	}

	/** The mod's settings, or null for a mod without any. */
	static Page of(Module module, Screen parent) {
		return switch (module) {
			case HOTBAR_NUMBERS -> new HotbarNumbersPage(parent);
			case OPTIONS_ICON -> new OptionsIconPage(parent);
			case PACK_TREE -> new PackTreePage(parent);
			case CENTERED_LOADING_BAR, RANDOM_TELEPORT -> null;
		};
	}

	private static final class HotbarNumbersPage extends pl.endernoch.hotbarnumbers.SettingsScreen implements Page {
		HotbarNumbersPage(Screen parent) {
			super(parent);
		}

		@Override
		public void fill(OptionsList list) {
			this.list = list;
			this.addOptions();
		}

		@Override
		public void save() {
			this.removed();
		}
	}

	private static final class OptionsIconPage extends pl.endernoch.optionsicon.SettingsScreen implements Page {
		OptionsIconPage(Screen parent) {
			super(parent);
		}

		@Override
		public void fill(OptionsList list) {
			this.list = list;
			this.addOptions();
		}

		@Override
		public void save() {
			this.removed();
		}
	}

	private static final class PackTreePage extends pl.endernoch.packtree.SettingsScreen implements Page {
		PackTreePage(Screen parent) {
			super(parent);
		}

		@Override
		public void fill(OptionsList list) {
			this.list = list;
			this.addOptions();
		}

		@Override
		public void save() {
			this.removed();
		}
	}
}
