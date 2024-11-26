package woowz.lithiumuniverse.lu.commands;

import com.google.common.base.Suppliers;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.logging.LogUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.phys.Vec3;

import java.awt.*;
import java.util.Set;
import java.util.function.Supplier;

public class SwitchDimension {
    public static Set<ResourceKey<Level>> GetDimensionList(MinecraftServer ms){
        return ms.levelKeys();
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(
                Commands.literal("lu_switchdimension")
                        .then(Commands.argument("dimension", StringArgumentType.greedyString())
                                .suggests((context, builder) -> {
                                    for (ResourceKey<Level> dimension : GetDimensionList(context.getSource().getServer())) {
                                        builder.suggest(dimension.location().toString());
                                    }
                                    return builder.buildFuture();
                                })
                                .executes(SwitchDimension::execute)
                        )
        );
    }
    private static int execute(CommandContext<CommandSourceStack> context){
        CommandSourceStack s = context.getSource();
        if (!(s.getEntity() instanceof ServerPlayer player)) {
            s.sendFailure(Component.literal("Эту команду может использовать только игрок! Ублюдок"));
            return 0;
        }

        String dimensionName = StringArgumentType.getString(context, "dimension");
        ResourceKey<Level> targetDimension = null;

        for(ResourceKey<Level> dimension : GetDimensionList(context.getSource().getServer())){
            if(dimension.location().toString().equals(StringArgumentType.getString(context, "dimension"))){
                targetDimension = dimension;
            }
        }
        if(targetDimension.equals(null)){
            s.sendFailure(Component.literal("Не найдено такое измерение! Тварь"));
            return 0;
        }

        String currentLevel = player.level().toString();
        LogUtils.getLogger().info(currentLevel);
        if(targetDimension.location().toString().equals(currentLevel)){
            s.sendFailure(Component.literal("Вы уже и так в этом измерении! Уроды"));
            return 0;
        }

        DimensionTransition dt = new DimensionTransition(Minecraft.getInstance().getSingleplayerServer().getLevel(targetDimension).getLevel(), new Vec3(0, 256, 0), Vec3.ZERO, 0, 0, null);
        player.changeDimension(dt);
        String stext = "Вы телепортированы в "+targetDimension.location().toString()+"!";
        s.sendSuccess((Supplier<Component>) Component.literal(stext),true);
        return 1;
    }
}
