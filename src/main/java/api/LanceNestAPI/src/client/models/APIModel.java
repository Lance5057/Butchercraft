package api.LanceNestAPI.src.client.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;

import api.LanceNestAPI.src.client.models.registries.APIModelType;
import api.LanceNestAPI.src.recipes.ingredients.ChanceIngredient;
import api.LanceNestAPI.src.util.rendering.animation.floats.AnimationFloatTransform;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;

public abstract class APIModel {
	public AnimationFloatTransform transform;

//	public static final Codec<APIModel> CODEC = RecordCodecBuilder.create(inst -> inst
//			.group(AnimationFloatTransform.CODEC.fieldOf("uses").forGetter(APIModel::getTransform))
//			.apply(inst, APIModel::new));

//	public static final StreamCodec<RegistryFriendlyByteBuf, AnimatedRecipeItemUse> STREAM_CODEC = StreamCodec
//			.of(APIModel::write, APIModel::read);

//	public abstract MapCodec<? extends APIModel> codec();
//
//	public abstract <T extends APIModel> T read(RegistryFriendlyByteBuf buffer);
//
//	public abstract <T extends APIModel> void write(RegistryFriendlyByteBuf buffer, T model);
	
	public abstract APIModelType<? extends APIModel> getType();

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
