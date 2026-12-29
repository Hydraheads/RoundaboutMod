package net.hydra.jojomod.registry;



import net.hydra.jojomod.Roundabout;
import net.hydra.jojomod.event.powers.ReconstructionEffect;
import net.hydra.jojomod.event.powers.whitesnake.HallucinationEffect;
import net.hydra.jojomod.event.powers.whitesnake.OldEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ForgeEffects{

    public static final DeferredRegister<MobEffect> POTION_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Roundabout.MOD_ID);
    public static final RegistryObject<MobEffect> C_MOON_DAZE =
            POTION_EFFECTS.register("inversion_daze", () ->
                    new Effect(MobEffectCategory.HARMFUL, 0xB6DD81));
    public static final RegistryObject<MobEffect> C_MOON_REPULSION =
            POTION_EFFECTS.register("gravity_repulsion", () ->
                    new Effect(MobEffectCategory.NEUTRAL, 0x9BC481));
    public static final RegistryObject<MobEffect> C_MOON_DISTORTION =
            POTION_EFFECTS.register("inversion_distortion", () ->
                    new Effect(MobEffectCategory.HARMFUL, 0x89C36C));

    public static final RegistryObject<MobEffect> BLEED =
            POTION_EFFECTS.register("bleed", () ->
                    new Effect(MobEffectCategory.HARMFUL, 11994666)
            );
    public static final RegistryObject<MobEffect> STITCHED =
            POTION_EFFECTS.register("stitched", () ->
                    new Effect(MobEffectCategory.NEUTRAL, 11994666)
            );
    public static final RegistryObject<MobEffect> HEX =
            POTION_EFFECTS.register("hex", () ->
                    new Effect(MobEffectCategory.HARMFUL, 11606258)
            );
    public static final RegistryObject<MobEffect> BANISH =
            POTION_EFFECTS.register("banish", () ->
                    new Effect(MobEffectCategory.HARMFUL, 15099838)
            );
    public static final RegistryObject<MobEffect> DOOMED =
            POTION_EFFECTS.register("doom", () ->
                    new Effect(MobEffectCategory.HARMFUL, 0)
            );
    public static final RegistryObject<MobEffect> DOOM_IMMUNITY =
            POTION_EFFECTS.register("doom_immunity", () ->
                    new Effect(MobEffectCategory.BENEFICIAL, 0)
            );
    public static final RegistryObject<MobEffect> SWITCH =
            POTION_EFFECTS.register("switch", () ->
                    new Effect(MobEffectCategory.HARMFUL, 9974431)
            );
    public static final RegistryObject<MobEffect> STAND_VIRUS =
            POTION_EFFECTS.register("stand_virus", () ->
                    new Effect(MobEffectCategory.HARMFUL, 9979490)
            );
    public static final RegistryObject<MobEffect> CAPTURING_LOVE =
            POTION_EFFECTS.register("capturing_love", () ->
                    new Effect(MobEffectCategory.BENEFICIAL, 16772988)
            );
    public static final RegistryObject<MobEffect> FACELESS =
            POTION_EFFECTS.register("faceless", () ->
                    new Effect(MobEffectCategory.HARMFUL, 10329495)
            );
    public static final RegistryObject<MobEffect> MELTING =
            POTION_EFFECTS.register("melting", () ->
                    new Effect(MobEffectCategory.HARMFUL, 10329495)
                            .addAttributeModifier(Attributes.MAX_HEALTH,"6107DE5E-7CE8-4030-940E-514C1F160890",-0.7, AttributeModifier.Operation.ADDITION)
            );
    public static final RegistryObject<MobEffect> STAND_MELTING =
            POTION_EFFECTS.register("stand_melting", () ->
                    new Effect(MobEffectCategory.HARMFUL, 10329495)
            );
    public static final RegistryObject<MobEffect> GRAVITY_FLIP =
            POTION_EFFECTS.register("gravity_flip", () ->
                    new Effect(MobEffectCategory.HARMFUL, 4906114));
    public static final RegistryObject<MobEffect> WARDING =
            POTION_EFFECTS.register("warding", () ->
                    new Effect(MobEffectCategory.BENEFICIAL, 16760283));
    public static final RegistryObject<MobEffect> VAMPIRE_BLOOD =
            POTION_EFFECTS.register("vampire_blood", () ->
                    new Effect(MobEffectCategory.HARMFUL, 8662571));
    public static final RegistryObject<MobEffect> SINGE =
            POTION_EFFECTS.register("singe", () ->
                    new Effect(MobEffectCategory.HARMFUL, 15428404));
    public static final RegistryObject<MobEffect> UNBALANCED =
            POTION_EFFECTS.register("unbalanced", () ->
                    new Effect(MobEffectCategory.HARMFUL, 2738639));
    public static final RegistryObject<MobEffect> MOLD =
            POTION_EFFECTS.register("mold", () ->
                    new Effect(MobEffectCategory.HARMFUL, 0));
    public static final RegistryObject<MobEffect> CRIPPLED =
            POTION_EFFECTS.register("crippled", () ->
                    new Effect(MobEffectCategory.HARMFUL, 725255)
                            .addAttributeModifier(Attributes.MOVEMENT_SPEED,"6107DE5E-7CE8-4030-940E-514C1F160890",-0.3, AttributeModifier.Operation.MULTIPLY_TOTAL));
    public static final RegistryObject<MobEffect> HALLUCINATION =
            POTION_EFFECTS.register("hallucination", HallucinationEffect::new);
    public static final RegistryObject<MobEffect> OLD = POTION_EFFECTS.register("old", OldEffect::new);
    public static final RegistryObject<MobEffect> SLEEPING = POTION_EFFECTS.register("sleeping", () ->
            new Effect(MobEffectCategory.HARMFUL, 0x9BA9E8));
    public static final RegistryObject<MobEffect> REFRESHED =
            POTION_EFFECTS.register("refreshed", () ->
                    new Effect(MobEffectCategory.BENEFICIAL, 13302495)
            );
    public static final RegistryObject<MobEffect> INFINITE_SPIN =
            POTION_EFFECTS.register("infinite_spin", () ->
                    new Effect(MobEffectCategory.HARMFUL, 16411584)
            );
    public static final RegistryObject<MobEffect> HAZE_VIRUS =
            POTION_EFFECTS.register("haze_virus", () ->
                    new Effect(MobEffectCategory.HARMFUL, 10824365)
            );
    public static final RegistryObject<MobEffect> DISTORTION_VIRUS =
            POTION_EFFECTS.register("distortion_virus", () ->
                    new Effect(MobEffectCategory.HARMFUL, 10824365)
            );
    public static final RegistryObject<MobEffect> VIRUS_IMMUNITY =
            POTION_EFFECTS.register("virus_immunity", () ->
                    new Effect(MobEffectCategory.BENEFICIAL, 10824365)
            );
    public static final RegistryObject<MobEffect> IMPRINTING =
            POTION_EFFECTS.register("imprinting", () ->
                    new Effect(MobEffectCategory.NEUTRAL, 16134815)
            );
    public static final RegistryObject<MobEffect> SWAPPED =
            POTION_EFFECTS.register("swapped", () ->
                    new Effect(MobEffectCategory.NEUTRAL, 16134815).
                            addAttributeModifier(Attributes.MAX_HEALTH,"6107DE5A-7CE8-4030-940E-514C1F160890",-2, AttributeModifier.Operation.ADDITION)
            );
    public static final RegistryObject<MobEffect> FORTIFICATION =
            POTION_EFFECTS.register("fortification", () ->
                    new Effect(MobEffectCategory.BENEFICIAL, 3137792)
            );
    public static final RegistryObject<MobEffect> RECONSTRUCTION = POTION_EFFECTS.register("reconstruction", ReconstructionEffect::new);
    public static final RegistryObject<MobEffect> ATAXIA =
            POTION_EFFECTS.register("ataxia", () ->
                    new Effect(MobEffectCategory.HARMFUL, 0)
            );

    public static class Effect extends MobEffect{
        public Effect(MobEffectCategory typeIn, int liquidColorIn) {

            super(typeIn, liquidColorIn);
        }

    }

}
