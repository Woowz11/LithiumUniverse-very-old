package woowz.lithiumuniverse.lu.register;

import net.minecraft.util.ColorRGBA;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ColoredFallingBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz.lithiumuniverse.lu.S;

import java.util.function.Supplier;

public class MODBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, S.ModID);

    public static final float UnbreakableDestroyTime = -1f;
    public static final float UnbreakableResistance = 3600000f;

    public static final float SandDestroyTime = 0.5f;
    public static final float SandResistance = 0f;

    public static final float SpongeDestroyTime = 0.6f;
    public static final float SpongeResistance = 0f;

    public static final float DeepslateDestroyTime = 4.5f;
    public static final float DeepslateResistance = 6f;

    /*=================================================================*/
    /* Референц */
    private Blocks blocks;
    /*=================================================================*/

    public static final RegistryObject<Block> STONE_SAND = REGISTER_FALLING_BLOCK("stone_sand",BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(SandDestroyTime,SandResistance)
                    .sound(SoundType.SAND)
                    .instrument(NoteBlockInstrument.SNARE)
            ,MapColor.STONE.col);

    public static final RegistryObject<Block> HARD_STONE = REGISTER_BLOCK("hard_stone",BlockBehaviour.Properties.of()
            .mapColor(MapColor.DEEPSLATE)
            .strength(UnbreakableDestroyTime, UnbreakableResistance)
            .sound(SoundType.DEEPSLATE)
            .instrument(NoteBlockInstrument.BASEDRUM)
    );

    public static final RegistryObject<Block> MOON_CHEESE_ORE = REGISTER_BLOCK("moon_cheese_ore",BlockBehaviour.Properties.of()
            .mapColor(MapColor.DEEPSLATE)
            .strength(DeepslateDestroyTime+0.5f, DeepslateResistance-3f)
            .sound(SoundType.DEEPSLATE)
            .requiresCorrectToolForDrops()
    );

    public static final RegistryObject<Block> MOON_CHEESE_BLOCK = REGISTER_BLOCK("moon_cheese_block",BlockBehaviour.Properties.of()
            .mapColor(MapColor.SAND)
            .strength(SpongeDestroyTime,SpongeResistance)
            .sound(SoundType.SPONGE)
            .instrument(NoteBlockInstrument.DIDGERIDOO)
    );

    /*=================================================================*/

    private static RegistryObject<Block> REGISTER_BLOCK(String ID,  BlockBehaviour.Properties block){
        return registerBlock(ID,()-> new Block(block));
    }

    private static RegistryObject<Block> REGISTER_FALLING_BLOCK(String ID, BlockBehaviour.Properties block, int DustColor){
        return registerBlock(ID,()-> new ColoredFallingBlock(new ColorRGBA(DustColor), block));
    }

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
