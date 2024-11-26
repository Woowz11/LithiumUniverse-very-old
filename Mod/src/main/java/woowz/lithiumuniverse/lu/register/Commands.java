package woowz.lithiumuniverse.lu.register;

import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import woowz.lithiumuniverse.lu.S;
import woowz.lithiumuniverse.lu.commands.SwitchDimension;

@Mod.EventBusSubscriber(modid = S.ModID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class Commands {
    /*Регистрация комманд*/
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event){
        /*Телепортировать игрока в другое измерение*/
        SwitchDimension.register(event.getDispatcher());
    }
}
