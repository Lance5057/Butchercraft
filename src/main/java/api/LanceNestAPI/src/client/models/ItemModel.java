package api.LanceNestAPI.src.client.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import api.LanceNestAPI.src.util.rendering.animation.floats.AnimationFloatTransform;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

public class ItemModel extends APIModel {
	ItemStack stack;

	public ItemStack getStack() {
		return stack;
	}

	public void setStack(ItemStack stack) {
		this.stack = stack;
	}

	public static final Codec<ItemModel> CODEC = RecordCodecBuilder.create(inst -> inst
			.group(ItemStack.CODEC.fieldOf("stack").forGetter(ItemModel::getStack),
					AnimationFloatTransform.CODEC.fieldOf("animation").forGetter(ItemModel::getTransform))
			.apply(inst, ItemModel::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, ItemModel> STREAM_CODEC = StreamCodec.of(ItemModel::write,
			ItemModel::read);

	public ItemModel(ItemStack item, AnimationFloatTransform anim) {
		super(anim);
		this.stack = item;
	}

	public static ItemModel read(RegistryFriendlyByteBuf buffer) {
		ItemStack s = ItemStack.STREAM_CODEC.decode(buffer);
		AnimationFloatTransform aft = AnimationFloatTransform.STREAM_CODEC.decode(buffer);

		return new ItemModel(s, aft);
	}

	public static void write(RegistryFriendlyByteBuf buffer, ItemModel bm) {
		ItemStack.STREAM_CODEC.encode(buffer, bm.stack);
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

}
