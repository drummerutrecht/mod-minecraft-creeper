package nl.creepercatvision.mixin;

import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.monster.Creeper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Creeper.class)
public abstract class CreeperEntityMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void creepercatvision$addLongRangeCatAvoidance(CallbackInfo ci) {
        Creeper creeper = (Creeper) (Object) this;

        // Only Cat.class is targeted here. Player detection/targeting is untouched.
        // Priority 2 places this longer-range avoidance goal ahead of the vanilla
        // cat-avoidance goal, while leaving all player-related logic unchanged.
        creeper.goalSelector.addGoal(
            2,
            new AvoidEntityGoal<>(creeper, Cat.class, 16.0F, 1.0D, 1.2D)
        );
    }
}
