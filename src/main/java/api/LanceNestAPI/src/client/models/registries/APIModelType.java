package api.LanceNestAPI.src.client.models.registries;

import com.mojang.serialization.MapCodec;

import api.LanceNestAPI.src.client.models.APIModel;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public class APIModelType<T extends APIModel> {
	private final MapCodec<T> codec;
    private final StreamCodec<RegistryFriendlyByteBuf,T> streamCodec;

    public APIModelType(MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
        this.codec = codec;
        this.streamCodec = streamCodec;
    }

    public MapCodec<T> codec() {
        return codec;
    }

    public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec() {
        return streamCodec;
    }
}
