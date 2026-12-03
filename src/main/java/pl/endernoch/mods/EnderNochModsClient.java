package pl.endernoch.mods;

import net.fabricmc.api.ClientModInitializer;
import pl.endernoch.optionsicon.OptionsIcon;

/** Starts the mods that have a start of their own (only Options Icon does); the others are mixins only. */
public final class EnderNochModsClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		if (BundleConfig.isActive(Module.OPTIONS_ICON)) {
			new OptionsIcon().onInitializeClient();
		}
	}
}
