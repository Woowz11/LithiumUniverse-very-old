package woowz.lithiumuniverse.lu.register;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz.lithiumuniverse.lu.S;

public class MODItems {
    public static final DeferredRegister<Item> ITEMS =DeferredRegister.create(ForgeRegistries.ITEMS, S.ModID);

    /*=================================================================*/

    public static final RegistryObject<Item> SILVER_INGOT = ITEMS.register("silver_ingot",()->new Item(new Item.Properties()));

    /*=================================================================*/

    public static void register(IEventBus bus){
        ITEMS.register(bus);
    }
}
