package api.LanceNestAPI.src.client.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import api.LanceNestAPI.src.client.models.registries.APIModelRegistry;
import api.LanceNestAPI.src.client.models.registries.APIModelType;
import api.LanceNestAPI.src.util.rendering.animation.floats.AnimationFloatTransform;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;

public class EntityModel extends APIModel {
	Entity entity;
	SynchedEntityData extraData; // Not entirely sure how to handle this yet

	public static final MapCodec<EntityModel> CODEC = RecordCodecBuilder
			.mapCodec(inst -> inst.group(AnimationFloatTransform.CODEC.fieldOf("uses").forGetter(APIModel::getTransform))
					.apply(inst, EntityModel::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, EntityModel> STREAM_CODEC = StreamCodec
			.of(EntityModel::write, EntityModel::read);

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

	public static EntityModel read(RegistryFriendlyByteBuf buffer) {
		// TODO Auto-generated method stub
		return null;
	}

	public static void write(RegistryFriendlyByteBuf buffer, EntityModel model) {
		// TODO Auto-generated method stub

	}

	@Override
	public APIModelType<? extends APIModel> getType() {
		return APIModelRegistry.ENTITY.get();
	}

}
