package woowz.lithiumuniverse.lu.events;

import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import woowz.lithiumuniverse.lu.S;

@Mod.EventBusSubscriber(modid = S.ModID,bus = Mod.EventBusSubscriber.Bus.FORGE)
public class Events {
    @SubscribeEvent
    public static void BlockEventBreakEvent(BlockEvent.BreakEvent event){ EventCenter.BLOCK_BREAK_PLAYER(event.getPlayer(),event.getState(),event.getPos(),event); }
    @SubscribeEvent
    public static void PlayerEventItemPickupEvent(PlayerEvent.ItemPickupEvent event){ EventCenter.ITEM_PICKUP(event.getEntity(),event.getOriginalEntity(),event); }
    @SubscribeEvent
    public static void LevelEventLoad(LevelEvent.Load event){ EventCenter.LEVEL_LOADED(event.getLevel(),event); }
    @SubscribeEvent
    public static void ServerStartedEven(ServerStartedEvent event){ EventCenter.SERVER_STARTED(event.getServer(),event.getServer().overworld(),event); }
}
