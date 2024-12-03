package woowz.lithiumuniverse.lu.events;

import com.mojang.logging.LogUtils;
import net.minecraft.client.telemetry.events.WorldLoadEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;
import woowz.lithiumuniverse.lu.register.StorageValues_WORLD;

public class EventCenter {
    public static final boolean DEBUG_SHOW_EVENTS_RESULT = true;

    static Logger logger = LogUtils.getLogger();
    public static void L(String message,boolean WIP){if(DEBUG_SHOW_EVENTS_RESULT){logger.info("LU-EVENT"+(WIP?" (WIP)":"")+": "+message);}}
    public static void L(String message){L(message,false);}

    /* LU мод загружен */
    public static void LU_REGISTRATION(FMLCommonSetupEvent event){
        L("MOD REGISTERED!");
    }

    /* Вызывается при заходе в мир (и мб при хосте) */
    public static void SERVER_STARTED(MinecraftServer server, ServerLevel overworld, ServerStartedEvent event){
        L("SERVER "+server.getServerModName()+" STARED!");

        StorageValues_WORLD Storage = StorageValues_WORLD.LOADSTORAGE(overworld);
    }

    /* Карта загрузилась (хз что это но это не то) */
    public static void LEVEL_LOADED(LevelAccessor level, LevelEvent.Load event){
        L("LEVEL "+level.toString()+" LOADED!");
    }

    /* Предмет поднят */
    public static void ITEM_PICKUP(Player player, ItemEntity item, PlayerEvent.ItemPickupEvent event){
        L(player.getDisplayName().getString()+" PICKUP "+item.getItem().getItemHolder().getRegisteredName()+" ITEM");
        StorageValues_WORLD Storage = StorageValues_WORLD.LOADSTORAGE();
        logger.info("get = "+Storage.GetTest());
    }

    /* Блок разрушен игроком */
    public static void BLOCK_BREAK_PLAYER(Player player, BlockState block, BlockPos pos, BlockEvent.BreakEvent event){
        L(player.getDisplayName().getString()+" BROKE "+block.getBlockHolder().getRegisteredName()+" BLOCK ON POSITION "+pos.toShortString());

        StorageValues_WORLD Storage = StorageValues_WORLD.LOADSTORAGE();
        Storage.SetTest(pos.getX());
        logger.info("set "+pos.getX());
    }
}
