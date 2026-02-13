package ru.feytox.feytweaks.mixin;

import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.feytox.feytweaks.WorldRendererExtension;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin implements WorldRendererExtension {

    @Unique
    private Frustum lastActiveFrustum;

    @Override
    public Frustum getFrustum() {
        return this.lastActiveFrustum;
    }

    @Inject(method = "setupFrustum", at = @At("RETURN"))
    private void captureFrustum(Matrix4f posMatrix, Matrix4f projMatrix, Vec3d pos, CallbackInfoReturnable<Frustum> cir) {
        this.lastActiveFrustum = cir.getReturnValue();
    }
}
