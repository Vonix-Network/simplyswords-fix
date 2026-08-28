package network.vonix.simplyswordswildfirefix.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.sweenus.simplyswords.util.HelperMethods;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Keeps Wildfire's propagation logic intact while removing its Player-only attacker assumption.
 *
 * <p>The released Simply Swords method obtains a {@code LivingEntity} attacker through
 * {@code getLastHurtByMob()} and immediately casts it to {@code Player} before calling
 * {@link HelperMethods#checkFriendlyFire(LivingEntity, Player)}. The attacker lookup is redirected
 * to return {@code null} for a non-player attacker, which makes the JVM cast succeed. The helper
 * call is then redirected to allow the original radius scan and fire application for that
 * non-player source. A real null attacker remains non-propagating.
 */
@Pseudo
@Mixin(targets = "net.sweenus.simplyswords.effect.WildfireEffect", remap = false)
public abstract class WildfireEffectMixin {
    @Unique
    private static final ThreadLocal<Boolean> simplyswordswildfirefix$nonPlayerAttacker = new ThreadLocal<>();

    @Inject(method = "m_6742_", at = @At("HEAD"), remap = false)
    private void simplyswordswildfirefix$resetAttackerState(
            LivingEntity entity,
            int amplifier,
            CallbackInfo callback
    ) {
        simplyswordswildfirefix$nonPlayerAttacker.remove();
    }

    @Redirect(
            method = "m_6742_",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/LivingEntity;m_142581_()Lnet/minecraft/world/entity/LivingEntity;"
            ),
            remap = false
    )
    private LivingEntity simplyswordswildfirefix$adaptAttacker(LivingEntity entity) {
        LivingEntity attacker = entity.getLastHurtByMob();
        boolean nonPlayer = attacker != null && !(attacker instanceof Player);
        simplyswordswildfirefix$nonPlayerAttacker.set(nonPlayer);
        return nonPlayer ? null : attacker;
    }

    @Redirect(
            method = "m_6742_",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/sweenus/simplyswords/util/HelperMethods;checkFriendlyFire(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/player/Player;)Z"
            ),
            remap = false
    )
    private boolean simplyswordswildfirefix$checkFriendlyFire(
            LivingEntity target,
            Player attacker
    ) {
        boolean nonPlayerAttacker = Boolean.TRUE.equals(
                simplyswordswildfirefix$nonPlayerAttacker.get()
        );
        if (nonPlayerAttacker) {
            return true;
        }
        if (attacker == null) {
            return false;
        }
        return HelperMethods.checkFriendlyFire(target, attacker);
    }

    @Inject(method = "m_6742_", at = @At("RETURN"), remap = false)
    private void simplyswordswildfirefix$clearAttackerState(
            LivingEntity entity,
            int amplifier,
            CallbackInfo callback
    ) {
        simplyswordswildfirefix$nonPlayerAttacker.remove();
    }

}
