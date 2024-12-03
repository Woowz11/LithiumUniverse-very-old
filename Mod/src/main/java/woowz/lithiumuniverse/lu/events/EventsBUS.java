package woowz.lithiumuniverse.lu.events;

import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

public class EventsBUS {
    public static void REGcommonSetup(final FMLCommonSetupEvent event) { EventCenter.LU_REGISTRATION(event); }
}