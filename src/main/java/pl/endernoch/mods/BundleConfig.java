package pl.endernoch.mods;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Which mods of the bundle are on, kept in config/endernoch-mods.json. A mod's own settings stay in its own
 * file (config/hotbar-numbers.json and so on), the same file the mod uses when installed on its own.
 *
 * <p>Turning a mod on or off takes effect at the next start: its mixins are applied (or not) while the game
 * loads. {@link #isActive} is the state of this run, {@link #isEnabled} the setting for the next one.
 */
public final class BundleConfig {
	public static final Logger LOGGER = LoggerFactory.getLogger("EnderNoch's Mods");
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("endernoch-mods.json");
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	private static Map<Module, Boolean> enabled;
	private static Set<Module> active;

	private BundleConfig() {
	}

	/** The JSON shape of the file. */
	private static final class Data {
		Map<String, Boolean> enabled = new LinkedHashMap<>();
	}

	public static synchronized boolean isEnabled(Module module) {
		return enabled().get(module);
	}

	public static synchronized void setEnabled(Module module, boolean on) {
		enabled().put(module, on);
	}

	/** Whether the mod runs in this game (its setting at start, and what it needs is installed). */
	public static synchronized boolean isActive(Module module) {
		if (active == null) {
			active = EnumSet.noneOf(Module.class);
			for (Module m : Module.values()) {
				if (isEnabled(m) && missingRequirement(m) == null) {
					active.add(m);
				}
			}
			LOGGER.info("Mods on: {}", active.isEmpty() ? "none" : active.stream().map(m -> m.displayName).toList());
		}
		return active.contains(module);
	}

	/** The mod the module needs and that is not installed, or null. */
	public static String missingRequirement(Module module) {
		if (module == Module.OPTIONS_ICON && !FabricLoader.getInstance().isModLoaded("fabric-screen-api-v1")) {
			return "Fabric API";
		}
		return null;
	}

	/** Whether a setting differs from this run, so a restart is needed for it. */
	public static synchronized boolean restartNeeded() {
		for (Module module : Module.values()) {
			if (isEnabled(module) != isActive(module) && missingRequirement(module) == null) {
				return true;
			}
		}
		return false;
	}

	private static Map<Module, Boolean> enabled() {
		if (enabled == null) {
			enabled = new EnumMap<>(Module.class);
			Data data = null;
			if (Files.exists(FILE)) {
				try {
					data = GSON.fromJson(Files.readString(FILE), Data.class);
				} catch (IOException | JsonParseException e) {
					LOGGER.warn("Could not read {}, every mod is on", FILE, e);
				}
			}
			for (Module module : Module.values()) {
				Boolean on = data == null || data.enabled == null ? null : data.enabled.get(module.id);
				enabled.put(module, on == null || on);
			}
		}
		return enabled;
	}

	public static synchronized void save() {
		Data data = new Data();
		enabled().forEach((module, on) -> data.enabled.put(module.id, on));
		try {
			Files.createDirectories(FILE.getParent());
			Files.writeString(FILE, GSON.toJson(data));
		} catch (IOException e) {
			LOGGER.warn("Could not save {}", FILE, e);
		}
	}
}
