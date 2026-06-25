package dev.nametagdistance.mixin.client;

import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Appends "[<n>m]" to a player's nametag.
 *
 * Hooked at the TAIL of EntityRenderer#updateRenderState, where vanilla has already:
 *   - set state.displayName (null unless the label should exist for this entity), and
 *   - set state.squaredDistanceToCamera.
 *
 * Because we only mutate an already-populated displayName, and vanilla alone decides
 * whether to actually draw it (sneak / render-distance / team visibility via hasLabel),
 * this never reveals a tag vanilla wouldn't already render.
 */
@Mixin(EntityRenderer.class)
public abstract class NameTagDistanceMixin {

    // Signature target (erased): updateRenderState(Entity, EntityRenderState, float)
    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void nametag_distance$appendDistance(Entity entity,
                                                 EntityRenderState state,
                                                 float tickProgress,
                                                 CallbackInfo ci) {
        // Players only.
        if (!(state instanceof PlayerEntityRenderState)) return;
        // Only when vanilla produced a name to render (respects sneak/range/team).
        if (state.displayName == null) return;

        double blocks = Math.sqrt(state.squaredDistanceToCamera);

        // Whole blocks: also avoids handing you sub-block reach-timing precision.
        Text suffix = Text.literal(String.format(" [%.0fm]", blocks))
                          .formatted(Formatting.GRAY);

        state.displayName = state.displayName.copy().append(suffix);
    }
}
