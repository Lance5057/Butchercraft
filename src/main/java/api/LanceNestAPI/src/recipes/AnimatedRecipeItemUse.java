package api.LanceNestAPI.src.recipes;

import java.util.List;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import api.LanceNestAPI.src.client.models.APIModel;
import api.LanceNestAPI.src.client.models.registries.APIModelRegistry;
import api.LanceNestAPI.src.client.models.registries.APIModelType;
import api.LanceNestAPI.src.util.ResourceLocationUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

public record AnimatedRecipeItemUse(int uses, Ingredient tool, int count, boolean damageTool,
		ResourceLocation lootTable, List<RecipeMobEffect> effects, List<APIModel> model) {

	public static final Codec<AnimatedRecipeItemUse> CODEC = RecordCodecBuilder.create(inst -> inst
			.group(Codec.INT.fieldOf("uses").forGetter(AnimatedRecipeItemUse::uses),
					Ingredient.CODEC_NONEMPTY.fieldOf("tool").forGetter(AnimatedRecipeItemUse::tool),
					Codec.INT.fieldOf("count").forGetter(AnimatedRecipeItemUse::count),
					Codec.BOOL.fieldOf("damage").forGetter(AnimatedRecipeItemUse::damageTool),
					ResourceLocation.CODEC.fieldOf("loot_table").forGetter(AnimatedRecipeItemUse::lootTable),
					Codec.list(RecipeMobEffect.CODEC).fieldOf("effects").forGetter(AnimatedRecipeItemUse::effects),

					Codec.list(APIModelRegistry.APIMODEL_REGISTRY.byNameCodec().dispatch(APIModel::getType,
							APIModelType::codec)).fieldOf("models").forGetter(AnimatedRecipeItemUse::model))

			.apply(inst, AnimatedRecipeItemUse::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, AnimatedRecipeItemUse> STREAM_CODEC = StreamCodec
			.of(AnimatedRecipeItemUse::write, AnimatedRecipeItemUse::read);

	public static final AnimatedRecipeItemUse EMPTY = new AnimatedRecipeItemUse(RecipeItemUse.EMPTY, List.of());

	public AnimatedRecipeItemUse(RecipeItemUse riu, List<RecipeMobEffect> e, APIModel... model) {
		this(riu.getUses(), riu.getTool(), riu.getCount(), riu.isDamageTool(), riu.getLootTable(), e, List.of(model));
	}

	private static AnimatedRecipeItemUse read(RegistryFriendlyByteBuf buffer) {
		RecipeItemUse riu = RecipeItemUse.STREAM_CODEC.decode(buffer);

//		Holder<MobEffect> e = MobEffect.STREAM_CODEC.decode(buffer);
		
		Codec<? extends APIModel> it = APIModelRegistry.APIMODEL_REGISTRY.byNameCodec().dispatch(APIModel::getType,
				APIModelType::codec);

		int size = buffer.readInt();

		APIModel[] b = new APIModel[size];

		APIModelType<? extends APIModel> t = APIModelRegistry.APIMODEL_REGISTRY.get(ResourceLocationUtil.apiLoc("entity"));
		
		for (int i = 0; i < size; i++)
			b[i] = t.streamCodec().decode(buffer);

		int size2 = buffer.readInt();

		RecipeMobEffect[] r = new RecipeMobEffect[size2];

		for (int i = 0; i < size2; i++)
			r[i] = RecipeMobEffect.STREAM_CODEC.decode(buffer);

		return new AnimatedRecipeItemUse(riu, List.of(r), b);
	}

	private static void write(RegistryFriendlyByteBuf buffer, AnimatedRecipeItemUse r) {
		buffer.writeVarInt(r.uses);
		Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, r.tool);
		buffer.writeVarInt(r.count);
		buffer.writeBoolean(r.damageTool);
		buffer.writeResourceLocation(r.lootTable);
//		MobEffect.STREAM_CODEC.encode(buffer, r.effect);

		buffer.writeInt(r.model.size());
		
		APIModelType<? extends APIModel> t = APIModelRegistry.APIMODEL_REGISTRY.get(ResourceLocationUtil.apiLoc("entity"));

		for (int i = 0; i < r.model.size(); i++)
			t.streamCodec().encode(buffer, r.model.get(i));

		buffer.writeInt(r.effects.size());

		for (int i = 0; i < r.effects.size(); i++)
			RecipeMobEffect.STREAM_CODEC.encode(buffer, r.effects.get(i));
	}

	public String clipboardData() {
		String s = "";
		for (APIModel bm : model) {
			s = s.concat(bm.clipboardData() + ",");
		}
		return s;
	}
}
