package woowz.lithiumuniverse.lu;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import woowz.lithiumuniverse.lu.register.MODBlocks;
import woowz.lithiumuniverse.lu.register.MODItems;
import net.minecraft.world.item.Items;

public class CreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB,S.ModID);

    /*=================================================================*/

    public static final RegistryObject<CreativeModeTab> RESOURCES = CREATIVE_MOD_TABS.register("lu_resources",()-> CreativeModeTab.builder()
            .icon(()->new ItemStack(MODItems.SILVER_INGOT.get()))
            .title(Component.translatable("itemGroup.lu.resources"))
            .displayItems((ItemDisplayParameters,output)->{
                output.accept(Items.IRON_INGOT);
                output.accept(MODItems.SILVER_INGOT.get());
                output.accept(Items.GOLD_INGOT);
            })
            .build());

    public static final RegistryObject<CreativeModeTab> NATURAL = CREATIVE_MOD_TABS.register("lu_natural",()-> CreativeModeTab.builder()
            .icon(()->new ItemStack(MODBlocks.STONE_SAND.get()))
            .title(Component.translatable("itemGroup.lu.natural"))
            .displayItems((ItemDisplayParameters,output)->{
                output.accept(MODBlocks.STONE_SAND.get());
                output.accept(Blocks.SAND);
            })
            .build());

    /*=================================================================*/

    public static void register(IEventBus bus){
        CREATIVE_MOD_TABS.register(bus);
    }

    public static void CreativeTabInstall(BuildCreativeModeTabContentsEvent event){}
}
