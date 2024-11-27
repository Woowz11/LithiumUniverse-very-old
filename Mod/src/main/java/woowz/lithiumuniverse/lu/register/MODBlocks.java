package woowz.lithiumuniverse.lu.register;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz.lithiumuniverse.lu.S;

import java.util.function.Supplier;

public class MODBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, S.ModID);

    /*=================================================================*/

    public static final RegistryObject<Block> STONE_SAND = registerBlock("stone_sand",()-> new Block(BlockBehaviour.Properties.of()
            .strength(4f)
            .sound(SoundType.SAND)
    ));

    /*=================================================================*/

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> Result = BLOCKS.register(name,block);
        registerBlockItem(name,Result);
        return Result;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block){
        MODItems.ITEMS.register(name, ()->new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus bus){
        BLOCKS.register(bus);
    }
}
