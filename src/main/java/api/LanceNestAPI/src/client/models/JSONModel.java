package api.LanceNestAPI.src.client.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import api.LanceNestAPI.src.util.rendering.animation.floats.AnimationFloatTransform;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;

public class JSONModel extends APIModel {

	ResourceLocation loc;

	public ResourceLocation getLoc() {
		return loc;
	}

	public void setLoc(ResourceLocation loc) {
		this.loc = loc;
	}

	public static final Codec<JSONModel> CODEC = RecordCodecBuilder.create(inst -> inst
			.group(ResourceLocation.CODEC.fieldOf("location").forGetter(JSONModel::getLoc),
					AnimationFloatTransform.CODEC.fieldOf("animation").forGetter(JSONModel::getTransform))
			.apply(inst, JSONModel::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, JSONModel> STREAM_CODEC = StreamCodec.of(JSONModel::write,
			JSONModel::read);

	public JSONModel(ResourceLocation loc, AnimationFloatTransform anim) {
		super(anim);
		this.loc = loc;
	}

	public static JSONModel read(RegistryFriendlyByteBuf buffer) {
		ResourceLocation l = ResourceLocation.STREAM_CODEC.decode(buffer);
		AnimationFloatTransform aft = AnimationFloatTransform.STREAM_CODEC.decode(buffer);

		return new JSONModel(l, aft);
	}

	public static void write(RegistryFriendlyByteBuf buffer, JSONModel bm) {
		ResourceLocation.STREAM_CODEC.encode(buffer, bm.loc);
		AnimationFloatTransform.STREAM_CODEC.encode(buffer, bm.transform);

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

	private class BlacklistedSection {

	}

}