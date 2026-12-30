package api.LanceNestAPI.src.client.models;

import com.mojang.blaze3d.vertex.PoseStack;

import api.LanceNestAPI.src.util.rendering.animation.floats.AnimationFloatTransform;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.level.block.entity.BlockEntity;

public abstract class APIModel {
	public AnimationFloatTransform transform;

	public AnimationFloatTransform getTransform() {
		return transform;
	}

	public void setTransform(AnimationFloatTransform transform) {
		this.transform = transform;
	}

	public APIModel(AnimationFloatTransform anim) {
		this.transform = anim;
	}

	public abstract String clipboardData();

	public abstract <T extends BlockEntity> void render(T pBlockEntity, float pPartialTick, PoseStack pPoseStack,
			MultiBufferSource pBufferSource, int pPackedLight, int pPackedOverlay);

}
