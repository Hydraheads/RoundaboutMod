package net.hydra.jojomod.registry;



import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.access.IFireBlock;
import net.hydra.jojomod.block.ModBlocks;
import net.hydra.jojomod.event.ModEffects;
import net.hydra.jojomod.event.powers.ReconstructionEffect;
import net.hydra.jojomod.event.powers.whitesnake.HallucinationEffect;
import net.hydra.jojomod.event.powers.whitesnake.OldEffect;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;

public class FabricEffects extends MobEffect{

    public static final MobEffect C_MOON_DAZE = register("inversion_daze",
            new FabricEffects(MobEffectCategory.HARMFUL, 0xB6DD81));
    public static final MobEffect C_MOON_REPULSION = register("gravity_repulsion",
            new FabricEffects(MobEffectCategory.NEUTRAL, 0x9BC481));
    public static final MobEffect C_MOON_DISTORTION = register("inversion_distortion",
            new FabricEffects(MobEffectCategory.HARMFUL, 0x89C36C));

    public static final MobEffect BLEED = register("bleed", new FabricEffects(MobEffectCategory.HARMFUL, 11994666));
    public static final MobEffect STITCHED = register("stitched", new FabricEffects(MobEffectCategory.NEUTRAL, 11994666));
    public static final MobEffect HEX = register("hex", new FabricEffects(MobEffectCategory.HARMFUL, 11606258)); //old color 16762706
    public static final MobEffect BANISH = register("banish", new FabricEffects(MobEffectCategory.NEUTRAL, 15099838)); //old color 16762706
    public static final MobEffect DOOMED = register("doom", new FabricEffects(MobEffectCategory.HARMFUL, 0));
    public static final MobEffect DOOM_IMMUNITY = register("doom_immunity", new FabricEffects(MobEffectCategory.BENEFICIAL, 0));
    public static final MobEffect STAND_VIRUS = register("stand_virus", new FabricEffects(MobEffectCategory.HARMFUL, 9979490));
    public static final MobEffect CAPTURING_LOVE = register("capturing_love", new FabricEffects(MobEffectCategory.BENEFICIAL, 16772988));
    public static final MobEffect FACELESS = register("faceless", new FabricEffects(MobEffectCategory.HARMFUL, 10329495));
    public static final MobEffect MELTING =
            register("melting", new FabricEffects(MobEffectCategory.HARMFUL, 10329495)
                            .addAttributeModifier(Attributes.MAX_HEALTH,"6107DE5E-7CE8-4030-940E-514C1F160890",-0.7, AttributeModifier.Operation.ADDITION)
            );
    public static final MobEffect STAND_MELTING =
            register("stand_melting", new FabricEffects(MobEffectCategory.HARMFUL, 10329495)
            );
    public static final MobEffect GRAVITY_FLIP =
            register("gravity_flip", new FabricEffects(MobEffectCategory.NEUTRAL, 4906114));
    public static final MobEffect WARDING =
            register("warding", new FabricEffects(MobEffectCategory.BENEFICIAL, 16760283));
    public static final MobEffect SWITCH =
            register("switch", new FabricEffects(MobEffectCategory.HARMFUL, 9974431));
    public static final MobEffect VAMPIRE_BLOOD =
            register("vampire_blood", new FabricEffects(MobEffectCategory.HARMFUL, 8662571));
    public static final MobEffect SINGE =
            register("singe", new FabricEffects(MobEffectCategory.HARMFUL, 15428404));
    public static final MobEffect UNBALANCED =
            register("unbalanced", new FabricEffects(MobEffectCategory.HARMFUL, 2738639));
    public static final MobEffect MOLD =
            register("mold", new FabricEffects(MobEffectCategory.HARMFUL, 0));
    public static final MobEffect CRIPPLED = register("crippled", new FabricEffects(MobEffectCategory.HARMFUL, 725255)
            .addAttributeModifier(Attributes.MOVEMENT_SPEED,"6107DE5E-7CE8-4030-940E-514C1F160890",-0.3, AttributeModifier.Operation.MULTIPLY_TOTAL)
    );

    public static final MobEffect IMPRINTING =
            register("imprinting", new FabricEffects(MobEffectCategory.NEUTRAL, 16134815));
    public static final MobEffect SWAPPED =
            register("swapped", new FabricEffects(MobEffectCategory.NEUTRAL, 16134815)
                    .addAttributeModifier(Attributes.MAX_HEALTH,"6107DE5A-7CE8-4030-940E-514C1F160890",-2, AttributeModifier.Operation.ADDITION)
            );
    public static final MobEffect FORTIFICATION =
            register("fortification", new FabricEffects(MobEffectCategory.BENEFICIAL, 3137792));


    public static final MobEffect HALLUCINATION = register("hallucination", new HallucinationEffect());
    public static final MobEffect OLD = register("old", new OldEffect());
    public static final MobEffect SLEEPING = register("sleeping", new FabricEffects(MobEffectCategory.HARMFUL, 0x9BA9E8));
    public static final MobEffect REFRESHED =
            register("refreshed", new FabricEffects(MobEffectCategory.BENEFICIAL, 13302495));
    public static final MobEffect INFINITE_SPIN =
            register("infinite_spin", new FabricEffects(MobEffectCategory.HARMFUL, 16411584));
    public static final MobEffect HAZE_VIRUS =
            register("haze_virus", new FabricEffects(MobEffectCategory.HARMFUL, 10824365));
    public static final MobEffect DISTORTION_VIRUS =
            register("distortion_virus", new FabricEffects(MobEffectCategory.HARMFUL, 10824365));
    public static final MobEffect VIRUS_IMMUNITY =
            register("virus_immunity", new FabricEffects(MobEffectCategory.BENEFICIAL, 10824365));
    public static final MobEffect RECONSTRUCTION = register("reconstruction", new ReconstructionEffect());
    public static final MobEffect ATAXIA = register("ataxia", new FabricEffects(MobEffectCategory.HARMFUL, 0));

    protected FabricEffects(MobEffectCategory mobEffectCategory, int i) {
        super(mobEffectCategory, i);
    }

    private static MobEffect register(String $$1, MobEffect $$2) {
        return Registry.register(BuiltInRegistries.MOB_EFFECT, new ResourceLocation(Roundabout.MOD_ID, $$1), $$2);
    }


    public static void register(){
        ModEffects.BLEED = BLEED;
        ModEffects.C_MOON_DAZE = C_MOON_DAZE;
        ModEffects.C_MOON_REPULSION = C_MOON_REPULSION;
        ModEffects.C_MOON_DISTORTION = C_MOON_DISTORTION;

        ModEffects.STITCHED = STITCHED;
        ModEffects.HEX = HEX;
        ModEffects.BANISH = BANISH;
        ModEffects.DOOMED = DOOMED;
        ModEffects.DOOM_IMMUNITY = DOOM_IMMUNITY;
        ModEffects.STAND_VIRUS = STAND_VIRUS;
        ModEffects.CAPTURING_LOVE = CAPTURING_LOVE;
        ModEffects.FACELESS = FACELESS;
        ModEffects.MELTING = MELTING;
        ModEffects.STAND_MELTING = STAND_MELTING;
        ModEffects.GRAVITY_FLIP = GRAVITY_FLIP;
        ModEffects.WARDING = WARDING;
        ModEffects.SINGE = SINGE;
        ModEffects.SWITCH = SWITCH;
        ModEffects.VAMPIRE_BLOOD = VAMPIRE_BLOOD;
        ModEffects.UNBALANCED = UNBALANCED;
        ModEffects.MOLD = MOLD;
        ModEffects.CRIPPLED = CRIPPLED;
        ModEffects.HALLUCINATION = HALLUCINATION;
        ModEffects.OLD = OLD;
        ModEffects.SLEEPING = SLEEPING;
        ModEffects.REFRESHED = REFRESHED;
        ModEffects.INFINITE_SPIN = INFINITE_SPIN;
        ModEffects.HAZE_VIRUS = HAZE_VIRUS;
        ModEffects.DISTORTION_VIRUS = DISTORTION_VIRUS;
        ModEffects.VIRUS_IMMUNITY = VIRUS_IMMUNITY;
        ModEffects.IMPRINTING = IMPRINTING;
        ModEffects.SWAPPED = SWAPPED;
        ModEffects.FORTIFICATION = FORTIFICATION;
        ModEffects.RECONSTRUCTION = RECONSTRUCTION;
        ModEffects.ATAXIA = ATAXIA;
    }
}
