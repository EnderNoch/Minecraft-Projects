package pl.endernoch.optionsicon;

/** Lets the bundle's settings screen use Options Icon's Restart Game (which is package-private there). */
public final class BundleRestart {
	private BundleRestart() {
	}

	public static void restart() {
		Restart.restart();
	}
}
