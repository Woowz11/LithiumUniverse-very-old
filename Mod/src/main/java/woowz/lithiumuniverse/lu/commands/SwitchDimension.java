package woowz.lithiumuniverse.lu.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DimensionArgument;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import woowz.lithiumuniverse.lu.hack.ComponentTranslatable;

public class SwitchDimension {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher){
        dispatcher.register(
                Commands.literal("lu_switchdimension")
                        .then(Commands.argument("dimension", DimensionArgument.dimension())
                                .executes(SwitchDimension::execute)
                        )
        );
    }
    private static int execute(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();
        if (!(s.getEntity() instanceof ServerPlayer player) && Minecraft.getInstance().player != null) {
            throw new SimpleCommandExceptionType(ComponentTranslatable.From("commands.lu.switchdimension.notplayer")).create();
        }

        ResourceKey<Level> targetDimension = DimensionArgument.getDimension(context, "dimension").dimension();

        String currentLevel = Minecraft.getInstance().player.level().dimension().location().toString();
        if(targetDimension.location().toString().equals(currentLevel)){
            throw new SimpleCommandExceptionType(ComponentTranslatable.From("commands.lu.switchdimension.already","{dimension}",targetDimension.location().toString())).create();
        }

        Minecraft.getInstance().player.connection.sendCommand("execute in "+targetDimension.location().toString()+" run tp @s ~ ~ ~");

        s.sendSuccess(() -> {
            return ComponentTranslatable.From("commands.lu.switchdimension","{dimension}",targetDimension.location().toString());
        }, true);
        return 1;
    }
}
