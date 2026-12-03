package pl.endernoch.mods;

/**
 * The mods in the bundle. Nothing here touches Minecraft's classes, because the mixin plugin reads it
 * before the game has started.
 */
public enum Module {
	CENTERED_LOADING_BAR("centered-loading-bar", "Centered Loading Bar", "pl.endernoch.centeredloadingbar."),
	HOTBAR_NUMBERS("hotbar-numbers", "Hotbar Numbers", "pl.endernoch.hotbarnumbers."),
	OPTIONS_ICON("options-icon", "Options Icon", "pl.endernoch.optionsicon."),
	PACK_TREE("pack-tree", "Pack Tree", "pl.endernoch.packtree."),
	RANDOM_TELEPORT("random-teleport", "Random Teleport", "pl.endernoch.randomteleport.");

	/** The mod's id on its own, also its key in config/endernoch-mods.json. */
	public final String id;
	public final String displayName;
	private final String packagePrefix;

	Module(String id, String displayName, String packagePrefix) {
		this.id = id;
		this.displayName = displayName;
		this.packagePrefix = packagePrefix;
	}

	/** The module a class belongs to, or null for the bundle's own classes. */
	public static Module ofClass(String className) {
		for (Module module : values()) {
			if (className.startsWith(module.packagePrefix)) {
				return module;
			}
		}
		return null;
	}
}
