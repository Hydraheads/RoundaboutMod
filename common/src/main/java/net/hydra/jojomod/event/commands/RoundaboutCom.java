package net.hydra.jojomod.event.commands;

import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.hydra.jojomod.RoundaboutCommands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;

public class RoundaboutCom {

    protected static final int DEFAULT_LVL = 1;
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        JJFAirPressureCommand.register(dispatcher);
        net.hydra.jojomod.devilspalm.DevilsPalmCommands.register(dispatcher);
        dispatcher.register(Commands.literal("roundaboutSetStandLevel")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetStandLevel((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),DEFAULT_LVL))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("level", IntegerArgumentType.integer())
                                .executes(context -> RoundaboutCommands.roundaboutSetStandLevel((CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets"),IntegerArgumentType.getInteger(context,"level")))
                        )
                ));
        dispatcher.register(Commands.literal("roundaboutLevelUpStand")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetLevelupStand((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                                .executes(context -> RoundaboutCommands.roundaboutSetLevelupStand((CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets")))
                        )
                );
        dispatcher.register(Commands.literal("roundaboutLevelDownStand")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetLeveldownStand((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> RoundaboutCommands.roundaboutSetLeveldownStand((CommandSourceStack)context.getSource(),
                                EntityArgument.getEntities(context, "targets")))
                )
        );
        dispatcher.register(Commands.literal("roundaboutLevelUpFate")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetLevelupFate((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> RoundaboutCommands.roundaboutSetLevelupFate((CommandSourceStack)context.getSource(),
                                EntityArgument.getEntities(context, "targets")))
                )
        );
        dispatcher.register(Commands.literal("roundaboutLevelDownFate")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetLeveldownFate((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> RoundaboutCommands.roundaboutSetLeveldownFate((CommandSourceStack)context.getSource(),
                                EntityArgument.getEntities(context, "targets")))
                )
        );
        dispatcher.register(Commands.literal("roundaboutSetStand")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetStand((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),
                        "none",
                        DEFAULT_LVL,
                        (byte) 0, (byte) 0, false))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("stand_name", StringArgumentType.word())
                                .then(Commands.argument("level", IntegerArgumentType.integer())
                                        .then(Commands.argument("skin", IntegerArgumentType.integer())
                                                .then(Commands.argument("pose", IntegerArgumentType.integer())
                                                        .then(Commands.argument("hidden_skin_unlocked", BoolArgumentType.bool())
                                                .executes(context -> RoundaboutCommands.roundaboutSetStand((CommandSourceStack)context.getSource(),
                                                        EntityArgument.getEntities(context, "targets"),
                                                        StringArgumentType.getString(context, "stand_name"),
                                                        IntegerArgumentType.getInteger(context,"level"),
                                                        ((byte)IntegerArgumentType.getInteger(context,"skin")),
                                                        ((byte)IntegerArgumentType.getInteger(context,"pose")),
                                                        BoolArgumentType.getBool(context,"hidden_skin_unlocked")))
                                        )
                                )))
                )));

        dispatcher.register(Commands.literal("roundaboutSetFate")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetFate((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),
                        "human",
                        0, 0))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("fate_name", StringArgumentType.word())
                                .then(Commands.argument("level", IntegerArgumentType.integer())
                                        .then(Commands.argument("exp", IntegerArgumentType.integer())
                                             .executes(context -> RoundaboutCommands.roundaboutSetFate((CommandSourceStack)context.getSource(),
                                                                        EntityArgument.getEntities(context, "targets"),
                                                                        StringArgumentType.getString(context, "fate_name"),
                                                                        IntegerArgumentType.getInteger(context,"level"),
                                                                        IntegerArgumentType.getInteger(context,"exp")))
                                                        )
                                )
                        )));
        dispatcher.register(Commands.literal("roundaboutMaxFateSkills")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutMaxFateSkills((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                                                .executes(context -> RoundaboutCommands.roundaboutMaxFateSkills(    (CommandSourceStack)context.getSource(),
                                                        EntityArgument.getEntities(context, "targets")
                                        )
                                )
                        ));
        dispatcher.register(Commands.literal("roundaboutClearFateSkills")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutClearFateSkills((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> RoundaboutCommands.roundaboutClearFateSkills(    (CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets")
                                )
                        )
                ));
        dispatcher.register(Commands.literal("roundaboutResetVampireData")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutResetVampireData((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> RoundaboutCommands.roundaboutResetVampireData(    (CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets")
                                )
                        )
                ));
        dispatcher.register(Commands.literal("roundaboutSetVampireSkills")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetVampireSkills((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),
                        0,0,0,0,0,0,
                        0,0,0,0,0,0))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("strength", IntegerArgumentType.integer())
                                .then(Commands.argument("dexterity", IntegerArgumentType.integer())
                                        .then(Commands.argument("resilience", IntegerArgumentType.integer())
                                        .then(Commands.argument("hypnotism", IntegerArgumentType.integer())
                                                .then(Commands.argument("superHearing", IntegerArgumentType.integer())
                                                        .then(Commands.argument("bloodSpeed", IntegerArgumentType.integer())
                                                                .then(Commands.argument("grafting", IntegerArgumentType.integer())
                                                                        .then(Commands.argument("fleshBud", IntegerArgumentType.integer())
                                                                                .then(Commands.argument("daggerSplatter", IntegerArgumentType.integer())
                                                                                        .then(Commands.argument("jump", IntegerArgumentType.integer())
                                                                                                .then(Commands.argument("ripperEyes", IntegerArgumentType.integer())
                                                                                                        .then(Commands.argument("freeze", IntegerArgumentType.integer())
                                                .executes(context -> RoundaboutCommands.roundaboutSetVampireSkills((CommandSourceStack)context.getSource(),
                                                        EntityArgument.getEntities(context, "targets"),
                                                        IntegerArgumentType.getInteger(context, "strength"),
                                                        IntegerArgumentType.getInteger(context,"dexterity"),
                                                        IntegerArgumentType.getInteger(context,"resilience"),
                                                        IntegerArgumentType.getInteger(context,"hypnotism"),
                                                        IntegerArgumentType.getInteger(context,"superHearing"),
                                                        IntegerArgumentType.getInteger(context,"bloodSpeed"),
                                                        IntegerArgumentType.getInteger(context,"grafting"),
                                                        IntegerArgumentType.getInteger(context,"fleshBud"),
                                                        IntegerArgumentType.getInteger(context,"daggerSplatter"),
                                                        IntegerArgumentType.getInteger(context,"jump"),
                                                        IntegerArgumentType.getInteger(context,"ripperEyes"),
                                                        IntegerArgumentType.getInteger(context,"freeze")
                                                ))
                                        )
                                )
                        ))))))))))));
        dispatcher.register(Commands.literal("roundaboutSetVampireSkill")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetVampireSkill((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),
                        0,0))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("skill_number", IntegerArgumentType.integer())
                                        .then(Commands.argument("value", IntegerArgumentType.integer())
                                                .executes(context -> RoundaboutCommands.roundaboutSetVampireSkill((CommandSourceStack)context.getSource(),
                                                        EntityArgument.getEntities(context, "targets"),
                                                        IntegerArgumentType.getInteger(context, "skill_number"),
                                                        IntegerArgumentType.getInteger(context,"value")
                                                ))
                                        )
                                )
                        ));

        dispatcher.register(Commands.literal("roundaboutSetStandExp")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetStandExp((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),DEFAULT_LVL))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("experience", IntegerArgumentType.integer())
                                .executes(context -> RoundaboutCommands.roundaboutSetStandExp((CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets"),IntegerArgumentType.getInteger(context,"experience")))
                        )
                ));
        dispatcher.register(Commands.literal("roundaboutSetHeat")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetHeat((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),DEFAULT_LVL))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("heat", IntegerArgumentType.integer())
                                .executes(context -> RoundaboutCommands.roundaboutSetHeat((CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets"),IntegerArgumentType.getInteger(context,"heat")))
                        )
                ));
        dispatcher.register(Commands.literal("roundaboutSetSwelling")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.roundaboutSetBalloon((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException()),DEFAULT_LVL))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("balloonLevel", IntegerArgumentType.integer())
                                .executes(context -> RoundaboutCommands.roundaboutSetBalloon((CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets"),IntegerArgumentType.getInteger(context,"balloonLevel")))
                        )
                ));
        dispatcher.register(Commands.literal("roundaboutReplenish")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.executeReplenish((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                                .executes(context -> RoundaboutCommands.executeReplenish((CommandSourceStack)context.getSource(),
                                        EntityArgument.getEntities(context, "targets")))
                        )
                );
        dispatcher.register(Commands.literal("roundaboutDaze")
                .requires(source
                        -> source.hasPermission(2))
                .executes(context -> net.hydra.jojomod.RoundaboutCommands.executeDaze((CommandSourceStack)context.getSource(),
                        ImmutableList.of(((CommandSourceStack)context.getSource()).getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> RoundaboutCommands.executeDaze((CommandSourceStack)context.getSource(),
                                EntityArgument.getEntities(context, "targets")))
                )
        );
        dispatcher.register(Commands.literal("roundaboutFogTrapRange")
                        .then(Commands.argument("radius",IntegerArgumentType.integer())
                            .executes(context -> RoundaboutCommands.roundaboutFogTrapRange(context.getSource(), context.getSource().getPlayerOrException() ,IntegerArgumentType.getInteger(context,"radius")))
                ));
        dispatcher.register(Commands.literal("roundaboutSpinSkipItemThrow")
                .requires(source -> source.hasPermission(2))
                .executes(context -> RoundaboutCommands.roundaboutSpinSkipItemThrow(
                        context.getSource(),
                        ImmutableList.of(context.getSource().getEntityOrException())))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(context -> RoundaboutCommands.roundaboutSpinSkipItemThrow(
                                context.getSource(),
                                EntityArgument.getEntities(context, "targets")))
                )
        );
        dispatcher.register(Commands.literal("roundaboutSetPower")
                .requires(source -> source.hasPermission(2))
                .executes(context -> RoundaboutCommands.roundaboutSetPower(
                        context.getSource(),
                        ImmutableList.of(context.getSource().getEntityOrException()),
                        "none"))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("power_name", StringArgumentType.word())
                            .executes(context -> RoundaboutCommands.roundaboutSetPower(
                                    context.getSource(),
                                    EntityArgument.getEntities(context, "targets"),
                                    StringArgumentType.getString(context, "power_name"))))
                )
        );
        dispatcher.register(Commands.literal("roundaboutRemovePower")
                .requires(source -> source.hasPermission(2))
                .executes(context -> RoundaboutCommands.roundaboutRemovePower(
                        context.getSource(),
                        ImmutableList.of(context.getSource().getEntityOrException()),
                        "none"))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .then(Commands.argument("power_name", StringArgumentType.word())
                                .executes(context -> RoundaboutCommands.roundaboutRemovePower(
                                        context.getSource(),
                                        EntityArgument.getEntities(context, "targets"),
                                        StringArgumentType.getString(context, "power_name"))))
                )
        );
    }

}
