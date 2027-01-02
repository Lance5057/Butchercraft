package api.LanceNestAPI.src.client.models.registries;

import com.mojang.serialization.MapCodec;

import api.LanceNestAPI.src.LanceNestAPI;
import api.LanceNestAPI.src.client.models.APIModel;
import api.LanceNestAPI.src.client.models.EntityModel;
import api.LanceNestAPI.src.util.ResourceLocationUtil;
import net.minecraft.core.Registry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegistryBuilder;

public class APIModelRegistry {
	public static final ResourceKey<Registry<APIModelType<? extends APIModel>>> APIMODEL_REGISTRY_KEY = ResourceKey
			.createRegistryKey(ResourceLocationUtil.apiLoc("apimodel"));

	public static final Registry<APIModelType<? extends APIModel>> APIMODEL_REGISTRY = new RegistryBuilder<>(
			APIMODEL_REGISTRY_KEY).sync(true).create();

	public static final DeferredRegister<APIModelType<? extends APIModel>> APIMODELS = DeferredRegister
			.create(APIMODEL_REGISTRY, LanceNestAPI.MOD_ID);

	public static DeferredHolder<APIModelType<? extends APIModel>, APIModelType<EntityModel>> ENTITY = registerModelType("entity",
			EntityModel.CODEC, EntityModel.STREAM_CODEC);


	private static <T extends APIModel> DeferredHolder<APIModelType<? extends APIModel>, APIModelType<T>> registerModelType(String string,
			MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
		// TODO Auto-generated method stub
		return APIMODELS.register(string, () -> new APIModelType<>(codec, streamCodec));
	}

	public static void register(IEventBus modEventBus) {
		APIMODELS.register(modEventBus);
	}
}
