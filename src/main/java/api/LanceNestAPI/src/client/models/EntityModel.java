package api.LanceNestAPI.src.client.models;

import com.mojang.blaze3d.vertex.PoseStack;

import api.LanceNestAPI.src.util.rendering.animation.floats.AnimationFloatTransform;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;

public class EntityModel extends APIModel {
	Entity entity;
	SynchedEntityData extraData; //Not entirely sure how to handle this yet

	public EntityModel(AnimationFloatTransform anim) {
		super(anim);
		
	}

	@Override
	public String clipboardData() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public <T extends BlockEntity> void render(T pBlockEntity, float pPartialTick, PoseStack pPoseStack,
			MultiBufferSource pBufferSource, int pPackedLight, int pPackedOverlay) {
		// TODO Auto-generated method stub
		
	}

}
