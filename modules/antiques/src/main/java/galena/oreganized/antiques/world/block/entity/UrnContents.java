package galena.oreganized.antiques.world.block.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;

public record UrnContents(
        List<ItemStack> items,
        int experience
) {
    public static final UrnContents EMPTY = new UrnContents(List.of(), 0);

    public static final Codec<UrnContents> CODEC = RecordCodecBuilder.create(builder ->
            builder.group(
                    Codec.list(ItemStack.CODEC).fieldOf("items").forGetter(UrnContents::items),
                    Codec.INT.fieldOf("experience").forGetter(UrnContents::experience)
            ).apply(builder, UrnContents::new)
    );

    public static final StreamCodec<? super RegistryFriendlyByteBuf, UrnContents> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.<RegistryFriendlyByteBuf, ItemStack>list().apply(ItemStack.STREAM_CODEC),
            UrnContents::items,
            ByteBufCodecs.VAR_INT,
            UrnContents::experience,
            UrnContents::new
    );

    public UrnContents withExperience(int experience) {
        return new UrnContents(items, experience);
    }

    public UrnContents withItems(Stream<ItemStack> items) {
        return new UrnContents(items.filter(it -> !it.isEmpty()).toList(), experience);
    }

}
