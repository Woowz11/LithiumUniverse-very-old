package woowz.lithiumuniverse.lu;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import woowz.lithiumuniverse.lu.register.DatapackBase;
import woowz.lithiumuniverse.lu.register.MODBlocks;
import woowz.lithiumuniverse.lu.register.MODItems;

@Mod(S.ModID)
public class Base
{
    public Base()
    {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();

        bus.addListener(this::commonSetup);

        /* Регистрация новых предметов */
        MODItems.register(bus);
        /* Регистрация новых блоков */
        MODBlocks.register(bus);
        /* Регистрация остального в Datapack */
        DatapackBase.register(bus);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {

    }
}
