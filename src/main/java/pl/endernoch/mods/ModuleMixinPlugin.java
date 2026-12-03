package pl.endernoch.mods;

import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Added to every mod's mixin config by the build: a mod turned off in the bundle's settings gets none of its
 * mixins applied, so it does nothing in the game, as if it were not installed.
 */
public final class ModuleMixinPlugin implements IMixinConfigPlugin {
	private Module module;

	@Override
	public void onLoad(String mixinPackage) {
		this.module = Module.ofClass(mixinPackage + ".");
		if (this.module == null) {
			BundleConfig.LOGGER.warn("Mixin package {} belongs to no mod of the bundle", mixinPackage);
		}
	}

	@Override
	public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
		return this.module == null || BundleConfig.isActive(this.module);
	}

	@Override
	public String getRefMapperConfig() {
		return null;
	}

	@Override
	public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
	}

	@Override
	public List<String> getMixins() {
		return null;
	}

	@Override
	public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
	}

	@Override
	public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
	}
}
