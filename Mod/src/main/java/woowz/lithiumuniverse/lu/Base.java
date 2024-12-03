package woowz.lithiumuniverse.lu;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import woowz.lithiumuniverse.lu.events.EventsBUS;
import woowz.lithiumuniverse.lu.register.DatapackBase;
import woowz.lithiumuniverse.lu.register.MODBlocks;
import woowz.lithiumuniverse.lu.register.MODItems;

@Mod(S.ModID)
public class Base
{
    public Base()
    {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        REGISTER_EVENTS(bus);

        /*=================================================================*/

        /* Регистрация новых предметов */
        MODItems.register(bus);
        /* Регистрация новых блоков */
        MODBlocks.register(bus);
        /* Регистрация остального в Datapack */
        DatapackBase.register(bus);

        /*=================================================================*/
    }

    private void REGISTER_EVENTS(IEventBus B){
        B.addListener(EventsBUS::REGcommonSetup);
    }
}
