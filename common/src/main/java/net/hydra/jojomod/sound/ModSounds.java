package net.hydra.jojomod.sound;

import net.hydra.jojomod.Roundabout;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

public class ModSounds {

    /** Defines sound files... but JSON files are still needed to complete registration!
     * Also, forge and Fabric must register the sounds.*/
    public static final String SUMMON_SOUND = "summon_sound";
    public static final ResourceLocation SUMMON_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_SOUND);
    public static SoundEvent SUMMON_SOUND_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_SOUND_ID);
    public static final String STAND_ARROW_CHARGE = "stand_arrow_charge";
    public static final ResourceLocation STAND_ARROW_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_ARROW_CHARGE);
    public static SoundEvent STAND_ARROW_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(STAND_ARROW_CHARGE_ID);
    public static final String STAND_ARROW_USE = "stand_arrow_use";
    public static final ResourceLocation STAND_ARROW_USE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_ARROW_USE);
    public static SoundEvent STAND_ARROW_USE_EVENT = SoundEvent.createVariableRangeEvent(STAND_ARROW_USE_ID);

    public static final String INHALE = "inhale";
    public static final ResourceLocation INHALE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+INHALE);
    public static SoundEvent INHALE_EVENT = SoundEvent.createVariableRangeEvent(INHALE_ID);

    public static final String TERRIER_SOUND = "terrier_pass";
    public static final ResourceLocation TERRIER_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TERRIER_SOUND);
    public static SoundEvent TERRIER_SOUND_EVENT = SoundEvent.createVariableRangeEvent(TERRIER_SOUND_ID);

    public static final String SNAKE_IDLE = "snake_idle";
    public static final ResourceLocation SNAKE_IDLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNAKE_IDLE);
    public static SoundEvent SNAKE_IDLE_EVENT = SoundEvent.createVariableRangeEvent(SNAKE_IDLE_ID);
    public static final String SNAKE_HURT = "snake_hurt";
    public static final ResourceLocation SNAKE_HURT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNAKE_HURT);
    public static SoundEvent SNAKE_HURT_EVENT = SoundEvent.createVariableRangeEvent(SNAKE_HURT_ID);
    public static final String SNAKE_ATTACK = "snake_attack";
    public static final ResourceLocation SNAKE_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNAKE_ATTACK);
    public static SoundEvent SNAKE_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(SNAKE_ATTACK_ID);
    public static final String SNAKE_DIE = "snake_die";
    public static final ResourceLocation SNAKE_DIE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNAKE_DIE);
    public static SoundEvent SNAKE_DIE_EVENT = SoundEvent.createVariableRangeEvent(SNAKE_DIE_ID);
    public static final String SNAKE_STEP = "snake_step";
    public static final ResourceLocation SNAKE_STEP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNAKE_STEP);
    public static SoundEvent SNAKE_STEP_EVENT = SoundEvent.createVariableRangeEvent(SNAKE_STEP_ID);

    public static final String PIRANHA_HURT = "piranha_hurt";
    public static final ResourceLocation PIRANHA_HURT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PIRANHA_HURT);
    public static SoundEvent PIRANHA_HURT_EVENT = SoundEvent.createVariableRangeEvent(PIRANHA_HURT_ID);
    public static final String PIRANHA_DIES = "piranha_dies";
    public static final ResourceLocation PIRANHA_DIES_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PIRANHA_DIES);
    public static SoundEvent PIRANHA_DIES_EVENT = SoundEvent.createVariableRangeEvent(PIRANHA_DIES_ID);
    public static final String PIRANHA_FLOP = "piranha_flop";
    public static final ResourceLocation PIRANHA_FLOP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PIRANHA_FLOP);
    public static SoundEvent PIRANHA_FLOP_EVENT = SoundEvent.createVariableRangeEvent(PIRANHA_FLOP_ID);

    public static final String SIGN_HIT = "sign_hit";
    public static final ResourceLocation SIGN_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SIGN_HIT);
    public static SoundEvent SIGN_HIT_EVENT = SoundEvent.createVariableRangeEvent(SIGN_HIT_ID);
    public static final String BONE_CHOMP = "bone_chomp";
    public static final ResourceLocation BONE_CHOMP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BONE_CHOMP);
    public static SoundEvent BONE_CHOMP_EVENT = SoundEvent.createVariableRangeEvent(BONE_CHOMP_ID);

    public static final String SKIP_TIME_1 = "skip_time_1";
    public static final ResourceLocation SKIP_TIME_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SKIP_TIME_1);
    public static SoundEvent SKIP_TIME_1_EVENT = SoundEvent.createVariableRangeEvent(SKIP_TIME_1_ID);

    public static final String SKIP_TIME_2 = "skip_time_2";
    public static final ResourceLocation SKIP_TIME_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SKIP_TIME_2);
    public static SoundEvent SKIP_TIME_2_EVENT = SoundEvent.createVariableRangeEvent(SKIP_TIME_2_ID);

    public static final String TIME_ERASE_FULL = "time_erase_full";
    public static final ResourceLocation TIME_ERASE_FULL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_ERASE_FULL);
    public static SoundEvent TIME_ERASE_FULL_EVENT = SoundEvent.createVariableRangeEvent(TIME_ERASE_FULL_ID);
    public static final String TIME_ERASE_END = "time_erase_end";
    public static final ResourceLocation TIME_ERASE_END_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_ERASE_END);
    public static SoundEvent TIME_ERASE_END_EVENT = SoundEvent.createVariableRangeEvent(TIME_ERASE_END_ID);

    public static final String HOLOGRAM_START = "king_hologram";
    public static final ResourceLocation HOLOGRAM_START_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HOLOGRAM_START);
    public static SoundEvent HOLOGRAM_START_EVENT = SoundEvent.createVariableRangeEvent(HOLOGRAM_START_ID);
    public static final String HOLOGRAM_END = "hologram_end";
    public static final ResourceLocation HOLOGRAM_END_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HOLOGRAM_END);
    public static SoundEvent HOLOGRAM_END_EVENT = SoundEvent.createVariableRangeEvent(HOLOGRAM_END_ID);
    public static final String KING_BLOOD_SPLASH = "king_blood_splash";
    public static final ResourceLocation KING_BLOOD_SPLASH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KING_BLOOD_SPLASH);
    public static SoundEvent KING_BLOOD_SPLASH_EVENT = SoundEvent.createVariableRangeEvent(KING_BLOOD_SPLASH_ID);
    public static final String BLOOD_SLICE = "blood_slice";
    public static final ResourceLocation BLOOD_SLICE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOOD_SLICE);
    public static SoundEvent BLOOD_SLICE_EVENT = SoundEvent.createVariableRangeEvent(BLOOD_SLICE_ID);


    public static final String OVA_THE_WORLD = "ova_the_world";
    public static final ResourceLocation OVA_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_THE_WORLD);
    public static SoundEvent OVA_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(OVA_THE_WORLD_ID);
    public static final String OVA_THE_WORLD_2 = "ova_the_world_2";
    public static final ResourceLocation OVA_THE_WORLD_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_THE_WORLD_2);
    public static SoundEvent OVA_THE_WORLD_2_EVENT = SoundEvent.createVariableRangeEvent(OVA_THE_WORLD_2_ID);
    public static final String OVA_BARRAGE = "ova_barrage";
    public static final ResourceLocation OVA_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_BARRAGE);
    public static SoundEvent OVA_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(OVA_BARRAGE_ID);
    public static final String OVA_BARRAGE_2 = "ova_barrage_2";
    public static final ResourceLocation OVA_BARRAGE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_BARRAGE_2);
    public static SoundEvent OVA_BARRAGE_2_EVENT = SoundEvent.createVariableRangeEvent(OVA_BARRAGE_2_ID);
    public static final String OVA_MUDA = "ova_muda";
    public static final ResourceLocation OVA_MUDA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_MUDA);
    public static SoundEvent OVA_MUDA_EVENT = SoundEvent.createVariableRangeEvent(OVA_MUDA_ID);
    public static final String OVA_MUDA_2 = "ova_muda_2";
    public static final ResourceLocation OVA_MUDA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_MUDA_2);
    public static SoundEvent OVA_MUDA_2_EVENT = SoundEvent.createVariableRangeEvent(OVA_MUDA_2_ID);
    public static final String OVA_SUMMON_THE_WORLD = "ova_summon_the_world";
    public static final ResourceLocation OVA_SUMMON_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_SUMMON_THE_WORLD);
    public static SoundEvent OVA_SUMMON_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(OVA_SUMMON_THE_WORLD_ID);
    public static final String OVA_TIME_RESUME = "ova_time_resume";
    public static final ResourceLocation OVA_TIME_RESUME_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_TIME_RESUME);
    public static SoundEvent OVA_TIME_RESUME_EVENT = SoundEvent.createVariableRangeEvent(OVA_TIME_RESUME_ID);
    public static final String OVA_SHORT_TS = "ova_short_ts";
    public static final ResourceLocation OVA_SHORT_TS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_SHORT_TS);
    public static SoundEvent OVA_SHORT_TS_EVENT = SoundEvent.createVariableRangeEvent(OVA_SHORT_TS_ID);
    public static final String OVA_LONG_TS = "ova_long_ts";
    public static final ResourceLocation OVA_LONG_TS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_LONG_TS);
    public static SoundEvent OVA_LONG_TS_EVENT = SoundEvent.createVariableRangeEvent(OVA_LONG_TS_ID);
    public static final String OVA_SP_TS = "ova_sp_ts";
    public static final ResourceLocation OVA_SP_TS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_SP_TS);
    public static SoundEvent OVA_SP_TS_EVENT = SoundEvent.createVariableRangeEvent(OVA_SP_TS_ID);
    public static final String TWAU_HEY = "twau_hey";
    public static final ResourceLocation TWAU_HEY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_HEY);
    public static SoundEvent TWAU_HEY_EVENT = SoundEvent.createVariableRangeEvent(TWAU_HEY_ID);
    public static final String TWAU_THE_WORLD = "twau_the_world";
    public static final ResourceLocation TWAU_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_THE_WORLD);
    public static SoundEvent TWAU_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(TWAU_THE_WORLD_ID);
    public static final String TWAU_TIMESTOP = "twau_timestop";
    public static final ResourceLocation TWAU_TIMESTOP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_TIMESTOP);
    public static SoundEvent TWAU_TIMESTOP_EVENT = SoundEvent.createVariableRangeEvent(TWAU_TIMESTOP_ID);
    public static final String TWAU_TIMESTOP_2 = "twau_timestop_2";
    public static final ResourceLocation TWAU_TIMESTOP_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_TIMESTOP_2);
    public static SoundEvent TWAU_TIMESTOP_2_EVENT = SoundEvent.createVariableRangeEvent(TWAU_TIMESTOP_2_ID);
    public static final String TWAU_USHA = "twau_usha";
    public static final ResourceLocation TWAU_USHA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_USHA);
    public static SoundEvent TWAU_USHA_EVENT = SoundEvent.createVariableRangeEvent(TWAU_USHA_ID);
    public static final String TWAU_MUDA = "twau_muda";
    public static final ResourceLocation TWAU_MUDA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_MUDA);
    public static SoundEvent TWAU_MUDA_EVENT = SoundEvent.createVariableRangeEvent(TWAU_MUDA_ID);
    public static final String TWAU_MUDA_2 = "twau_muda_2";
    public static final ResourceLocation TWAU_MUDA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_MUDA_2);
    public static SoundEvent TWAU_MUDA_2_EVENT = SoundEvent.createVariableRangeEvent(TWAU_MUDA_2_ID);
    public static final String TWAU_MUDA_3 = "twau_muda_3";
    public static final ResourceLocation TWAU_MUDA_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_MUDA_3);
    public static SoundEvent TWAU_MUDA_3_EVENT = SoundEvent.createVariableRangeEvent(TWAU_MUDA_3_ID);
    public static final String TWAU_BARRAGE = "twau_barrage";
    public static final ResourceLocation TWAU_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_BARRAGE);
    public static SoundEvent TWAU_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(TWAU_BARRAGE_ID);
    public static final String TWAU_BARRAGE_2 = "twau_barrage_2";
    public static final ResourceLocation TWAU_BARRAGE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_BARRAGE_2);
    public static SoundEvent TWAU_BARRAGE_2_EVENT = SoundEvent.createVariableRangeEvent(TWAU_BARRAGE_2_ID);
    public static final String TWAU_WRY = "twau_wry";
    public static final ResourceLocation TWAU_WRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TWAU_WRY);
    public static SoundEvent TWAU_WRY_EVENT = SoundEvent.createVariableRangeEvent(TWAU_WRY_ID);
    public static final String OVA_PLATINUM_BARRAGE = "ova_platinum_barrage";
    public static final ResourceLocation OVA_PLATINUM_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_PLATINUM_BARRAGE);
    public static SoundEvent OVA_PLATINUM_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(OVA_PLATINUM_BARRAGE_ID);
    public static final String OVA_PLATINUM_ORA = "ova_platinum_ora";
    public static final ResourceLocation OVA_PLATINUM_ORA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_PLATINUM_ORA);
    public static SoundEvent OVA_PLATINUM_ORA_EVENT = SoundEvent.createVariableRangeEvent(OVA_PLATINUM_ORA_ID);
    public static final String OVA_PLATINUM_ORA_2 = "ova_platinum_ora_2";
    public static final ResourceLocation OVA_PLATINUM_ORA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_PLATINUM_ORA_2);
    public static SoundEvent OVA_PLATINUM_ORA_2_EVENT = SoundEvent.createVariableRangeEvent(OVA_PLATINUM_ORA_2_ID);
    public static final String OVA_PLATINUM_ORA_3 = "ova_platinum_ora_3";
    public static final ResourceLocation OVA_PLATINUM_ORA_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_PLATINUM_ORA_3);
    public static SoundEvent OVA_PLATINUM_ORA_3_EVENT = SoundEvent.createVariableRangeEvent(OVA_PLATINUM_ORA_3_ID);
    public static final String OVA_PLATINUM_ORA_4 = "ova_platinum_ora_4";
    public static final ResourceLocation OVA_PLATINUM_ORA_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_PLATINUM_ORA_4);
    public static SoundEvent OVA_PLATINUM_ORA_4_EVENT = SoundEvent.createVariableRangeEvent(OVA_PLATINUM_ORA_4_ID);
    public static final String WORLD_SUMMON_SOUND = "summon_world";
    public static final ResourceLocation WORLD_SUMMON_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+WORLD_SUMMON_SOUND);
    public static SoundEvent WORLD_SUMMON_SOUND_EVENT = SoundEvent.createVariableRangeEvent(WORLD_SUMMON_SOUND_ID);
    public static final String DSP_SUMMON = "dsp_summon";
    public static final ResourceLocation DSP_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DSP_SUMMON);
    public static SoundEvent DSP_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(DSP_SUMMON_ID);


    public static final String SUMMON_D4C = "summon_d4c";
    public static final ResourceLocation SUMMON_D4C_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_D4C);
    public static SoundEvent SUMMON_D4C_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_D4C_ID);


    public static final String J_ANUBIS_HIT_1 = "j_anubis_hit_1";
    public static final ResourceLocation J_ANUBIS_HIT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+J_ANUBIS_HIT_1);
    public static SoundEvent J_ANUBIS_HIT_1_EVENT = SoundEvent.createVariableRangeEvent(J_ANUBIS_HIT_1_ID);
    public static final String J_ANUBIS_HIT_2 = "j_anubis_hit_2";
    public static final ResourceLocation J_ANUBIS_HIT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+J_ANUBIS_HIT_2);
    public static SoundEvent J_ANUBIS_HIT_2_EVENT = SoundEvent.createVariableRangeEvent(J_ANUBIS_HIT_2_ID);
    public static final String J_ANUBIS_HIT_3 = "j_anubis_hit_3";
    public static final ResourceLocation J_ANUBIS_HIT_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+J_ANUBIS_HIT_3);
    public static SoundEvent J_ANUBIS_HIT_3_EVENT = SoundEvent.createVariableRangeEvent(J_ANUBIS_HIT_3_ID);
    public static final String J_ANUBIS_MISS_1 = "j_anubis_miss_1";
    public static final ResourceLocation J_ANUBIS_MISS_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+J_ANUBIS_MISS_1);
    public static SoundEvent J_ANUBIS_MISS_1_EVENT = SoundEvent.createVariableRangeEvent(J_ANUBIS_MISS_1_ID);
    public static final String J_ANUBIS_MISS_2 = "j_anubis_miss_2";
    public static final ResourceLocation J_ANUBIS_MISS_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+J_ANUBIS_MISS_2);
    public static SoundEvent J_ANUBIS_MISS_2_EVENT = SoundEvent.createVariableRangeEvent(J_ANUBIS_MISS_2_ID);
    public static final String J_ANUBIS_MISS_3 = "j_anubis_miss_3";
    public static final ResourceLocation J_ANUBIS_MISS_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+J_ANUBIS_MISS_3);
    public static SoundEvent J_ANUBIS_MISS_3_EVENT = SoundEvent.createVariableRangeEvent(J_ANUBIS_MISS_3_ID);

    public static final String D4C_CLONE = "d4c_clone";
    public static final ResourceLocation D4C_CLONE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_CLONE);
    public static SoundEvent D4C_CLONE_EVENT = SoundEvent.createVariableRangeEvent(D4C_CLONE_ID);

    public static final String SPECIAL_CHEST = "special_chest";
    public static final ResourceLocation SPECIAL_CHEST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SPECIAL_CHEST);
    public static SoundEvent SPECIAL_CHEST_EVENT = SoundEvent.createVariableRangeEvent(SPECIAL_CHEST_ID);

    public static final String D4C_PORTAL = "d4c_portal";
    public static final ResourceLocation D4C_PORTAL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_PORTAL);
    public static SoundEvent D4C_PORTAL_EVENT = SoundEvent.createVariableRangeEvent(D4C_PORTAL_ID);

    public static final String BLOCK_ATTRACT = "block_attract";
    public static final ResourceLocation BLOCK_ATTRACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOCK_ATTRACT);
    public static SoundEvent BLOCK_ATTRACT_EVENT = SoundEvent.createVariableRangeEvent(BLOCK_ATTRACT_ID);

    public static final String D4C_COPY_BLOCK = "d4c_copy_block";
    public static final ResourceLocation D4C_COPY_BLOCK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_COPY_BLOCK);
    public static SoundEvent D4C_COPY_BLOCK_EVENT = SoundEvent.createVariableRangeEvent(D4C_COPY_BLOCK_ID);

    public static final String DOJYAN_1 = "dojyan_1";
    public static final ResourceLocation DOJYAN_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DOJYAN_1);
    public static SoundEvent DOJYAN_1_EVENT = SoundEvent.createVariableRangeEvent(DOJYAN_1_ID);
    public static final String DOJYAN_2 = "dojyan_2";
    public static final ResourceLocation DOJYAN_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DOJYAN_2);
    public static SoundEvent DOJYAN_2_EVENT = SoundEvent.createVariableRangeEvent(DOJYAN_2_ID);

    public static final String D4C_FUSE = "d4c_fuse";
    public static final ResourceLocation D4C_FUSE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_FUSE);
    public static SoundEvent D4C_FUSE_EVENT = SoundEvent.createVariableRangeEvent(D4C_FUSE_ID);

    public static final String D4C_FUSION_START = "d4c_fusion_start";
    public static final ResourceLocation D4C_FUSION_START_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_FUSION_START);
    public static SoundEvent D4C_FUSION_START_EVENT = SoundEvent.createVariableRangeEvent(D4C_FUSION_START_ID);

    public static final String WORLD_MERGE = "world_merge";
    public static final ResourceLocation WORLD_MERGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+WORLD_MERGE);
    public static SoundEvent WORLD_MERGE_EVENT = SoundEvent.createVariableRangeEvent(WORLD_MERGE_ID);

    public static final String DISC_INSERT = "disc_insert";
    public static final ResourceLocation DISC_INSERT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DISC_INSERT);
    public static SoundEvent DISC_INSERT_EVENT = SoundEvent.createVariableRangeEvent(DISC_INSERT_ID);
    public static final String DISC_REMOVE = "disc_remove";
    public static final ResourceLocation DISC_REMOVE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DISC_REMOVE);
    public static SoundEvent DISC_REMOVE_EVENT = SoundEvent.createVariableRangeEvent(DISC_REMOVE_ID);


    public static final String SUMMON_CALIFORNIA = "summon_california";
    public static final ResourceLocation SUMMON_CALIFORNIA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_CALIFORNIA);
    public static SoundEvent SUMMON_CALIFORNIA_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_CALIFORNIA_ID);

    public static final String CHESS_PLACE = "chess_place";
    public static final ResourceLocation CHESS_PLACE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CHESS_PLACE);
    public static SoundEvent CHESS_PLACE_EVENT = SoundEvent.createVariableRangeEvent(CHESS_PLACE_ID);

    public static final String CHESS_BREAK = "chess_break";
    public static final ResourceLocation CHESS_BREAK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CHESS_BREAK);
    public static SoundEvent CHESS_BREAK_EVENT = SoundEvent.createVariableRangeEvent(CHESS_BREAK_ID);

    public static final String CKB_STEAL = "ckb_steal";
    public static final ResourceLocation CKB_STEAL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CKB_STEAL);
    public static SoundEvent CKB_STEAL_EVENT = SoundEvent.createVariableRangeEvent(CKB_STEAL_ID);

    public static final String CKB_YES = "ckb_yes";
    public static final ResourceLocation CKB_YES_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CKB_YES);
    public static SoundEvent CKB_YES_EVENT = SoundEvent.createVariableRangeEvent(CKB_YES_ID);

    public static final String CKB_NO = "ckb_no";
    public static final ResourceLocation CKB_NO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CKB_NO);
    public static SoundEvent CKB_NO_EVENT = SoundEvent.createVariableRangeEvent(CKB_NO_ID);

    public static final String CKB_ATTACK = "ckb_attack";
    public static final ResourceLocation CKB_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CKB_ATTACK);
    public static SoundEvent CKB_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(CKB_ATTACK_ID);

    public static final String CKB_TILE = "ckb_tile";
    public static final ResourceLocation CKB_TILE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CKB_TILE);
    public static SoundEvent CKB_TILE_EVENT = SoundEvent.createVariableRangeEvent(CKB_TILE_ID);

    public static final String SUMMON_OASIS = "summon_oasis";
    public static final ResourceLocation SUMMON_OASIS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_OASIS);
    public static SoundEvent SUMMON_OASIS_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_OASIS_ID);

    public static final String OASIS_MUD_HIT = "oasis_mud_hit";
    public static final ResourceLocation OASIS_MUD_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OASIS_MUD_HIT);
    public static SoundEvent OASIS_MUD_HIT_EVENT = SoundEvent.createVariableRangeEvent(OASIS_MUD_HIT_ID);

    public static final String CKB_PLACE = "ckb_place";
    public static final ResourceLocation CKB_PLACE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CKB_PLACE);
    public static SoundEvent CKB_PLACE_EVENT = SoundEvent.createVariableRangeEvent(CKB_PLACE_ID);

    public static final String CHESS_PIECE = "chess_piece";
    public static final ResourceLocation CHESS_PIECE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CHESS_PIECE);
    public static SoundEvent CHESS_PIECE_EVENT = SoundEvent.createVariableRangeEvent(CHESS_PIECE_ID);

    public static final String HEART_SPARKLE = "heart_sparkle";
    public static final ResourceLocation HEART_SPARKLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEART_SPARKLE);
    public static SoundEvent HEART_SPARKLE_EVENT = SoundEvent.createVariableRangeEvent(HEART_SPARKLE_ID);


    public static final String STAR_SUMMON_SOUND = "summon_star";
    public static final ResourceLocation STAR_SUMMON_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_SUMMON_SOUND);
    public static SoundEvent STAR_SUMMON_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_SUMMON_SOUND_ID);

    public static final String SUMMON_MANDOM = "summon_mandom";
    public static final ResourceLocation SUMMON_MANDOM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_MANDOM);
    public static SoundEvent SUMMON_MANDOM_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_MANDOM_ID);

    public static final String WHITE_ALBUM_SUMMON = "white_album_summon";
    public static final ResourceLocation WHITE_ALBUM_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+WHITE_ALBUM_SUMMON);
    public static SoundEvent WHITE_ALBUM_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(WHITE_ALBUM_SUMMON_ID);

    public static final String SKATE_EQUIP = "skate_equip";
    public static final ResourceLocation SKATE_EQUIP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SKATE_EQUIP);
    public static SoundEvent SKATE_EQUIP_EVENT = SoundEvent.createVariableRangeEvent(SKATE_EQUIP_ID);
    public static final String SKATE_RETRACT = "skate_retract";
    public static final ResourceLocation SKATE_RETRACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SKATE_RETRACT);
    public static SoundEvent SKATE_RETRACT_EVENT = SoundEvent.createVariableRangeEvent(SKATE_RETRACT_ID);

    public static final String MANDOM_REWIND = "mandom_rewind";
    public static final ResourceLocation MANDOM_REWIND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MANDOM_REWIND);
    public static SoundEvent MANDOM_REWIND_EVENT = SoundEvent.createVariableRangeEvent(MANDOM_REWIND_ID);

    public static final String KNIFE_THROW_SOUND = "knife_throw";
    public static final ResourceLocation KNIFE_THROW_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KNIFE_THROW_SOUND);
    public static SoundEvent KNIFE_THROW_SOUND_EVENT = SoundEvent.createVariableRangeEvent(KNIFE_THROW_SOUND_ID);
    public static final String KNIFE_BUNDLE_THROW_SOUND = "knife_bundle_throw";
    public static final ResourceLocation KNIFE_BUNDLE_THROW_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KNIFE_BUNDLE_THROW_SOUND);
    public static SoundEvent KNIFE_BUNDLE_THROW_SOUND_EVENT = SoundEvent.createVariableRangeEvent(KNIFE_BUNDLE_THROW_SOUND_ID);
    public static final String KNIFE_IMPACT = "knife_impact";
    public static final ResourceLocation KNIFE_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KNIFE_IMPACT);
    public static SoundEvent KNIFE_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(KNIFE_IMPACT_ID);
    public static final String FOG_MORPH = "fog_morph";
    public static final ResourceLocation FOG_MORPH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FOG_MORPH);
    public static SoundEvent FOG_MORPH_EVENT = SoundEvent.createVariableRangeEvent(FOG_MORPH_ID);
    public static final String CACKLE = "cackle";
    public static final ResourceLocation CACKLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CACKLE);
    public static SoundEvent CACKLE_EVENT = SoundEvent.createVariableRangeEvent(CACKLE_ID);
    public static final String BUBBLE_HOVERED_OVER = "bubble_hover_over";
    public static final ResourceLocation BUBBLE_HOVERED_OVER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BUBBLE_HOVERED_OVER);
    public static SoundEvent BUBBLE_HOVERED_OVER_EVENT = SoundEvent.createVariableRangeEvent(BUBBLE_HOVERED_OVER_ID);

    public static final String GO_BEYOND_LAUNCH = "go_beyond_launch";
    public static final ResourceLocation GO_BEYOND_LAUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GO_BEYOND_LAUNCH);
    public static SoundEvent GO_BEYOND_LAUNCH_EVENT = SoundEvent.createVariableRangeEvent(GO_BEYOND_LAUNCH_ID);
    public static final String GO_BEYOND_HIT = "go_beyond_hit";
    public static final ResourceLocation GO_BEYOND_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GO_BEYOND_HIT);
    public static SoundEvent GO_BEYOND_HIT_EVENT = SoundEvent.createVariableRangeEvent(GO_BEYOND_HIT_ID);

    public static final String HAMMER_CLINK = "hammer_clink";
    public static final ResourceLocation HAMMER_CLINK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HAMMER_CLINK);
    public static SoundEvent HAMMER_CLINK_EVENT = SoundEvent.createVariableRangeEvent(HAMMER_CLINK_ID);

    public static final String AIR_BUBBLE = "air_bubble";
    public static final ResourceLocation AIR_BUBBLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+AIR_BUBBLE);
    public static SoundEvent AIR_BUBBLE_EVENT = SoundEvent.createVariableRangeEvent(AIR_BUBBLE_ID);
    public static final String BUBBLE_POP = "bubble_pop";
    public static final ResourceLocation BUBBLE_POP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BUBBLE_POP);
    public static SoundEvent BUBBLE_POP_EVENT = SoundEvent.createVariableRangeEvent(BUBBLE_POP_ID);

    public static final String ICE_SKATING = "ice_skating";
    public static final ResourceLocation ICE_SKATING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ICE_SKATING);
    public static SoundEvent ICE_SKATING_EVENT = SoundEvent.createVariableRangeEvent(ICE_SKATING_ID);
    public static final String SKATING_LAND = "skating_land";
    public static final ResourceLocation SKATING_LAND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SKATING_LAND);
    public static SoundEvent SKATING_LAND_EVENT = SoundEvent.createVariableRangeEvent(SKATING_LAND_ID);

    public static final String ICE_RISES = "ice_wall";
    public static final ResourceLocation ICE_RISES_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ICE_RISES);
    public static SoundEvent ICE_RISES_EVENT = SoundEvent.createVariableRangeEvent(ICE_RISES_ID);

    public static final String MELT_DODGE = "melt_dodge";
    public static final ResourceLocation MELT_DODGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MELT_DODGE);
    public static SoundEvent MELT_DODGE_EVENT = SoundEvent.createVariableRangeEvent(MELT_DODGE_ID);

    public static final String BLOCK_FREEZE = "block_freeze";
    public static final ResourceLocation BLOCK_FREEZE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOCK_FREEZE);
    public static SoundEvent BLOCK_FREEZE_EVENT = SoundEvent.createVariableRangeEvent(BLOCK_FREEZE_ID);

    public static final String ICE_BLAST_CHARGE = "ice_blast_charge";
    public static final ResourceLocation ICE_BLAST_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ICE_BLAST_CHARGE);
    public static SoundEvent ICE_BLAST_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(ICE_BLAST_CHARGE_ID);

    public static final String COLD_SHOT = "cold_shot";
    public static final ResourceLocation COLD_SHOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+COLD_SHOT);
    public static SoundEvent COLD_SHOT_EVENT = SoundEvent.createVariableRangeEvent(COLD_SHOT_ID);

    public static final String GENTLY_WEEPS = "gently_weeps";
    public static final ResourceLocation GENTLY_WEEPS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GENTLY_WEEPS);
    public static SoundEvent GENTLY_WEEPS_EVENT = SoundEvent.createVariableRangeEvent(GENTLY_WEEPS_ID);

    public static final String DING = "ding";
    public static final ResourceLocation DING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DING);
    public static SoundEvent DING_EVENT = SoundEvent.createVariableRangeEvent(DING_ID);

    public static final String SEX_PISTOLS_DESELECT = "sex_pistols_deselect";
    public static final ResourceLocation SEX_PISTOLS_DESELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SEX_PISTOLS_DESELECT);
    public static SoundEvent SEX_PISTOLS_DESELECT_EVENT = SoundEvent.createVariableRangeEvent(SEX_PISTOLS_DESELECT_ID);

    public static final String SEX_PISTOLS_SELECT = "sex_pistols_select";
    public static final ResourceLocation SEX_PISTOLS_SELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SEX_PISTOLS_SELECT);
    public static SoundEvent SEX_PISTOLS_SELECT_EVENT = SoundEvent.createVariableRangeEvent(SEX_PISTOLS_SELECT_ID);




    public static final String BANISH = "banish";
    public static final ResourceLocation BANISH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BANISH);
    public static SoundEvent BANISH_EVENT = SoundEvent.createVariableRangeEvent(BANISH_ID);

    public static final String IRON_BALL_BOUNCE = "iron_ball_bounce";
    public static final ResourceLocation IRON_BALL_BOUNCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+IRON_BALL_BOUNCE);
    public static SoundEvent IRON_BALL_BOUNCE_EVENT = SoundEvent.createVariableRangeEvent(IRON_BALL_BOUNCE_ID);

    public static final String IRON_BALL_IMPACT = "iron_ball_impact";
    public static final ResourceLocation IRON_BALL_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+IRON_BALL_IMPACT);
    public static SoundEvent IRON_BALL_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(IRON_BALL_IMPACT_ID);

    public static final String UV_BLAST = "uv_blast";
    public static final ResourceLocation UV_BLAST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+UV_BLAST);
    public static SoundEvent UV_BLAST_EVENT = SoundEvent.createVariableRangeEvent(UV_BLAST_ID);


    public static final String EXPLOSIVE_BUBBLE_POP = "explosive_bubble_pop";
    public static final ResourceLocation EXPLOSIVE_BUBBLE_POP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXPLOSIVE_BUBBLE_POP);
    public static SoundEvent EXPLOSIVE_BUBBLE_POP_EVENT = SoundEvent.createVariableRangeEvent(EXPLOSIVE_BUBBLE_POP_ID);
    public static final String EXPLOSIVE_BUBBLE_SHOT = "explosive_bubble_shot";
    public static final ResourceLocation EXPLOSIVE_BUBBLE_SHOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXPLOSIVE_BUBBLE_SHOT);
    public static SoundEvent EXPLOSIVE_BUBBLE_SHOT_EVENT = SoundEvent.createVariableRangeEvent(EXPLOSIVE_BUBBLE_SHOT_ID);
    public static final String EXPLOSIVE_BUBBLE_SWITCH = "explosive_bubble_switch";
    public static final ResourceLocation EXPLOSIVE_BUBBLE_SWITCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXPLOSIVE_BUBBLE_SWITCH);
    public static SoundEvent EXPLOSIVE_BUBBLE_SWITCH_EVENT = SoundEvent.createVariableRangeEvent(EXPLOSIVE_BUBBLE_SWITCH_ID);
    public static final String EXPLOSIVE_BUBBLE_SWITCH_OFF = "explosive_bubble_switch_off";
    public static final ResourceLocation EXPLOSIVE_BUBBLE_SWITCH_OFF_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXPLOSIVE_BUBBLE_SWITCH_OFF);
    public static SoundEvent EXPLOSIVE_BUBBLE_SWITCH_OFF_EVENT = SoundEvent.createVariableRangeEvent(EXPLOSIVE_BUBBLE_SWITCH_OFF_ID);
    public static final String EXPLOSIVE_SPIN_MODE = "explosive_spin_mode";
    public static final ResourceLocation EXPLOSIVE_SPIN_MODE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXPLOSIVE_SPIN_MODE);
    public static SoundEvent EXPLOSIVE_SPIN_MODE_EVENT = SoundEvent.createVariableRangeEvent(EXPLOSIVE_SPIN_MODE_ID);

    public static final String CREAM_SUMMON = "cream_summon";
    public static final ResourceLocation CREAM_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CREAM_SUMMON);
    public static SoundEvent CREAM_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(CREAM_SUMMON_ID);

    public static final String CREAM_VOID_ATTACK = "cream_void_attack";
    public static final ResourceLocation CREAM_VOID_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CREAM_VOID_ATTACK);
    public static SoundEvent CREAM_VOID_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(CREAM_VOID_ATTACK_ID);

    public static final String EMPEROR_SUMMON = "emperor_summon";
    public static final ResourceLocation EMPEROR_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EMPEROR_SUMMON);
    public static SoundEvent EMPEROR_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(EMPEROR_SUMMON_ID);
    public static final String EMPEROR_SHOOT = "emperor_shoot";
    public static final ResourceLocation EMPEROR_SHOOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EMPEROR_SHOOT);
    public static SoundEvent EMPEROR_SHOOT_EVENT = SoundEvent.createVariableRangeEvent(EMPEROR_SHOOT_ID);
    public static final String EMPEROR_IMPACT = "emperor_impact";
    public static final ResourceLocation EMPEROR_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EMPEROR_IMPACT);
    public static SoundEvent EMPEROR_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(EMPEROR_IMPACT_ID);
    public static final String EMPEROR_HEADSHOT = "emperor_headshot";
    public static final ResourceLocation EMPEROR_HEADSHOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EMPEROR_HEADSHOT);
    public static SoundEvent EMPEROR_HEADSHOT_EVENT = SoundEvent.createVariableRangeEvent(EMPEROR_HEADSHOT_ID);
    public static final String EMPEROR_METAL = "emperor_metal";
    public static final ResourceLocation EMPEROR_METAL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EMPEROR_METAL);
    public static SoundEvent EMPEROR_METAL_EVENT = SoundEvent.createVariableRangeEvent(EMPEROR_METAL_ID);
    public static final String EMPEROR_NON_BLEED = "emperor_non_bleed";
    public static final ResourceLocation EMPEROR_NON_BLEED_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EMPEROR_NON_BLEED);
    public static SoundEvent EMPEROR_NON_BLEED_EVENT = SoundEvent.createVariableRangeEvent(EMPEROR_NON_BLEED_ID);
    public static final String EMPEROR_SQUINT = "emperor_squint";
    public static final ResourceLocation EMPEROR_SQUINT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EMPEROR_SQUINT);
    public static SoundEvent EMPEROR_SQUINT_EVENT = SoundEvent.createVariableRangeEvent(EMPEROR_SQUINT_ID);

    public static final String MANHATTAN_SUMMON = "manhattan_summoning";
    public static final ResourceLocation MANHATTAN_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MANHATTAN_SUMMON);
    public static SoundEvent MANHATTAN_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(MANHATTAN_SUMMON_ID);
    public static final String MANHATTAN_DODGING = "manhattan_rain_dodging";
    public static final ResourceLocation MANHATTAN_DODGING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MANHATTAN_DODGING);
    public static SoundEvent MANHATTAN_DODGING_EVENT = SoundEvent.createVariableRangeEvent(MANHATTAN_DODGING_ID);
    public static final String MANHATTAN_VISION = "manhattan_vision";
    public static final ResourceLocation MANHATTAN_VISION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MANHATTAN_VISION);
    public static SoundEvent MANHATTAN_VISION_EVENT = SoundEvent.createVariableRangeEvent(MANHATTAN_VISION_ID);

    public static final String BLACK_SABBATH_SUMMON = "summon_black_sabbath";
    public static final ResourceLocation BLACK_SABBATH_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_SUMMON);
    public static SoundEvent BLACK_SABBATH_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_SUMMON_ID);
    public static final String TURNING_ON_LIGHTER = "lighter_click";
    public static final ResourceLocation TURNING_ON_LIGHTER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TURNING_ON_LIGHTER);
    public static SoundEvent TURNING_ON_LIGHTER_EVENT = SoundEvent.createVariableRangeEvent(TURNING_ON_LIGHTER_ID);
    public static final String OPEN_BLACK_SABBATH_CHEST = "black_sabbath_chest_open";
    public static final ResourceLocation OPEN_BLACK_SABBATH_CHEST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OPEN_BLACK_SABBATH_CHEST);
    public static SoundEvent OPEN_BLACK_SABBATH_CHEST_EVENT = SoundEvent.createVariableRangeEvent(OPEN_BLACK_SABBATH_CHEST_ID);
    public static final String BLACK_SABBATH_EMERGE = "black_sabbath_emerge";
    public static final ResourceLocation BLACK_SABBATH_EMERGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_EMERGE);
    public static SoundEvent BLACK_SABBATH_EMERGE_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_EMERGE_ID);
    public static final String BLACK_SABBATH_SELECT_ADD = "bs_select_add";
    public static final ResourceLocation BLACK_SABBATH_SELECT_ADD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_SELECT_ADD);
    public static SoundEvent BLACK_SABBATH_SELECT_ADD_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_SELECT_ADD_ID);
    public static final String BLACK_SABBATH_SELECT_REMOVE = "bs_select_remove";
    public static final ResourceLocation BLACK_SABBATH_SELECT_REMOVE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_SELECT_REMOVE);
    public static SoundEvent BLACK_SABBATH_SELECT_REMOVE_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_SELECT_REMOVE_ID);
    public static final String BLACK_SABBATH_SELECT_CANCEL = "bs_select_cancel";
    public static final ResourceLocation BLACK_SABBATH_SELECT_CANCEL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_SELECT_CANCEL);
    public static SoundEvent BLACK_SABBATH_SELECT_CANCEL_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_SELECT_CANCEL_ID);
    public static final String BLACK_SABBATH_SELECT_CONFIRM = "bs_select_confirm";
    public static final ResourceLocation BLACK_SABBATH_SELECT_CONFIRM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_SELECT_CONFIRM);
    public static SoundEvent BLACK_SABBATH_SELECT_CONFIRM_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_SELECT_CONFIRM_ID);
    public static final String BLACK_SABBATH_HURT = "bs_hurt";
    public static final ResourceLocation BLACK_SABBATH_HURT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_HURT);
    public static SoundEvent BLACK_SABBATH_HURT_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_HURT_ID);
    public static final String BLACK_SABBATH_GRAB = "bs_grab";
    public static final ResourceLocation BLACK_SABBATH_GRAB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_GRAB);
    public static SoundEvent BLACK_SABBATH_GRAB_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_GRAB_ID);
    public static final String BLACK_SABBATH_STAB = "bs_stab";
    public static final ResourceLocation BLACK_SABBATH_STAB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLACK_SABBATH_STAB);
    public static SoundEvent BLACK_SABBATH_STAB_EVENT = SoundEvent.createVariableRangeEvent(BLACK_SABBATH_STAB_ID);

    public static final String CENTURY_BOY_SUMMON = "century_boy_summon";
    public static final ResourceLocation CENTURY_BOY_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CENTURY_BOY_SUMMON);
    public static SoundEvent CENTURY_BOY_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(CENTURY_BOY_SUMMON_ID);
    public static final String CENTURY_BOY_HIT = "century_boy_hit";
    public static final ResourceLocation CENTURY_BOY_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CENTURY_BOY_HIT);
    public static SoundEvent CENTURY_BOY_HIT_EVENT = SoundEvent.createVariableRangeEvent(CENTURY_BOY_HIT_ID);
    public static final String CENTURY_BOY_HIT_2 = "century_boy_hit_2";
    public static final ResourceLocation CENTURY_BOY_HIT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CENTURY_BOY_HIT_2);
    public static SoundEvent CENTURY_BOY_HIT_2_EVENT = SoundEvent.createVariableRangeEvent(CENTURY_BOY_HIT_2_ID);
    public static final String CENTURY_BOY_NORMAL_STANCE = "century_boy_normal_stance";
    public static final ResourceLocation CENTURY_BOY_NORMAL_STANCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CENTURY_BOY_NORMAL_STANCE);
    public static SoundEvent CENTURY_BOY_NORMAL_STANCE_EVENT = SoundEvent.createVariableRangeEvent(CENTURY_BOY_NORMAL_STANCE_ID);
    public static final String CENTURY_BOY_PROPEL_STANCE = "century_boy_propel_stance";
    public static final ResourceLocation CENTURY_BOY_PROPEL_STANCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CENTURY_BOY_PROPEL_STANCE);
    public static SoundEvent CENTURY_BOY_PROPEL_STANCE_EVENT = SoundEvent.createVariableRangeEvent(CENTURY_BOY_PROPEL_STANCE_ID);
    public static final String CENTURY_BOY_OUTPUT_STANCE = "century_boy_output_stance";
    public static final ResourceLocation CENTURY_BOY_OUTPUT_STANCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CENTURY_BOY_OUTPUT_STANCE);
    public static SoundEvent CENTURY_BOY_OUTPUT_STANCE_EVENT = SoundEvent.createVariableRangeEvent(CENTURY_BOY_OUTPUT_STANCE_ID);
    public static final String CENTURY_BOY_GROUND_STANCE = "century_boy_ground_stance";
    public static final ResourceLocation CENTURY_BOY_GROUND_STANCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CENTURY_BOY_GROUND_STANCE);
    public static SoundEvent CENTURY_BOY_GROUND_STANCE_EVENT = SoundEvent.createVariableRangeEvent(CENTURY_BOY_GROUND_STANCE_ID);

    public static final String SNUBNOSE_FIRE = "snubnose_fire";
    public static final ResourceLocation SNUBNOSE_FIRE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNUBNOSE_FIRE);
    public static SoundEvent SNUBNOSE_FIRE_EVENT = SoundEvent.createVariableRangeEvent(SNUBNOSE_FIRE_ID);
    public static final String SNUBNOSE_DRY_FIRE = "snubnose_dry_fire";
    public static final ResourceLocation SNUBNOSE_DRY_FIRE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNUBNOSE_DRY_FIRE);
    public static SoundEvent SNUBNOSE_DRY_FIRE_EVENT = SoundEvent.createVariableRangeEvent(SNUBNOSE_DRY_FIRE_ID);
    public static final String SNUBNOSE_RELOAD = "snubnose_reload";
    public static final ResourceLocation SNUBNOSE_RELOAD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNUBNOSE_RELOAD);
    public static SoundEvent SNUBNOSE_RELOAD_EVENT = SoundEvent.createVariableRangeEvent(SNUBNOSE_RELOAD_ID);

    public static final String TOMMY_FIRE = "tommy_fire";
    public static final ResourceLocation TOMMY_FIRE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TOMMY_FIRE);
    public static SoundEvent TOMMY_FIRE_EVENT = SoundEvent.createVariableRangeEvent(TOMMY_FIRE_ID);
    public static final String TOMMY_RELOAD = "tommy_reload";
    public static final ResourceLocation TOMMY_RELOAD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TOMMY_RELOAD);
    public static SoundEvent TOMMY_RELOAD_EVENT = SoundEvent.createVariableRangeEvent(TOMMY_RELOAD_ID);

    public static final String COLT_FIRE = "colt_fire";
    public static final ResourceLocation COLT_FIRE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+COLT_FIRE);
    public static SoundEvent COLT_FIRE_EVENT = SoundEvent.createVariableRangeEvent(COLT_FIRE_ID);
    public static final String COLT_RELOAD = "colt_reload";
    public static final ResourceLocation COLT_RELOAD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+COLT_RELOAD);
    public static SoundEvent COLT_RELOAD_EVENT = SoundEvent.createVariableRangeEvent(COLT_RELOAD_ID);

    public static final String JACKAL_FIRE = "jackal_fire";
    public static final ResourceLocation JACKAL_FIRE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JACKAL_FIRE);
    public static SoundEvent JACKAL_FIRE_EVENT = SoundEvent.createVariableRangeEvent(JACKAL_FIRE_ID);
    public static final String JACKAL_RELOAD = "jackal_reload";
    public static final ResourceLocation JACKAL_RELOAD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JACKAL_RELOAD);
    public static SoundEvent JACKAL_RELOAD_EVENT = SoundEvent.createVariableRangeEvent(JACKAL_RELOAD_ID);

    public static final String BERETTA_FIRE = "beretta_fire";
    public static final ResourceLocation BERETTA_FIRE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BERETTA_FIRE);
    public static SoundEvent BERETTA_FIRE_EVENT = SoundEvent.createVariableRangeEvent(BERETTA_FIRE_ID);
    public static final String BERETTA_RELOAD = "beretta_reload";
    public static final ResourceLocation BERETTA_RELOAD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BERETTA_RELOAD);
    public static SoundEvent BERETTA_RELOAD_EVENT = SoundEvent.createVariableRangeEvent(BERETTA_RELOAD_ID);

    public static final String BULLET_PENTRATION = "bullet_penetration";
    public static final ResourceLocation BULLET_PENTRATION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BULLET_PENTRATION);
    public static SoundEvent BULLET_PENTRATION_EVENT = SoundEvent.createVariableRangeEvent(BULLET_PENTRATION_ID);

    public static final String BULLET_RICOCHET = "bullet_ricochet";
    public static final ResourceLocation BULLET_RICOCHET_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BULLET_RICOCHET);
    public static SoundEvent BULLET_RICOCHET_EVENT = SoundEvent.createVariableRangeEvent(BULLET_RICOCHET_ID);

    public static final String MAGIC_DING = "magic_ding";
    public static final ResourceLocation MAGIC_DING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MAGIC_DING);
    public static SoundEvent MAGIC_DING_EVENT = SoundEvent.createVariableRangeEvent(MAGIC_DING_ID);



    public static final String ROAD_ROLLER_AMBIENT = "road_roller_ambient";
    public static final ResourceLocation ROAD_ROLLER_AMBIENT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ROAD_ROLLER_AMBIENT);
    public static SoundEvent ROAD_ROLLER_AMBIENT_EVENT = SoundEvent.createVariableRangeEvent(ROAD_ROLLER_AMBIENT_ID);

    public static final String ROAD_ROLLER_EXPLOSION = "road_roller_explosion";
    public static final ResourceLocation ROAD_ROLLER_EXPLOSION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ROAD_ROLLER_EXPLOSION);
    public static SoundEvent ROAD_ROLLER_EXPLOSION_EVENT = SoundEvent.createVariableRangeEvent(ROAD_ROLLER_EXPLOSION_ID);

    public static final String ROAD_ROLLER_MIXING = "road_roller_mixing";
    public static final ResourceLocation ROAD_ROLLER_MIXING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ROAD_ROLLER_MIXING);
    public static SoundEvent ROAD_ROLLER_MIXING_EVENT = SoundEvent.createVariableRangeEvent(ROAD_ROLLER_MIXING_ID);

    public static final String SUMMON_ANUBIS = "summon_anubis";
    public static final ResourceLocation SUMMON_ANUBIS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_ANUBIS);
    public static SoundEvent SUMMON_ANUBIS_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_ANUBIS_ID);


    public static final String ANUBIS_UNSHEATHE = "anubis_unsheathe";
    public static final ResourceLocation ANUBIS_UNSHEATHE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANUBIS_UNSHEATHE);
    public static SoundEvent ANUBIS_UNSHEATHE_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_UNSHEATHE_ID);

    public static final String BLOOD_SUCK = "blood_suck";
    public static final ResourceLocation BLOOD_SUCK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOOD_SUCK);
    public static SoundEvent BLOOD_SUCK_EVENT = SoundEvent.createVariableRangeEvent(BLOOD_SUCK_ID);

    public static final String BLOOD_SPEED = "vampire_speed";
    public static final ResourceLocation BLOOD_SPEED_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOOD_SPEED);
    public static SoundEvent BLOOD_SPEED_EVENT = SoundEvent.createVariableRangeEvent(BLOOD_SPEED_ID);

    public static final String BLOOD_SUCK_DRAIN = "blood_suck_crit";
    public static final ResourceLocation BLOOD_SUCK_DRAIN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOOD_SUCK_DRAIN);
    public static SoundEvent BLOOD_SUCK_DRAIN_EVENT = SoundEvent.createVariableRangeEvent(BLOOD_SUCK_DRAIN_ID);

    public static final String HYPNOSIS = "hypnosis";
    public static final ResourceLocation HYPNOSIS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HYPNOSIS);
    public static SoundEvent HYPNOSIS_EVENT = SoundEvent.createVariableRangeEvent(HYPNOSIS_ID);

    public static final String VAMPIRE_AWAKEN = "vampire_awaken";
    public static final ResourceLocation VAMPIRE_AWAKEN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_AWAKEN);
    public static SoundEvent VAMPIRE_AWAKEN_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_AWAKEN_ID);



    public static final String BUBBLE_CREATE = "bubble_create";
    public static final ResourceLocation BUBBLE_CREATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BUBBLE_CREATE);
    public static SoundEvent BUBBLE_CREATE_EVENT = SoundEvent.createVariableRangeEvent(BUBBLE_CREATE_ID);
    public static final String BIG_BUBBLE_CREATE = "big_bubble_create";
    public static final ResourceLocation BIG_BUBBLE_CREATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BIG_BUBBLE_CREATE);
    public static SoundEvent BIG_BUBBLE_CREATE_EVENT = SoundEvent.createVariableRangeEvent(BIG_BUBBLE_CREATE_ID);

    public static final String BUBBLE_PLUNDER = "bubble_plunder";
    public static final ResourceLocation BUBBLE_PLUNDER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BUBBLE_PLUNDER);
    public static SoundEvent BUBBLE_PLUNDER_EVENT = SoundEvent.createVariableRangeEvent(BUBBLE_PLUNDER_ID);
    public static final String SOFT_AND_WET_BARRAGE = "soft_and_wet_barrage";
    public static final ResourceLocation SOFT_AND_WET_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SOFT_AND_WET_BARRAGE);
    public static SoundEvent SOFT_AND_WET_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(SOFT_AND_WET_BARRAGE_ID);
    public static final String SOFT_AND_WET_BARRAGE_2 = "soft_and_wet_barrage_2";
    public static final ResourceLocation SOFT_AND_WET_BARRAGE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SOFT_AND_WET_BARRAGE_2);
    public static SoundEvent SOFT_AND_WET_BARRAGE_2_EVENT = SoundEvent.createVariableRangeEvent(SOFT_AND_WET_BARRAGE_2_ID);

    public static final String WATER_ENCASE = "water_encase";
    public static final ResourceLocation WATER_ENCASE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+WATER_ENCASE);
    public static SoundEvent WATER_ENCASE_EVENT = SoundEvent.createVariableRangeEvent(WATER_ENCASE_ID);

    public static final String SOFT_AND_WET_KICK = "soft_and_wet_kick";
    public static final ResourceLocation SOFT_AND_WET_KICK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SOFT_AND_WET_KICK);
    public static SoundEvent SOFT_AND_WET_KICK_EVENT = SoundEvent.createVariableRangeEvent(SOFT_AND_WET_KICK_ID);
    public static final String KNIFE_IMPACT_GROUND = "knife_impact_ground";
    public static final ResourceLocation KNIFE_IMPACT_GROUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KNIFE_IMPACT_GROUND);
    public static SoundEvent KNIFE_IMPACT_GROUND_EVENT = SoundEvent.createVariableRangeEvent(KNIFE_IMPACT_GROUND_ID);

    public static final String LOCACACA_PETRIFY = "locacaca_petrify";
    public static final ResourceLocation LOCACACA_PETRIFY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LOCACACA_PETRIFY);
    public static SoundEvent LOCACACA_PETRIFY_EVENT = SoundEvent.createVariableRangeEvent(LOCACACA_PETRIFY_ID);

    public static final String LOCACACA_FUSION = "locacaca_fusion";
    public static final ResourceLocation LOCACACA_FUSION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LOCACACA_FUSION);
    public static SoundEvent LOCACACA_FUSION_EVENT = SoundEvent.createVariableRangeEvent(LOCACACA_FUSION_ID);

    public static final String PUNCH_1_SOUND = "punch_sfx1";
    public static final ResourceLocation PUNCH_1_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PUNCH_1_SOUND);
    public static SoundEvent PUNCH_1_SOUND_EVENT = SoundEvent.createVariableRangeEvent(PUNCH_1_SOUND_ID);

    public static final String PUNCH_2_SOUND = "punch_sfx2";
    public static final ResourceLocation PUNCH_2_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PUNCH_2_SOUND);
    public static SoundEvent PUNCH_2_SOUND_EVENT = SoundEvent.createVariableRangeEvent(PUNCH_2_SOUND_ID);

    public static final String PUNCH_3_SOUND = "punch_sfx3";
    public static final ResourceLocation PUNCH_3_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PUNCH_3_SOUND);
    public static SoundEvent PUNCH_3_SOUND_EVENT = SoundEvent.createVariableRangeEvent(PUNCH_3_SOUND_ID);

    public static final String PUNCH_4_SOUND = "punch_sfx4";
    public static final ResourceLocation PUNCH_4_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PUNCH_4_SOUND);
    public static SoundEvent PUNCH_4_SOUND_EVENT = SoundEvent.createVariableRangeEvent(PUNCH_4_SOUND_ID);

    public static final String BODY_BAG = "body_bag";
    public static final ResourceLocation BODY_BAG_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BODY_BAG);
    public static SoundEvent BODY_BAG_EVENT = SoundEvent.createVariableRangeEvent(BODY_BAG_ID);

    public static final String JUSTICE_SELECT = "justice_select";
    public static final ResourceLocation JUSTICE_SELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JUSTICE_SELECT);
    public static SoundEvent JUSTICE_SELECT_EVENT = SoundEvent.createVariableRangeEvent(JUSTICE_SELECT_ID);

    public static final String JUSTICE_SELECT_ATTACK = "justice_select_attack";
    public static final ResourceLocation JUSTICE_SELECT_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JUSTICE_SELECT_ATTACK);
    public static SoundEvent JUSTICE_SELECT_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(JUSTICE_SELECT_ATTACK_ID);

    public static final String DODGE = "dodge";
    public static final ResourceLocation DODGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DODGE);
    public static SoundEvent DODGE_EVENT = SoundEvent.createVariableRangeEvent(DODGE_ID);
    public static final String STAND_LEAP = "stand_leap";
    public static final ResourceLocation STAND_LEAP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_LEAP);
    public static SoundEvent STAND_LEAP_EVENT = SoundEvent.createVariableRangeEvent(STAND_LEAP_ID);
    public static final String FALL_BRACE = "fall_brace";
    public static final ResourceLocation FALL_BRACE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FALL_BRACE);
    public static SoundEvent FALL_BRACE_EVENT = SoundEvent.createVariableRangeEvent(FALL_BRACE_ID);

    public static final String FLUFF_BRACE_INIT = "fluff_brace_init";
    public static final ResourceLocation FLUFF_BRACE_INIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FLUFF_BRACE_INIT);
    public static SoundEvent FLUFF_BRACE_INIT_EVENT = SoundEvent.createVariableRangeEvent(FLUFF_BRACE_INIT_ID);
    public static final String FLUFF_FALL_BRACE = "fluff_fall_brace";
    public static final ResourceLocation FLUFF_FALL_BRACE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FLUFF_FALL_BRACE);
    public static SoundEvent FLUFF_FALL_BRACE_EVENT = SoundEvent.createVariableRangeEvent(FLUFF_FALL_BRACE_ID);


    public static final String LEVELUP = "levelup";
    public static final ResourceLocation LEVELUP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LEVELUP);
    public static SoundEvent LEVELUP_EVENT = SoundEvent.createVariableRangeEvent(LEVELUP_ID);
    public static final String TIME_SNAP = "time_snap";
    public static final ResourceLocation TIME_SNAP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_SNAP);
    public static SoundEvent TIME_SNAP_EVENT = SoundEvent.createVariableRangeEvent(TIME_SNAP_ID);
    public static final String IMPALE_CHARGE = "impale_charge";
    public static final ResourceLocation IMPALE_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+IMPALE_CHARGE);
    public static SoundEvent IMPALE_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(IMPALE_CHARGE_ID);
    public static final String IMPALE_HIT = "impale_hit";
    public static final ResourceLocation IMPALE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+IMPALE_HIT);
    public static SoundEvent IMPALE_HIT_EVENT = SoundEvent.createVariableRangeEvent(IMPALE_HIT_ID);

    public static final String THE_WORLD_ASSAULT = "the_world_assault";
    public static final ResourceLocation THE_WORLD_ASSAULT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+THE_WORLD_ASSAULT);
    public static SoundEvent THE_WORLD_ASSAULT_EVENT = SoundEvent.createVariableRangeEvent(THE_WORLD_ASSAULT_ID);

    public static final String THE_WORLD_WRY = "the_world_wry";
    public static final ResourceLocation THE_WORLD_WRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+THE_WORLD_WRY);
    public static SoundEvent THE_WORLD_WRY_EVENT = SoundEvent.createVariableRangeEvent(THE_WORLD_WRY_ID);

    public static final String SUMMON_SOFT_AND_WET = "summon_soft_and_wet";
    public static final ResourceLocation SUMMON_SOFT_AND_WET_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_SOFT_AND_WET);
    public static SoundEvent SUMMON_SOFT_AND_WET_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_SOFT_AND_WET_ID);

    public static final String SUMMON_JUSTICE = "summon_justice";
    public static final ResourceLocation SUMMON_JUSTICE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_JUSTICE);
    public static SoundEvent SUMMON_JUSTICE_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_JUSTICE_ID);

    public static final String SUMMON_JUSTICE_2 = "summon_justice_2";
    public static final ResourceLocation SUMMON_JUSTICE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_JUSTICE_2);
    public static SoundEvent SUMMON_JUSTICE_2_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_JUSTICE_2_ID);

    public static final String THE_WORLD_MUDA = "the_world_muda";
    public static final ResourceLocation THE_WORLD_MUDA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+THE_WORLD_MUDA);
    public static SoundEvent THE_WORLD_MUDA_EVENT = SoundEvent.createVariableRangeEvent(THE_WORLD_MUDA_ID);

    public static final String STAND_THEWORLD_MUDA1_SOUND = "stand_theworld_muda1";
    public static final ResourceLocation STAND_THEWORLD_MUDA1_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_THEWORLD_MUDA1_SOUND);
    public static SoundEvent STAND_THEWORLD_MUDA1_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAND_THEWORLD_MUDA1_SOUND_ID);

    public static final String STAND_THEWORLD_MUDA2_SOUND = "stand_theworld_muda2";
    public static final ResourceLocation STAND_THEWORLD_MUDA2_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_THEWORLD_MUDA2_SOUND);
    public static SoundEvent STAND_THEWORLD_MUDA2_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAND_THEWORLD_MUDA2_SOUND_ID);

    public static final String STAND_THEWORLD_MUDA3_SOUND = "stand_theworld_muda3";
    public static final ResourceLocation STAND_THEWORLD_MUDA3_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_THEWORLD_MUDA3_SOUND);
    public static SoundEvent STAND_THEWORLD_MUDA3_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAND_THEWORLD_MUDA3_SOUND_ID);

    public static final String STAND_THEWORLD_MUDA4_SOUND = "stand_theworld_muda4";
    public static final ResourceLocation STAND_THEWORLD_MUDA4_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_THEWORLD_MUDA4_SOUND);
    public static SoundEvent STAND_THEWORLD_MUDA4_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAND_THEWORLD_MUDA4_SOUND_ID);

    public static final String STAND_THEWORLD_MUDA5_SOUND = "stand_theworld_muda5";
    public static final ResourceLocation STAND_THEWORLD_MUDA5_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_THEWORLD_MUDA5_SOUND);
    public static SoundEvent STAND_THEWORLD_MUDA5_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAND_THEWORLD_MUDA5_SOUND_ID);

    public static final String STAR_FINGER = "star_finger";
    public static final ResourceLocation STAR_FINGER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_FINGER);
    public static SoundEvent STAR_FINGER_EVENT = SoundEvent.createVariableRangeEvent(STAR_FINGER_ID);
    public static final String STAR_FINGER_2 = "star_finger_2";
    public static final ResourceLocation STAR_FINGER_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_FINGER_2);
    public static SoundEvent STAR_FINGER_2_EVENT = SoundEvent.createVariableRangeEvent(STAR_FINGER_2_ID);

    public static final String STAR_FINGER_SILENT = "star_finger_silent";
    public static final ResourceLocation STAR_FINGER_SILENT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_FINGER_SILENT);
    public static SoundEvent STAR_FINGER_SILENT_EVENT = SoundEvent.createVariableRangeEvent(STAR_FINGER_SILENT_ID);
    public static final String STAR_PLATINUM_ORA = "star_platinum_ora";
    public static final ResourceLocation STAR_PLATINUM_ORA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_ORA);
    public static SoundEvent STAR_PLATINUM_ORA_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_ORA_ID);

    public static final String STAR_PLATINUM_ORA_2 = "star_platinum_ora_2";
    public static final ResourceLocation STAR_PLATINUM_ORA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_ORA_2);
    public static SoundEvent STAR_PLATINUM_ORA_2_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_ORA_2_ID);
    public static final String STAR_PLATINUM_ORA_3 = "star_platinum_ora_3";
    public static final ResourceLocation STAR_PLATINUM_ORA_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_ORA_3);
    public static SoundEvent STAR_PLATINUM_ORA_3_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_ORA_3_ID);


    public static final String STAR_PLATINUM_ORA_RUSH = "star_platinum_ora_rush";
    public static final ResourceLocation STAR_PLATINUM_ORA_RUSH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_ORA_RUSH);
    public static SoundEvent STAR_PLATINUM_ORA_RUSH_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_ORA_RUSH_ID);

    public static final String STAR_PLATINUM_ORA_RUSH_2 = "star_platinum_ora_rush_2";
    public static final ResourceLocation STAR_PLATINUM_ORA_RUSH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_ORA_RUSH_2);
    public static SoundEvent STAR_PLATINUM_ORA_RUSH_2_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_ORA_RUSH_2_ID);

    public static final String STAR_PLATINUM_SCOPE = "star_platinum_scope";
    public static final ResourceLocation STAR_PLATINUM_SCOPE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_SCOPE);
    public static SoundEvent STAR_PLATINUM_SCOPE_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_SCOPE_ID);

    public static final String STAR_PLATINUM_TIMESTOP = "star_platinum_timestop";
    public static final ResourceLocation STAR_PLATINUM_TIMESTOP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_TIMESTOP);
    public static SoundEvent STAR_PLATINUM_TIMESTOP_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_TIMESTOP_ID);

    public static final String STAR_PLATINUM_TIMESTOP_2 = "star_platinum_timestop_2";
    public static final ResourceLocation STAR_PLATINUM_TIMESTOP_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAR_PLATINUM_TIMESTOP_2);
    public static SoundEvent STAR_PLATINUM_TIMESTOP_2_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAR_PLATINUM_TIMESTOP_2_ID);

    public static final String STAND_BARRAGE_WINDUP = "stand_barrage_windup";
    public static final ResourceLocation STAND_BARRAGE_WINDUP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_WINDUP);
    public static SoundEvent STAND_BARRAGE_WINDUP_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_WINDUP_ID);

    public static final String STAND_BARRAGE_MISS = "stand_barrage_miss";
    public static final ResourceLocation STAND_BARRAGE_MISS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_MISS);
    public static SoundEvent STAND_BARRAGE_MISS_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_MISS_ID);

    public static final String STAND_BARRAGE_BLOCK = "stand_barrage_block";
    public static final ResourceLocation STAND_BARRAGE_BLOCK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_BLOCK);
    public static SoundEvent STAND_BARRAGE_BLOCK_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_BLOCK_ID);

    public static final String STAND_BARRAGE_HIT = "stand_barrage_hit";
    public static final ResourceLocation STAND_BARRAGE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_HIT);
    public static SoundEvent STAND_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_HIT_ID);
    public static final String STAND_BARRAGE_END_BLOCK = "stand_barrage_end_block";
    public static final ResourceLocation STAND_BARRAGE_END_BLOCK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_END_BLOCK);
    public static SoundEvent STAND_BARRAGE_END_BLOCK_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_END_BLOCK_ID);

    public static final String STAND_BARRAGE_HIT2 = "stand_barrage_hit2";
    public static final ResourceLocation STAND_BARRAGE_HIT2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_HIT2);
    public static SoundEvent STAND_BARRAGE_HIT2_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_HIT2_ID);

    public static final String STAND_BARRAGE_END = "stand_barrage_end";
    public static final ResourceLocation STAND_BARRAGE_END_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_END);
    public static SoundEvent STAND_BARRAGE_END_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_END_ID);

    public static final String STRAY_CAT_SOUND_1 = "stray_cat_sound_1";
    public static final ResourceLocation STRAY_CAT_SOUND_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_SOUND_1);
    public static SoundEvent STRAY_CAT_SOUND_1_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_SOUND_1_ID);
    public static final String STRAY_CAT_SOUND_2 = "stray_cat_sound_2";
    public static final ResourceLocation STRAY_CAT_SOUND_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_SOUND_2);
    public static SoundEvent STRAY_CAT_SOUND_2_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_SOUND_2_ID);
    public static final String STRAY_CAT_SOUND_3 = "stray_cat_sound_3";
    public static final ResourceLocation STRAY_CAT_SOUND_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_SOUND_3);
    public static SoundEvent STRAY_CAT_SOUND_3_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_SOUND_3_ID);

    public static final String KILLER_QUEEN_BARRAGE_HIT = "killer_queen_barrage_hit";
    public static final ResourceLocation KILLER_QUEEN_BARRAGE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID + ":" + KILLER_QUEEN_BARRAGE_HIT);
    public static SoundEvent KILLER_QUEEN_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_BARRAGE_HIT_ID);
    public static final String KILLER_QUEEN_IMPALE = "killer_queen_impale";
    public static final ResourceLocation KILLER_QUEEN_IMPALE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_IMPALE);
    public static SoundEvent KILLER_QUEEN_IMPALE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_IMPALE_ID);
    public static final String KILLER_QUEEN_PUNCH = "killer_queen_punch";
    public static final ResourceLocation KILLER_QUEEN_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_PUNCH);
    public static SoundEvent KILLER_QUEEN_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_PUNCH_ID);
    public static final String KQ_MINESWEEPER_IMPALE = "kq_minesweeper_impale";
    public static final ResourceLocation KQ_MINESWEEPER_IMPALE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_IMPALE);
    public static SoundEvent KQ_MINESWEEPER_IMPALE_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_IMPALE_ID);
    public static final String KQ_MINESWEEPER_KICK = "kq_minesweeper_kick";
    public static final ResourceLocation KQ_MINESWEEPER_KICK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_KICK);
    public static SoundEvent KQ_MINESWEEPER_KICK_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_KICK_ID);
    public static final String KQ_MINESWEEPER_AIRBUBBLE_SEND = "kq_minesweeper_bubble_send";
    public static final ResourceLocation KQ_MINESWEEPER_AIRBUBBLE_SEND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_AIRBUBBLE_SEND);
    public static SoundEvent KQ_MINESWEEPER_AIRBUBBLE_SEND_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_AIRBUBBLE_SEND_ID);
    public static final String KQ_MINESWEEPER_AIRBUBBLE_REDIRECT = "kq_minesweeper_redirect";
    public static final ResourceLocation KQ_MINESWEEPER_AIRBUBBLE_REDIRECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_AIRBUBBLE_REDIRECT);
    public static SoundEvent KQ_MINESWEEPER_AIRBUBBLE_REDIRECT_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_AIRBUBBLE_REDIRECT_ID);
    public static final String KQ_PLANT_WINDUP = "kq_plant_windup";
    public static final ResourceLocation KQ_PLANT_WINDUP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_PLANT_WINDUP);
    public static SoundEvent KQ_PLANT_WINDUP_EVENT = SoundEvent.createVariableRangeEvent(KQ_PLANT_WINDUP_ID);
    public static final String KQ_BLOCK_PLANT = "kq_block_plant";
    public static final ResourceLocation KQ_BLOCK_PLANT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_BLOCK_PLANT);
    public static SoundEvent KQ_BLOCK_PLANT_EVENT = SoundEvent.createVariableRangeEvent(KQ_BLOCK_PLANT_ID);
    public static final String KQ_MOB_PLANT = "kq_mob_plant";
    public static final ResourceLocation KQ_MOB_PLANT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MOB_PLANT);
    public static SoundEvent KQ_MOB_PLANT_EVENT = SoundEvent.createVariableRangeEvent(KQ_MOB_PLANT_ID);
    public static final String KQ_BTD_WINDUP = "btd_windup";
    public static final ResourceLocation KQ_BTD_WINDUP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_BTD_WINDUP);
    public static SoundEvent KQ_BTD_WINDUP_EVENT = SoundEvent.createVariableRangeEvent(KQ_BTD_WINDUP_ID);
    public static final String KQ_BTD_WINDUP_LINE = "btd_windup_line";
    public static final ResourceLocation KQ_BTD_WINDUP_LINE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_BTD_WINDUP_LINE);
    public static SoundEvent KQ_BTD_WINDUP_LINE_EVENT = SoundEvent.createVariableRangeEvent(KQ_BTD_WINDUP_LINE_ID);
    public static final String KIRA4_BTD_ACTIVATION = "kira4_btd_activation";
    public static final ResourceLocation KIRA4_BTD_ACTIVATION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_BTD_ACTIVATION);
    public static SoundEvent KIRA4_BTD_ACTIVATION_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_BTD_ACTIVATION_ID);
    public static final String ADD_STRAY_CAT = "add_stray_cat_sfx";
    public static final ResourceLocation ADD_STRAY_CAT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ADD_STRAY_CAT);
    public static SoundEvent ADD_STRAY_CAT_EVENT = SoundEvent.createVariableRangeEvent(ADD_STRAY_CAT_ID);


    public static final String KILLER_QUEEN_PUNCH_1 = "killer_queen_punch_1";
    public static final ResourceLocation KILLER_QUEEN_PUNCH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_PUNCH_1);
    public static SoundEvent KILLER_QUEEN_PUNCH_1_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_PUNCH_1_ID);
    public static final String KILLER_QUEEN_PUNCH_2 = "killer_queen_punch_2";
    public static final ResourceLocation KILLER_QUEEN_PUNCH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_PUNCH_2);
    public static SoundEvent KILLER_QUEEN_PUNCH_2_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_PUNCH_2_ID);
    public static final String KILLER_QUEEN_HEAVY_PUNCH = "killer_queen_heavy_punch";
    public static final ResourceLocation KILLER_QUEEN_HEAVY_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_HEAVY_PUNCH);
    public static SoundEvent KILLER_QUEEN_HEAVY_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_HEAVY_PUNCH_ID);
    public static final String KQ_MINESWEEPER_PUNCH_1 = "kq_minesweeper_punch_1";
    public static final ResourceLocation KQ_MINESWEEPER_PUNCH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_PUNCH_1);
    public static SoundEvent KQ_MINESWEEPER_PUNCH_1_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_PUNCH_1_ID);
    public static final String KQ_MINESWEEPER_PUNCH_2 = "kq_minesweeper_punch_2";
    public static final ResourceLocation KQ_MINESWEEPER_PUNCH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_PUNCH_2);
    public static SoundEvent KQ_MINESWEEPER_PUNCH_2_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_PUNCH_2_ID);
    public static final String KQ_MINESWEEPER_HEAVY_PUNCH = "kq_minesweeper_heavy_punch";
    public static final ResourceLocation KQ_MINESWEEPER_HEAVY_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_HEAVY_PUNCH);
    public static SoundEvent KQ_MINESWEEPER_HEAVY_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_HEAVY_PUNCH_ID);

    public static final String KILLER_QUEEN_SHIBA = "killer_queen_shiba";
    public static final ResourceLocation KILLER_QUEEN_SHIBA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHIBA);
    public static SoundEvent KILLER_QUEEN_SHIBA_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHIBA_ID);
    public static final String KILLER_QUEEN_SHIBABA = "killer_queen_shibaba";
    public static final ResourceLocation KILLER_QUEEN_SHIBABA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHIBABA);
    public static SoundEvent KILLER_QUEEN_SHIBABA_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHIBABA_ID);
    public static final String KQ_MINESWEEPER_SHIBA = "kq_minesweeper_shiba";
    public static final ResourceLocation KQ_MINESWEEPER_SHIBA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_SHIBA);
    public static SoundEvent KQ_MINESWEEPER_SHIBA_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_SHIBA_ID);
    public static final String KQ_MINESWEEPER_SHIBABA = "kq_minesweeper_shibaba";
    public static final ResourceLocation KQ_MINESWEEPER_SHIBABA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_SHIBABA);
    public static SoundEvent KQ_MINESWEEPER_SHIBABA_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_SHIBABA_ID);
    public static final String KILLER_QUEEN_SHA_SUMMON = "sha_summon";
    public static final ResourceLocation KILLER_QUEEN_SHA_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_SUMMON);
    public static SoundEvent KILLER_QUEEN_SHA_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_SUMMON_ID);
    public static final String KILLER_QUEEN_SHA_MOVING = "sha_moving";
    public static final ResourceLocation KILLER_QUEEN_SHA_MOVING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_MOVING);
    public static SoundEvent KILLER_QUEEN_SHA_MOVING_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_MOVING_ID);
    public static final String KILLER_QUEEN_SHA_DEDEDEDE = "sha_dededede";
    public static final ResourceLocation KILLER_QUEEN_SHA_DEDEDEDE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_DEDEDEDE);
    public static SoundEvent KILLER_QUEEN_SHA_DEDEDEDE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_DEDEDEDE_ID);

    public static final String KILLER_QUEEN_SHA_ALT_CRACKED_KOCCHI = "sha_alt_cracked";
    public static final ResourceLocation KILLER_QUEEN_SHA_ALT_CRACKED_KOCCHI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_ALT_CRACKED_KOCCHI);
    public static SoundEvent KILLER_QUEEN_SHA_ALT_CRACKED_KOCCHI_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_ALT_CRACKED_KOCCHI_ID);
    public static final String KILLER_QUEEN_SHA_CRACKED_KOCCHI = "sha_cracked_kocchi";
    public static final ResourceLocation KILLER_QUEEN_SHA_CRACKED_KOCCHI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_CRACKED_KOCCHI);
    public static SoundEvent KILLER_QUEEN_SHA_CRACKED_KOCCHI_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_CRACKED_KOCCHI_ID);
    public static final String KILLER_QUEEN_SHA_CRACKED_DEDE = "sha_cracked_dede";
    public static final ResourceLocation KILLER_QUEEN_SHA_CRACKED_DEDE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_CRACKED_DEDE);
    public static SoundEvent KILLER_QUEEN_SHA_CRACKED_DEDE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_CRACKED_DEDE_ID);
    public static final String KILLER_QUEEN_SHA_ALT_DEDE = "sha_alt_dede";
    public static final ResourceLocation KILLER_QUEEN_SHA_ALT_DEDE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_ALT_DEDE);
    public static SoundEvent KILLER_QUEEN_SHA_ALT_DEDE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_ALT_DEDE_ID);
    public static final String KILLER_QUEEN_BTD_NOISE = "bites_the_dust_noise";
    public static final ResourceLocation KILLER_QUEEN_BTD_NOISE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_BTD_NOISE);
    public static SoundEvent KILLER_QUEEN_BTD_NOISE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_BTD_NOISE_ID);
    public static final String KILLER_QUEEN_BTD_PLANTED = "bites_the_dust_planted";
    public static final ResourceLocation KILLER_QUEEN_BTD_PLANTED_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_BTD_PLANTED);
    public static SoundEvent KILLER_QUEEN_BTD_PLANTED_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_BTD_PLANTED_ID);
    public static final String KILLER_QUEEN_BTD_DETONATE = "bites_the_dust_detonate";
    public static final ResourceLocation KILLER_QUEEN_BTD_DETONATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_BTD_DETONATE);
    public static SoundEvent KILLER_QUEEN_BTD_DETONATE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_BTD_DETONATE_ID);
    public static final String KILLER_QUEEN_SHA_KOCCHI = "sha_kocchi";
    public static final ResourceLocation KILLER_QUEEN_SHA_KOCCHI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_KOCCHI);
    public static SoundEvent KILLER_QUEEN_SHA_KOCCHI_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_KOCCHI_ID);
    public static final String KILLER_QUEEN_SHA_ALT_KOCCHI = "sha_alt_kocchi";
    public static final ResourceLocation KILLER_QUEEN_SHA_ALT_KOCCHI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SHA_ALT_KOCCHI);
    public static SoundEvent KILLER_QUEEN_SHA_ALT_KOCCHI_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SHA_ALT_KOCCHI_ID);
    public static final String KILLER_QUEEN_BARRAGE = "killer_queen_barrage";
    public static final ResourceLocation KILLER_QUEEN_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_BARRAGE);
    public static SoundEvent KILLER_QUEEN_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_BARRAGE_ID);
    public static final String KQ_SAMURAI_TEAPOT = "kq_samurai_sha";
    public static final ResourceLocation KQ_SAMURAI_TEAPOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_TEAPOT);
    public static SoundEvent KQ_SAMURAI_TEAPOT_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_TEAPOT_ID);
    public static final String KQ_SAMURAI_SHEATHE = "kq_samurai_sheathe";
    public static final ResourceLocation KQ_SAMURAI_SHEATHE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_SHEATHE);
    public static SoundEvent KQ_SAMURAI_SHEATHE_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_SHEATHE_ID);

    public static final String CREEPER_QUEEN_SUMMON = "summon_creeper_queen";
    public static final ResourceLocation CREEPER_QUEEN_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CREEPER_QUEEN_SUMMON);
    public static SoundEvent CREEPER_QUEEN_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(CREEPER_QUEEN_SUMMON_ID);
    public static final String KILLER_QUEEN_SUMMON_DARK = "summon_killer_queen_dark";
    public static final ResourceLocation KILLER_QUEEN_SUMMON_DARK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SUMMON_DARK);
    public static SoundEvent KILLER_QUEEN_SUMMON_DARK_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SUMMON_DARK_ID);
    public static final String KILLER_QUEEN_SUMMON = "summon_killer_queen";
    public static final ResourceLocation KILLER_QUEEN_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_SUMMON);
    public static SoundEvent KILLER_QUEEN_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_SUMMON_ID);
    public static final String KQ_MINESWEEPER_START = "kq_minesweeper_start";
    public static final ResourceLocation KQ_MINESWEEPER_START_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_START);
    public static SoundEvent KQ_MINESWEEPER_START_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_START_ID);
    public static final String KQ_MINESWEEPER_BARRAGE = "kq_minesweeper_barrage";
    public static final ResourceLocation KQ_MINESWEEPER_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_BARRAGE);
    public static SoundEvent KQ_MINESWEEPER_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_BARRAGE_ID);
    public static final String KQ_MINESWEEPER_DETONATE = "kq_minesweeper_detonate";
    public static final ResourceLocation KQ_MINESWEEPER_DETONATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_DETONATE);
    public static SoundEvent KQ_MINESWEEPER_DETONATE_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_DETONATE_ID);
    public static final String KQ_MINESWEEPER_EXPLOSION = "kq_minesweeper_explosion";
    public static final ResourceLocation KQ_MINESWEEPER_EXPLOSION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_EXPLOSION);
    public static SoundEvent KQ_MINESWEEPER_EXPLOSION_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_EXPLOSION_ID);
    public static final String KQ_MINESWEEPER_BTD_DETONATE = "kq_minesweeper_btd_detonate";
    public static final ResourceLocation KQ_MINESWEEPER_BTD_DETONATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_BTD_DETONATE);
    public static SoundEvent KQ_MINESWEEPER_BTD_DETONATE_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_BTD_DETONATE_ID);
    public static final String KQ_MINESWEEPER_BTD_PLANT = "kq_minesweeper_btd_plant";
    public static final ResourceLocation KQ_MINESWEEPER_BTD_PLANT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_BTD_PLANT);
    public static SoundEvent KQ_MINESWEEPER_BTD_PLANT_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_BTD_PLANT_ID);
    public static final String KQ_MINESWEEPER_BTD_NOISE = "kq_minesweeper_btd_noise";
    public static final ResourceLocation KQ_MINESWEEPER_BTD_NOISE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_MINESWEEPER_BTD_NOISE);
    public static SoundEvent KQ_MINESWEEPER_BTD_NOISE_EVENT = SoundEvent.createVariableRangeEvent(KQ_MINESWEEPER_BTD_NOISE_ID);

    public static final String KILLER_QUEEN_DETONATE = "killer_queen_bomb_detonate";
    public static final ResourceLocation KILLER_QUEEN_DETONATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_DETONATE);
    public static SoundEvent KILLER_QUEEN_DETONATE_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_DETONATE_ID);
    public static final String KILLER_QUEEN_EXPLOSION = "killer_queen_explosion";
    public static final ResourceLocation KILLER_QUEEN_EXPLOSION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_EXPLOSION);
    public static SoundEvent KILLER_QUEEN_EXPLOSION_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_EXPLOSION_ID);
    public static final String KILLER_QUEEN_BUBBLE_LAUNCH = "killer_queen_bubble_launch";
    public static final ResourceLocation KILLER_QUEEN_BUBBLE_LAUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_BUBBLE_LAUNCH);
    public static SoundEvent KILLER_QUEEN_BUBBLE_LAUNCH_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_BUBBLE_LAUNCH_ID);
    public static final String KILLER_QUEEN_BUBBLE_SELECT = "killer_queen_select";
    public static final ResourceLocation KILLER_QUEEN_BUBBLE_SELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KILLER_QUEEN_BUBBLE_SELECT);
    public static SoundEvent KILLER_QUEEN_BUBBLE_SELECT_EVENT = SoundEvent.createVariableRangeEvent(KILLER_QUEEN_BUBBLE_SELECT_ID);

    public static final String BITES_THE_DUST_COMBAT = "btd_normal_reset";
    public static final ResourceLocation BITES_THE_DUST_COMBAT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BITES_THE_DUST_COMBAT);
    public static SoundEvent BITES_THE_DUST_COMBAT_EVENT = SoundEvent.createVariableRangeEvent(BITES_THE_DUST_COMBAT_ID);
    public static final String BITES_THE_DUST_DAY = "btd_full_reset";
    public static final ResourceLocation BITES_THE_DUST_DAY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BITES_THE_DUST_DAY);
    public static SoundEvent BITES_THE_DUST_DAY_EVENT = SoundEvent.createVariableRangeEvent(BITES_THE_DUST_DAY_ID);
    public static final String BITES_THE_DUST_ARROW = "btd_arrow";
    public static final ResourceLocation BITES_THE_DUST_ARROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BITES_THE_DUST_ARROW);
    public static SoundEvent BITES_THE_DUST_ARROW_EVENT = SoundEvent.createVariableRangeEvent(BITES_THE_DUST_ARROW_ID);

    public static final String SHA_JUMP = "sha_jump";
    public static final ResourceLocation SHA_JUMP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SHA_JUMP);
    public static SoundEvent SHA_JUMP_EVENT = SoundEvent.createVariableRangeEvent(SHA_JUMP_ID);
    public static final String SHA_MOVING = "sha_moving";
    public static final ResourceLocation SHA_MOVING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SHA_MOVING);
    public static SoundEvent SHA_MOVING_EVENT = SoundEvent.createVariableRangeEvent(SHA_MOVING_ID);
    public static final String STRAY_CAT_BUBBLE_POP = "straycat_bubble_pop";
    public static final ResourceLocation STRAY_CAT_BUBBLE_POP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_BUBBLE_POP);
    public static SoundEvent STRAY_CAT_BUBBLE_POP_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_BUBBLE_POP_ID);
    public static final String STRAY_CAT_BUBBLE_SOUND_1 = "straycat_bubble_sound";
    public static final ResourceLocation STRAY_CAT_BUBBLE_SOUND_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_BUBBLE_SOUND_1);
    public static SoundEvent STRAY_CAT_BUBBLE_SOUND_1_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_BUBBLE_SOUND_1_ID);
    public static final String STRAY_CAT_BUBBLE_SOUND_2 = "straycat_bubble_sound_2";
    public static final ResourceLocation STRAY_CAT_BUBBLE_SOUND_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_BUBBLE_SOUND_2);
    public static SoundEvent STRAY_CAT_BUBBLE_SOUND_2_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_BUBBLE_SOUND_2_ID);
    public static final String STRAY_CAT_BUBBLE_REDIRECT_1 = "straycat_bubble_redirect";
    public static final ResourceLocation STRAY_CAT_BUBBLE_REDIRECT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_BUBBLE_REDIRECT_1);
    public static SoundEvent STRAY_CAT_BUBBLE_REDIRECT_1_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_BUBBLE_SOUND_1_ID);
    public static final String STRAY_CAT_BUBBLE_REDIRECT_2 = "straycat_bubble_redirect_2";
    public static final ResourceLocation STRAY_CAT_BUBBLE_REDIRECT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STRAY_CAT_BUBBLE_REDIRECT_2);
    public static SoundEvent STRAY_CAT_BUBBLE_REDIRECT_2_EVENT = SoundEvent.createVariableRangeEvent(STRAY_CAT_BUBBLE_SOUND_2_ID);

    public static final String KQ_SAMURAI_SUMMON = "kq_samurai_summon";
    public static final ResourceLocation KQ_SAMURAI_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_SUMMON);
    public static SoundEvent KQ_SAMURAI_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_SUMMON_ID);
    public static final String KQ_SAMURAI_BLOCK_PLANT = "kq_samurai_block";
    public static final ResourceLocation KQ_SAMURAI_BLOCK_PLANT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_BLOCK_PLANT);
    public static SoundEvent KQ_SAMURAI_BLOCK_PLANT_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_BLOCK_PLANT_ID);
    public static final String KQ_SAMURAI_MOB_PLANT = "kq_samurai_mob";
    public static final ResourceLocation KQ_SAMURAI_MOB_PLANT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_MOB_PLANT);
    public static SoundEvent KQ_SAMURAI_MOB_PLANT_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_MOB_PLANT_ID);
    public static final String KQ_SAMURAI_BTD_NOISE = "kq_samurai_btd_noise";
    public static final ResourceLocation KQ_SAMURAI_BTD_NOISE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_BTD_NOISE);
    public static SoundEvent KQ_SAMURAI_BTD_NOISE_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_BTD_NOISE_ID);
    public static final String KQ_SAMURAI_STAB = "kq_samurai_stab";
    public static final ResourceLocation KQ_SAMURAI_STAB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_STAB);
    public static SoundEvent KQ_SAMURAI_STAB_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_STAB_ID);
    public static final String KQ_SAMURAI_SLASH = "kq_samurai_slash";
    public static final ResourceLocation KQ_SAMURAI_SLASH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_SLASH);
    public static SoundEvent KQ_SAMURAI_SLASH_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_SLASH_ID);
    public static final String KQ_SAMURAI_WHOOSH_1 = "kq_samurai_whoosh_1";
    public static final ResourceLocation KQ_SAMURAI_WHOOSH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_WHOOSH_1);
    public static SoundEvent KQ_SAMURAI_WHOOSH_1_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_WHOOSH_1_ID);
    public static final String KQ_SAMURAI_WHOOSH_2 = "kq_samurai_whoosh_2";
    public static final ResourceLocation KQ_SAMURAI_WHOOSH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KQ_SAMURAI_WHOOSH_2);
    public static SoundEvent KQ_SAMURAI_WHOOSH_2_EVENT = SoundEvent.createVariableRangeEvent(KQ_SAMURAI_WHOOSH_2_ID);


    public static final String KIRA4_DAMAGE_1 = "kira4_damage_1";
    public static final ResourceLocation KIRA4_DAMAGE_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DAMAGE_1);
    public static SoundEvent KIRA4_DAMAGE_1_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DAMAGE_1_ID);
    public static final String KIRA4_DAMAGE_2 = "kira4_damage_2";
    public static final ResourceLocation KIRA4_DAMAGE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DAMAGE_2);
    public static SoundEvent KIRA4_DAMAGE_2_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DAMAGE_2_ID);
    public static final String KIRA4_DAMAGE_3 = "kira4_damage_3";
    public static final ResourceLocation KIRA4_DAMAGE_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DAMAGE_3);
    public static SoundEvent KIRA4_DAMAGE_3_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DAMAGE_3_ID);
    public static final String KIRA4_DAMAGE_4 = "kira4_damage_4";
    public static final ResourceLocation KIRA4_DAMAGE_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DAMAGE_4);
    public static SoundEvent KIRA4_DAMAGE_4_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DAMAGE_4_ID);
    public static final String KIRA4_DAMAGE_5 = "kira4_damage_5";
    public static final ResourceLocation KIRA4_DAMAGE_5_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DAMAGE_5);
    public static SoundEvent KIRA4_DAMAGE_5_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DAMAGE_5_ID);
    public static final String KIRA4_DAMAGE_6 = "kira4_damage_6";
    public static final ResourceLocation KIRA4_DAMAGE_6_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DAMAGE_6);
    public static SoundEvent KIRA4_DAMAGE_6_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DAMAGE_6_ID);
    public static final String KIRA4_DAMAGE_7 = "kira4_damage_7";
    public static final ResourceLocation KIRA4_DAMAGE_7_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DAMAGE_7);
    public static SoundEvent KIRA4_DAMAGE_7_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DAMAGE_7_ID);

    public static final String KIRA4_DEATH_1 = "kira4_death_1";
    public static final ResourceLocation KIRA4_DEATH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DEATH_1);
    public static SoundEvent KIRA4_DEATH_1_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DEATH_1_ID);
    public static final String KIRA4_DEATH_2 = "kira4_death_2";
    public static final ResourceLocation KIRA4_DEATH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DEATH_2);
    public static SoundEvent KIRA4_DEATH_2_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DEATH_2_ID);
    public static final String KIRA4_DEATH_3 = "kira4_death_3";
    public static final ResourceLocation KIRA4_DEATH_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_DEATH_3);
    public static SoundEvent KIRA4_DEATH_3_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_DEATH_3_ID);

    public static final String KIRA4_LIVE_HAPPY = "kira4_btd_won";
    public static final ResourceLocation KIRA4_LIVE_HAPPY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_LIVE_HAPPY);
    public static SoundEvent KIRA4_LIVE_HAPPY_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_LIVE_HAPPY_ID);
    public static final String KIRA4_I_BEAT_THEM = "kira4_btd_activate";
    public static final ResourceLocation KIRA4_I_BEAT_THEM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_I_BEAT_THEM);
    public static SoundEvent KIRA4_I_BEAT_THEM_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_I_BEAT_THEM_ID);

    public static final String KIRA4_ATTACK_1 = "kira4_attack_1";
    public static final ResourceLocation KIRA4_ATTACK_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_ATTACK_1);
    public static SoundEvent KIRA4_ATTACK_1_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_ATTACK_1_ID);
    public static final String KIRA4_ATTACK_2 = "kira4_attack_2";
    public static final ResourceLocation KIRA4_ATTACK_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_ATTACK_2);
    public static SoundEvent KIRA4_ATTACK_2_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_ATTACK_2_ID);
    public static final String KIRA4_ATTACK_3 = "kira4_attack_3";
    public static final ResourceLocation KIRA4_ATTACK_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_ATTACK_3);
    public static SoundEvent KIRA4_ATTACK_3_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_ATTACK_3_ID);
    public static final String KIRA4_ATTACK_4 = "kira4_attack_4";
    public static final ResourceLocation KIRA4_ATTACK_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_ATTACK_4);
    public static SoundEvent KIRA4_ATTACK_4_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_ATTACK_4_ID);
    public static final String KIRA4_SHIBO = "kira4_shiba";
    public static final ResourceLocation KIRA4_SHIBO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_SHIBO);
    public static SoundEvent KIRA4_SHIBO_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_SHIBO_ID);

    public static final String KIRA4_THREAT = "kira4_threat";
    public static final ResourceLocation KIRA4_THREAT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_THREAT);
    public static SoundEvent KIRA4_THREAT_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_THREAT_ID);
    public static final String KIRA4_IDLE = "kira4_idle_1";
    public static final ResourceLocation KIRA4_IDLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_IDLE);
    public static SoundEvent KIRA4_IDLE_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_IDLE_ID);

    public static final String KIRA4_KILLER_QUEEN_1 = "kira4_kq_1";
    public static final ResourceLocation KIRA4_KILLER_QUEEN_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_KILLER_QUEEN_1);
    public static SoundEvent KIRA4_KILLER_QUEEN_1_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_KILLER_QUEEN_1_ID);
    public static final String KIRA4_KILLER_QUEEN_2 = "kira4_kq_2";
    public static final ResourceLocation KIRA4_KILLER_QUEEN_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_KILLER_QUEEN_2);
    public static SoundEvent KIRA4_KILLER_QUEEN_2_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_KILLER_QUEEN_2_ID);
    public static final String KIRA4_KILLER_QUEEN_3 = "kira4_kq_3";
    public static final ResourceLocation KIRA4_KILLER_QUEEN_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_KILLER_QUEEN_3);
    public static SoundEvent KIRA4_KILLER_QUEEN_3_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_KILLER_QUEEN_3_ID);
    public static final String KIRA4_KILLER_QUEEN_4 = "kira4_kq_4";
    public static final ResourceLocation KIRA4_KILLER_QUEEN_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_KILLER_QUEEN_4);
    public static SoundEvent KIRA4_KILLER_QUEEN_4_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_KILLER_QUEEN_4_ID);

    public static final String KIRA4_MONOLOGUE = "kira4_monologue";
    public static final ResourceLocation KIRA4_MONOLOGUE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_MONOLOGUE);
    public static SoundEvent KIRA4_MONOLOGUE_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_MONOLOGUE_ID);
    public static final String KIRA4_HAYATO = "kira4_hayato";
    public static final ResourceLocation KIRA4_HAYATO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_HAYATO);
    public static SoundEvent KIRA4_HAYATO_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_HAYATO_ID);
    public static final String KIRA4_JOTARO = "kira4_jotaro";
    public static final ResourceLocation KIRA4_JOTARO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_JOTARO);
    public static SoundEvent KIRA4_JOTARO_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_JOTARO_ID);
    public static final String KIRA4_KOICHI_1 = "kira4_koichi_angry_1";
    public static final ResourceLocation KIRA4_KOICHI_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_KOICHI_1);
    public static SoundEvent KIRA4_KOICHI_1_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_KOICHI_1_ID);
    public static final String KIRA4_KOICHI_2 = "kira4_koichi_angry_2";
    public static final ResourceLocation KIRA4_KOICHI_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_KOICHI_2);
    public static SoundEvent KIRA4_KOICHI_2_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_KOICHI_2_ID);

    public static final String KIRA4_JOTARO_SEE = "kira4_can_see";
    public static final ResourceLocation KIRA4_JOTARO_SEE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_JOTARO_SEE);
    public static SoundEvent KIRA4_JOTARO_SEE_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_JOTARO_SEE_ID);
    public static final String KIRA4_JOTARO_WATCH = "jotaro_your_watch";
    public static final ResourceLocation KIRA4_JOTARO_WATCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_JOTARO_WATCH);
    public static SoundEvent KIRA4_JOTARO_WATCH_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_JOTARO_WATCH_ID);
    public static final String KIRA4_JOTARO_STAND = "kira4_jotaro_stand";
    public static final ResourceLocation KIRA4_JOTARO_STAND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_JOTARO_STAND);
    public static SoundEvent KIRA4_JOTARO_STAND_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_JOTARO_STAND_ID);

    public static final String KIRA4_PRIMARY_BOMB = "kira4_kq_bomb";
    public static final ResourceLocation KIRA4_PRIMARY_BOMB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_PRIMARY_BOMB);
    public static SoundEvent KIRA4_PRIMARY_BOMB_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_PRIMARY_BOMB_ID);
    public static final String KIRA4_BTD_1 = "kira4_kq_btd_1";
    public static final ResourceLocation KIRA4_BTD_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_BTD_1);
    public static SoundEvent KIRA4_BTD_1_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_BTD_1_ID);
    public static final String KIRA4_PRIMARY_BOMB_2 = "kira4_kq_bomb_2";
    public static final ResourceLocation KIRA4_PRIMARY_BOMB_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KIRA4_PRIMARY_BOMB_2);
    public static SoundEvent KIRA4_PRIMARY_BOMB_2_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_PRIMARY_BOMB_2_ID);
    public static final String KIRA4_BTD_RANGE = "kira4_btd_range";
    public static final ResourceLocation KIRA4_BTD_RANGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_BTD_RANGE);
    public static SoundEvent KIRA4_BTD_RANGE_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_BTD_RANGE_ID);

    public static final String KIRA4_SHA_1 = "kira4_sha_1";
    public static final ResourceLocation KIRA4_SHA_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_SHA_1);
    public static SoundEvent KIRA4_SHA_1_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_SHA_1_ID);
    public static final String KIRA4_SHA_2 = "kira4_sha_2";
    public static final ResourceLocation KIRA4_SHA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_SHA_2);
    public static SoundEvent KIRA4_SHA_2_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_SHA_2_ID);
    public static final String KIRA4_SHA_3 = "kira4_sha_3";
    public static final ResourceLocation KIRA4_SHA_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+KIRA4_SHA_3);
    public static SoundEvent KIRA4_SHA_3_EVENT = SoundEvent.createVariableRangeEvent(KIRA4_SHA_3_ID);

    public static final String EXPLOSIVE_PUNCH = "explosive_punch";
    public static final ResourceLocation EXPLOSIVE_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXPLOSIVE_PUNCH);
    public static SoundEvent EXPLOSIVE_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(EXPLOSIVE_PUNCH_ID);
    public static final String SNAP = "snap";
    public static final ResourceLocation SNAP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SNAP);
    public static SoundEvent SNAP_EVENT = SoundEvent.createVariableRangeEvent(SNAP_ID);
    public static final String FIRE_BLAST = "fire_blast";
    public static final ResourceLocation FIRE_BLAST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FIRE_BLAST);
    public static SoundEvent FIRE_BLAST_EVENT = SoundEvent.createVariableRangeEvent(FIRE_BLAST_ID);
    public static final String FIRESTORM = "firestorm";
    public static final ResourceLocation FIRESTORM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FIRESTORM);
    public static SoundEvent FIRESTORM_EVENT = SoundEvent.createVariableRangeEvent(FIRESTORM_ID);
    public static final String CROSSFIRE_SHOOT = "crossfire_shoot";
    public static final ResourceLocation CROSSFIRE_SHOOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CROSSFIRE_SHOOT);
    public static SoundEvent CROSSFIRE_SHOOT_EVENT = SoundEvent.createVariableRangeEvent(CROSSFIRE_SHOOT_ID);
    public static final String CROSSFIRE_EXPLODE = "crossfire_explode";
    public static final ResourceLocation CROSSFIRE_EXPLODE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CROSSFIRE_EXPLODE);
    public static SoundEvent CROSSFIRE_EXPLODE_EVENT = SoundEvent.createVariableRangeEvent(CROSSFIRE_EXPLODE_ID);
    public static final String MAGICIANS_RED_CRY = "magicians_red_cry";
    public static final ResourceLocation MAGICIANS_RED_CRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MAGICIANS_RED_CRY);
    public static SoundEvent MAGICIANS_RED_CRY_EVENT = SoundEvent.createVariableRangeEvent(MAGICIANS_RED_CRY_ID);
    public static final String MAGICIANS_RED_CRY_2 = "magicians_red_cry_2";
    public static final ResourceLocation MAGICIANS_RED_CRY_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MAGICIANS_RED_CRY_2);
    public static SoundEvent MAGICIANS_RED_CRY_2_EVENT = SoundEvent.createVariableRangeEvent(MAGICIANS_RED_CRY_2_ID);
    public static final String MAGICIANS_RED_CRY_3 = "magicians_red_cry_3";
    public static final ResourceLocation MAGICIANS_RED_CRY_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MAGICIANS_RED_CRY_3);
    public static SoundEvent MAGICIANS_RED_CRY_3_EVENT = SoundEvent.createVariableRangeEvent(MAGICIANS_RED_CRY_3_ID);
    public static final String MAGICIANS_RED_CHARGE = "magicians_red_charge";
    public static final ResourceLocation MAGICIANS_RED_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MAGICIANS_RED_CHARGE);
    public static SoundEvent MAGICIANS_RED_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(MAGICIANS_RED_CHARGE_ID);
    public static final String STAND_FLAME_HIT = "stand_flame_hit";
    public static final ResourceLocation STAND_FLAME_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_FLAME_HIT);
    public static SoundEvent STAND_FLAME_HIT_EVENT = SoundEvent.createVariableRangeEvent(STAND_FLAME_HIT_ID);
    public static final String FIREBALL_SHOOT = "fireball_shoot";
    public static final ResourceLocation FIREBALL_SHOOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FIREBALL_SHOOT);
    public static SoundEvent FIREBALL_SHOOT_EVENT = SoundEvent.createVariableRangeEvent(FIREBALL_SHOOT_ID);
    public static final String FIREBALL_HIT = "fireball_hit";
    public static final ResourceLocation FIREBALL_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FIREBALL_HIT);
    public static SoundEvent FIREBALL_HIT_EVENT = SoundEvent.createVariableRangeEvent(FIREBALL_HIT_ID);
    public static final String LASSO = "lasso";
    public static final ResourceLocation LASSO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LASSO);
    public static SoundEvent LASSO_EVENT = SoundEvent.createVariableRangeEvent(LASSO_ID);
    public static final String FLAMETHROWER = "flamethrower";
    public static final ResourceLocation FLAMETHROWER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FLAMETHROWER);
    public static SoundEvent FLAMETHROWER_EVENT = SoundEvent.createVariableRangeEvent(FLAMETHROWER_ID);
    public static final String FIRE_WHOOSH = "fire_whoosh";
    public static final ResourceLocation FIRE_WHOOSH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FIRE_WHOOSH);
    public static SoundEvent FIRE_WHOOSH_EVENT = SoundEvent.createVariableRangeEvent(FIRE_WHOOSH_ID);
    public static final String FIRE_STRIKE = "fire_strike";
    public static final ResourceLocation FIRE_STRIKE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FIRE_STRIKE);
    public static SoundEvent FIRE_STRIKE_EVENT = SoundEvent.createVariableRangeEvent(FIRE_STRIKE_ID);
    public static final String FIRE_STRIKE_LAST = "fire_strike_last";
    public static final ResourceLocation FIRE_STRIKE_LAST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FIRE_STRIKE_LAST);
    public static SoundEvent FIRE_STRIKE_LAST_EVENT = SoundEvent.createVariableRangeEvent(FIRE_STRIKE_LAST_ID);
    public static final String EXPLOSIVE_BAT = "explosive_bat";
    public static final ResourceLocation EXPLOSIVE_BAT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXPLOSIVE_BAT);
    public static SoundEvent EXPLOSIVE_BAT_EVENT = SoundEvent.createVariableRangeEvent(EXPLOSIVE_BAT_ID);
    public static final String OVA_SUMMON = "ova_summon";
    public static final ResourceLocation OVA_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+OVA_SUMMON);
    public static SoundEvent OVA_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(OVA_SUMMON_ID);

    public static final String SUMMON_MAGICIAN = "summon_magician";
    public static final ResourceLocation SUMMON_MAGICIAN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_MAGICIAN);
    public static SoundEvent SUMMON_MAGICIAN_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_MAGICIAN_ID);

    public static final String FINAL_KICK = "final_kick";
    public static final ResourceLocation FINAL_KICK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FINAL_KICK);
    public static SoundEvent FINAL_KICK_EVENT = SoundEvent.createVariableRangeEvent(FINAL_KICK_ID);

    public static final String DREAD_SUMMON = "dread_summon";
    public static final ResourceLocation DREAD_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DREAD_SUMMON);
    public static SoundEvent DREAD_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(DREAD_SUMMON_ID);

    public static final String STAND_GUARD_SOUND = "stand_guard";
    public static final ResourceLocation STAND_GUARD_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_GUARD_SOUND);
    public static SoundEvent STAND_GUARD_SOUND_EVENT = SoundEvent.createVariableRangeEvent(STAND_GUARD_SOUND_ID);

    public static final String MELEE_GUARD_SOUND = "melee_guard";
    public static final ResourceLocation MELEE_GUARD_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MELEE_GUARD_SOUND);
    public static SoundEvent MELEE_GUARD_SOUND_EVENT = SoundEvent.createVariableRangeEvent(MELEE_GUARD_SOUND_ID);

    public static final String HIT_1_SOUND = "hit_sfx1";
    public static final ResourceLocation HIT_1_SOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HIT_1_SOUND);
    public static SoundEvent HIT_1_SOUND_EVENT = SoundEvent.createVariableRangeEvent(HIT_1_SOUND_ID);

    public static final String TIME_STOP_THE_WORLD = "timestop_the_world";
    public static final ResourceLocation TIME_STOP_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_THE_WORLD);
    public static SoundEvent TIME_STOP_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_THE_WORLD_ID);


    public static final String TIME_STOP_THE_WORLD2 = "timestop_the_world2";
    public static final ResourceLocation TIME_STOP_THE_WORLD2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_THE_WORLD2);
    public static SoundEvent TIME_STOP_THE_WORLD2_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_THE_WORLD2_ID);
    public static final String TIME_STOP_THE_WORLD3 = "timestop_the_world3";
    public static final ResourceLocation TIME_STOP_THE_WORLD3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_THE_WORLD3);
    public static SoundEvent TIME_STOP_THE_WORLD3_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_THE_WORLD3_ID);

    public static final String TIME_STOP_VOICE_THE_WORLD = "timestop_voice_theworld";
    public static final ResourceLocation TIME_STOP_VOICE_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_VOICE_THE_WORLD);
    public static SoundEvent TIME_STOP_VOICE_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_VOICE_THE_WORLD_ID);
    public static final String TIME_STOP_VOICE_THE_WORLD2 = "timestop_voice_theworld2";
    public static final ResourceLocation TIME_STOP_VOICE_THE_WORLD2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_VOICE_THE_WORLD2);
    public static SoundEvent TIME_STOP_VOICE_THE_WORLD2_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_VOICE_THE_WORLD2_ID);


    public static final String TIME_STOP_VOICE_THE_WORLD3 = "timestop_voice_theworld3";
    public static final ResourceLocation TIME_STOP_VOICE_THE_WORLD3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_VOICE_THE_WORLD3);
    public static SoundEvent TIME_STOP_VOICE_THE_WORLD3_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_VOICE_THE_WORLD3_ID);

    public static final String TIME_STOP_TICKING = "timestop_ticking";
    public static final ResourceLocation TIME_STOP_TICKING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_TICKING);
    public static SoundEvent TIME_STOP_TICKING_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_TICKING_ID);

    public static final String TIME_STOP_CHARGE_THE_WORLD = "timestop_charge_theworld";
    public static final ResourceLocation TIME_STOP_CHARGE_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_CHARGE_THE_WORLD);
    public static SoundEvent TIME_STOP_CHARGE_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_CHARGE_THE_WORLD_ID);

    public static final String TIME_STOP_RESUME_THE_WORLD = "timestop_resume_theworld";
    public static final ResourceLocation TIME_STOP_RESUME_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_RESUME_THE_WORLD);
    public static SoundEvent TIME_STOP_RESUME_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_RESUME_THE_WORLD_ID);

    public static final String TIME_STOP_RESUME_THE_WORLD2 = "timestop_resume_theworld2";
    public static final ResourceLocation TIME_STOP_RESUME_THE_WORLD2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_RESUME_THE_WORLD2);
    public static SoundEvent TIME_STOP_RESUME_THE_WORLD2_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_RESUME_THE_WORLD2_ID);

    public static final String TIME_STOP_IMPACT = "timestop_impact";
    public static final ResourceLocation TIME_STOP_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_IMPACT);
    public static SoundEvent TIME_STOP_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_IMPACT_ID);

    public static final String TIME_STOP_IMPACT2 = "timestop_impact2";
    public static final ResourceLocation TIME_STOP_IMPACT2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_IMPACT2);
    public static SoundEvent TIME_STOP_IMPACT2_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_IMPACT2_ID);

    public static final String TIME_STOP_STAR_PLATINUM = "timestop_star_platinum";
    public static final ResourceLocation TIME_STOP_STAR_PLATINUM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_STOP_STAR_PLATINUM);
    public static SoundEvent TIME_STOP_STAR_PLATINUM_EVENT = SoundEvent.createVariableRangeEvent(TIME_STOP_STAR_PLATINUM_ID);

    public static final String TIME_RESUME = "timeresume";
    public static final ResourceLocation TIME_RESUME_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TIME_RESUME);
    public static SoundEvent TIME_RESUME_EVENT = SoundEvent.createVariableRangeEvent(TIME_RESUME_ID);
    public static final String THE_WORLD_OVER_HEAVEN = "the_world_over_heaven";
    public static final ResourceLocation THE_WORLD_OVER_HEAVEN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+THE_WORLD_OVER_HEAVEN);
    public static SoundEvent THE_WORLD_OVER_HEAVEN_EVENT = SoundEvent.createVariableRangeEvent(THE_WORLD_OVER_HEAVEN_ID);


    public static final String WH_PULL = "wh_pull";
    public static final ResourceLocation WH_PULL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+WH_PULL);
    public static SoundEvent WH_PULL_EVENT = SoundEvent.createVariableRangeEvent(WH_PULL_ID);
    public static final String WH_PUSH = "wh_push";
    public static final ResourceLocation WH_PUSH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+WH_PUSH);
    public static SoundEvent WH_PUSH_EVENT = SoundEvent.createVariableRangeEvent(WH_PUSH_ID);


    public static final String D4C_MENU_BLOCK_END = "4c_menu_block_end";
    public static final ResourceLocation D4C_MENU_BLOCK_END_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_MENU_BLOCK_END);
    public static SoundEvent D4C_MENU_BLOCK_END_EVENT = SoundEvent.createVariableRangeEvent(D4C_MENU_BLOCK_END_ID);
    public static final String D4C_MENU_BLOCK_START = "4c_menu_block_start";
    public static final ResourceLocation D4C_MENU_BLOCK_START_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_MENU_BLOCK_START);
    public static SoundEvent D4C_MENU_BLOCK_START_EVENT = SoundEvent.createVariableRangeEvent(D4C_MENU_BLOCK_START_ID);
    public static final String D4C_MENU_CLONE_SELECT = "4c_menu_clone_select";
    public static final ResourceLocation D4C_MENU_CLONE_SELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_MENU_CLONE_SELECT);
    public static SoundEvent D4C_MENU_CLONE_SELECT_EVENT = SoundEvent.createVariableRangeEvent(D4C_MENU_CLONE_SELECT_ID);
    public static final String D4C_MENU_CLONE_DESELECT = "4c_menu_clone_deselect";
    public static final ResourceLocation D4C_MENU_CLONE_DESELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_MENU_CLONE_DESELECT);
    public static SoundEvent D4C_MENU_CLONE_DESELECT_EVENT = SoundEvent.createVariableRangeEvent(D4C_MENU_CLONE_DESELECT_ID);
    public static final String D4C_MENU_CLONE_MASS_SELECT = "4c_menu_mass_select";
    public static final ResourceLocation D4C_MENU_CLONE_MASS_SELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_MENU_CLONE_MASS_SELECT);
    public static SoundEvent D4C_MENU_CLONE_MASS_SELECT_EVENT = SoundEvent.createVariableRangeEvent(D4C_MENU_CLONE_MASS_SELECT_ID);
    public static final String D4C_MENU_CLONE_TASK = "4c_menu_clone_task";
    public static final ResourceLocation D4C_MENU_CLONE_TASK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_MENU_CLONE_TASK);
    public static SoundEvent D4C_MENU_CLONE_TASK_EVENT = SoundEvent.createVariableRangeEvent(D4C_MENU_CLONE_TASK_ID);
    public static final String D4C_MENU_TOGGLE_ON = "4c_menu_toggle_on";
    public static final ResourceLocation D4C_MENU_TOGGLE_ON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+D4C_MENU_TOGGLE_ON);
    public static SoundEvent D4C_MENU_TOGGLE_ON_EVENT = SoundEvent.createVariableRangeEvent(D4C_MENU_TOGGLE_ON_ID);

    public static final String  ARCADE_TIMESTOP = "arcade_timestop";
    public static final ResourceLocation ARCADE_TIMESTOP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_TIMESTOP);
    public static SoundEvent ARCADE_TIMESTOP_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_TIMESTOP_ID);
    public static final String  ARCADE_TIMESTOP_2 = "arcade_timestop_2";
    public static final ResourceLocation ARCADE_TIMESTOP_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_TIMESTOP_2);
    public static SoundEvent ARCADE_TIMESTOP_2_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_TIMESTOP_2_ID);
    public static final String  ARCADE_MUDA = "arcade_muda";
    public static final ResourceLocation ARCADE_MUDA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_MUDA);
    public static SoundEvent ARCADE_MUDA_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_MUDA_ID);
    public static final String  ARCADE_MUDA_2 = "arcade_muda_2";
    public static final ResourceLocation ARCADE_MUDA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_MUDA_2);
    public static SoundEvent ARCADE_MUDA_2_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_MUDA_2_ID);
    public static final String  ARCADE_MUDA_3 = "arcade_muda_3";
    public static final ResourceLocation ARCADE_MUDA_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_MUDA_3);
    public static SoundEvent ARCADE_MUDA_3_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_MUDA_3_ID);
    public static final String  ARCADE_URI = "arcade_uri";
    public static final ResourceLocation ARCADE_URI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_URI);
    public static SoundEvent ARCADE_URI_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_URI_ID);
    public static final String  ARCADE_BARRAGE = "arcade_barrage";
    public static final ResourceLocation ARCADE_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_BARRAGE);
    public static SoundEvent ARCADE_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_BARRAGE_ID);
    public static final String  ARCADE_IMPALE = "arcade_impale";
    public static final ResourceLocation ARCADE_IMPALE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_IMPALE);
    public static SoundEvent ARCADE_IMPALE_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_IMPALE_ID);
    public static final String  ARCADE_TIME_RESUME = "arcade_time_resume";
    public static final ResourceLocation ARCADE_TIME_RESUME_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_TIME_RESUME);
    public static SoundEvent ARCADE_TIME_RESUME_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_TIME_RESUME_ID);
    public static final String  ARCADE_LONG_TS = "arcade_long_ts";
    public static final ResourceLocation ARCADE_LONG_TS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_LONG_TS);
    public static SoundEvent ARCADE_LONG_TS_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_LONG_TS_ID);
    public static final String  ARCADE_SHORT_TS = "arcade_short_ts";
    public static final ResourceLocation ARCADE_SHORT_TS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_SHORT_TS);
    public static SoundEvent ARCADE_SHORT_TS_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_SHORT_TS_ID);


    public static final String  ARCADE_ORA = "arcade_ora_1";
    public static final ResourceLocation ARCADE_ORA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_ORA);
    public static SoundEvent ARCADE_ORA_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_ORA_ID);
    public static final String  ARCADE_ORA_2 = "arcade_ora_2";
    public static final ResourceLocation ARCADE_ORA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_ORA_2);
    public static SoundEvent ARCADE_ORA_2_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_ORA_2_ID);
    public static final String  ARCADE_ORA_3 = "arcade_ora_3";
    public static final ResourceLocation ARCADE_ORA_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_ORA_3);
    public static SoundEvent ARCADE_ORA_3_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_ORA_3_ID);
    public static final String  ARCADE_STAR_PLATINUM_BARRAGE = "arcade_star_platinum_barrage";
    public static final ResourceLocation ARCADE_STAR_PLATINUM_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_STAR_PLATINUM_BARRAGE);
    public static SoundEvent ARCADE_STAR_PLATINUM_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_STAR_PLATINUM_BARRAGE_ID);
    public static final String  ARCADE_STAR_PLATINUM_TIME_STOP = "arcade_star_platinum_time_stop";
    public static final ResourceLocation ARCADE_STAR_PLATINUM_TIME_STOP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_STAR_PLATINUM_TIME_STOP);
    public static SoundEvent ARCADE_STAR_PLATINUM_TIME_STOP_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_STAR_PLATINUM_TIME_STOP_ID);
    public static final String  ARCADE_STAR_PLATINUM_SHORT_TS = "arcade_star_platinum_short_ts";
    public static final ResourceLocation ARCADE_STAR_PLATINUM_SHORT_TS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_STAR_PLATINUM_SHORT_TS);
    public static SoundEvent ARCADE_STAR_PLATINUM_SHORT_TS_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_STAR_PLATINUM_SHORT_TS_ID);
    public static final String  ARCADE_STAR_FINGER = "arcade_star_finger";
    public static final ResourceLocation ARCADE_STAR_FINGER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ARCADE_STAR_FINGER);
    public static SoundEvent ARCADE_STAR_FINGER_EVENT = SoundEvent.createVariableRangeEvent(ARCADE_STAR_FINGER_ID);

    public static final String CINDERELLA_SUMMON = "cinderella_summon";
    public static final ResourceLocation CINDERELLA_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CINDERELLA_SUMMON);
    public static SoundEvent CINDERELLA_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(CINDERELLA_SUMMON_ID);
    public static final String CINDERELLA_ATTACK = "cinderella_attack";
    public static final ResourceLocation CINDERELLA_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CINDERELLA_ATTACK);
    public static SoundEvent CINDERELLA_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(CINDERELLA_ATTACK_ID);

    public static final String CINDERELLA_SPARKLE = "cinderella_sparkle";
    public static final ResourceLocation CINDERELLA_SPARKLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CINDERELLA_SPARKLE);
    public static SoundEvent CINDERELLA_SPARKLE_EVENT = SoundEvent.createVariableRangeEvent(CINDERELLA_SPARKLE_ID);
    public static final String CINDERELLA_FAIL = "cinderella_fail";
    public static final ResourceLocation CINDERELLA_FAIL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CINDERELLA_FAIL);
    public static SoundEvent CINDERELLA_FAIL_EVENT = SoundEvent.createVariableRangeEvent(CINDERELLA_FAIL_ID);

    public static final String CINDERELLA_VISAGE_CREATION = "cinderella_visage_creation";
    public static final ResourceLocation CINDERELLA_VISAGE_CREATION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CINDERELLA_VISAGE_CREATION);
    public static SoundEvent CINDERELLA_VISAGE_CREATION_EVENT = SoundEvent.createVariableRangeEvent(CINDERELLA_VISAGE_CREATION_ID);
    
    public static final String KING_NOTHING_SUMMON = "king_nothing_summon";
    public static final ResourceLocation KING_NOTHING_SUMMON_ID = Roundabout.location(KING_NOTHING_SUMMON);
    public static SoundEvent KING_NOTHING_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_SUMMON_ID);
    public static final String KING_NOTHING_PHASE = "king_nothing_phase";
    public static final ResourceLocation KING_NOTHING_PHASE_ID = Roundabout.location(KING_NOTHING_PHASE);
    public static SoundEvent KING_NOTHING_PHASE_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_PHASE_ID);
    public static final String KING_NOTHING_DESUMMON = "king_nothing_desummon";
    public static final ResourceLocation KING_NOTHING_DESUMMON_ID = Roundabout.location(KING_NOTHING_DESUMMON);
    public static SoundEvent KING_NOTHING_DESUMMON_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_DESUMMON_ID);
    public static final String KING_NOTHING_SNIFF = "king_nothing_sniff";
    public static final ResourceLocation KING_NOTHING_SNIFF_ID = Roundabout.location(KING_NOTHING_SNIFF);
    public static SoundEvent KING_NOTHING_SNIFF_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_SNIFF_ID);
    public static final String KING_NOTHING_DETECT = "king_nothing_detect";
    public static final ResourceLocation KING_NOTHING_DETECT_ID = Roundabout.location(KING_NOTHING_DETECT);
    public static SoundEvent KING_NOTHING_DETECT_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_DETECT_ID);
    public static final String KING_NOTHING_FAIL = "king_nothing_fail";
    public static final ResourceLocation KING_NOTHING_FAIL_ID = Roundabout.location(KING_NOTHING_FAIL);
    public static SoundEvent KING_NOTHING_FAIL_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_FAIL_ID);
    public static final String KING_NOTHING_HIDDEN_MODE = "king_nothing_hidden_mode";
    public static final ResourceLocation KING_NOTHING_HIDDEN_MODE_ID = Roundabout.location(KING_NOTHING_HIDDEN_MODE);
    public static SoundEvent KING_NOTHING_HIDDEN_MODE_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_HIDDEN_MODE_ID);
    public static final String KING_NOTHING_HIDDEN_TRACK_START = "king_nothing_hidden_track_start";
    public static final ResourceLocation KING_NOTHING_HIDDEN_TRACK_START_ID = Roundabout.location(KING_NOTHING_HIDDEN_TRACK_START);
    public static SoundEvent KING_NOTHING_HIDDEN_TRACK_START_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_HIDDEN_TRACK_START_ID);
    public static final String KING_NOTHING_HIDDEN_TRACK_END = "king_nothing_hidden_track_end";
    public static final ResourceLocation KING_NOTHING_HIDDEN_TRACK_END_ID = Roundabout.location(KING_NOTHING_HIDDEN_TRACK_END);
    public static SoundEvent KING_NOTHING_HIDDEN_TRACK_END_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_HIDDEN_TRACK_END_ID);
    public static final String KING_NOTHING_GUI_HOVER = "king_nothing_gui_hover";
    public static final ResourceLocation KING_NOTHING_GUI_HOVER_ID = Roundabout.location(KING_NOTHING_GUI_HOVER);
    public static SoundEvent KING_NOTHING_GUI_HOVER_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_GUI_HOVER_ID);
    public static final String KING_NOTHING_GUI_CONFIRM = "king_nothing_gui_confirm";
    public static final ResourceLocation KING_NOTHING_GUI_CONFIRM_ID = Roundabout.location(KING_NOTHING_GUI_CONFIRM);
    public static SoundEvent KING_NOTHING_GUI_CONFIRM_EVENT = SoundEvent.createVariableRangeEvent(KING_NOTHING_GUI_CONFIRM_ID);


    public static final String PLANET_WAVES_SUMMON = "planet_waves_summon";
    public static final ResourceLocation PLANET_WAVES_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PLANET_WAVES_SUMMON);
    public static SoundEvent PLANET_WAVES_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(PLANET_WAVES_SUMMON_ID);

    public static final String PLANET_WAVES_METEOR_SHOWER = "planet_waves_meteor_shower";
    public static final ResourceLocation PLANET_WAVES_METEOR_SHOWER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PLANET_WAVES_METEOR_SHOWER);
    public static SoundEvent PLANET_WAVES_METEOR_SHOWER_EVENT = SoundEvent.createVariableRangeEvent(PLANET_WAVES_METEOR_SHOWER_ID);

    public static final String PLANET_WAVES_BIG_METEOR = "planet_waves_big_meteor";
    public static final ResourceLocation PLANET_WAVES_BIG_METEOR_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PLANET_WAVES_BIG_METEOR);
    public static SoundEvent PLANET_WAVES_BIG_METEOR_EVENT = SoundEvent.createVariableRangeEvent(PLANET_WAVES_BIG_METEOR_ID);

    public static final String PLANET_WAVES_DISINTEGRATION = "planet_waves_disintegration";
    public static final ResourceLocation PLANET_WAVES_DISINTEGRATION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PLANET_WAVES_DISINTEGRATION);
    public static SoundEvent PLANET_WAVES_DISINTEGRATION_EVENT = SoundEvent.createVariableRangeEvent(PLANET_WAVES_DISINTEGRATION_ID);

    public static final String PLANET_WAVES_TARGET = "planet_waves_target";
    public static final ResourceLocation PLANET_WAVES_TARGET_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PLANET_WAVES_TARGET);
    public static SoundEvent PLANET_WAVES_TARGET_EVENT = SoundEvent.createVariableRangeEvent(PLANET_WAVES_TARGET_ID);

    public static final String PURPLE_HAZE_SUMMON = "purple_haze_summon";
    public static final ResourceLocation PURPLE_HAZE_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_SUMMON);
    public static SoundEvent PURPLE_HAZE_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_SUMMON_ID);

    public static final String PURPLE_HAZE_BARRAGE_CRY = "purple_haze_barrage_cry";
    public static final ResourceLocation PURPLE_HAZE_BARRAGE_CRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_BARRAGE_CRY);
    public static SoundEvent PURPLE_HAZE_BARRAGE_CRY_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_BARRAGE_CRY_ID);
    public static final String PURPLE_HAZE_PUNCH = "purple_haze_punch";
    public static final ResourceLocation PURPLE_HAZE_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_PUNCH);
    public static SoundEvent PURPLE_HAZE_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_PUNCH_ID);
    public static final String PURPLE_HAZE_HEAVY_PUNCH = "purple_haze_heavy_punch";
    public static final ResourceLocation PURPLE_HAZE_HEAVY_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_HEAVY_PUNCH);
    public static SoundEvent PURPLE_HAZE_HEAVY_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_HEAVY_PUNCH_ID);
    public static final String PURPLE_HAZE_KICK_BARRAGE_CRY = "purple_haze_kick_barrage_cry";
    public static final ResourceLocation PURPLE_HAZE_KICK_BARRAGE_CRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_KICK_BARRAGE_CRY);
    public static SoundEvent PURPLE_HAZE_KICK_BARRAGE_CRY_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_KICK_BARRAGE_CRY_ID);
    public static final String PURPLE_HAZE_BARRAGE_HIT = "purple_haze_barrage_hit";
    public static final ResourceLocation PURPLE_HAZE_BARRAGE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_BARRAGE_HIT);
    public static SoundEvent PURPLE_HAZE_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_BARRAGE_HIT_ID);
    public static final String PURPLE_HAZE_BARRAGE_FINISHER = "purple_haze_barrage_finisher";
    public static final ResourceLocation PURPLE_HAZE_BARRAGE_FINISHER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_BARRAGE_FINISHER);
    public static SoundEvent PURPLE_HAZE_BARRAGE_FINISHER_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_BARRAGE_FINISHER_ID);

    public static final String PURPLE_HAZE_SMOKE = "purple_haze_smoke";
    public static final ResourceLocation PURPLE_HAZE_SMOKE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_SMOKE);
    public static SoundEvent PURPLE_HAZE_SMOKE_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_SMOKE_ID);

    public static final String PURPLE_HAZE_DISTORTION_SMOKE = "purple_haze_distortion_smoke";
    public static final ResourceLocation PURPLE_HAZE_DISTORTION_SMOKE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_DISTORTION_SMOKE);
    public static SoundEvent PURPLE_HAZE_DISTORTION_SMOKE_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_DISTORTION_SMOKE_ID);

    public static final String PURPLE_HAZE_POD_BITE = "purple_haze_pod_bite";
    public static final ResourceLocation PURPLE_HAZE_POD_BITE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_POD_BITE);
    public static SoundEvent PURPLE_HAZE_POD_BITE_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_POD_BITE_ID);

    public static final String PURPLE_HAZE_POD_LAUNCH = "ph_pod_launch";
    public static final ResourceLocation PURPLE_HAZE_POD_LAUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_POD_LAUNCH);
    public static SoundEvent PURPLE_HAZE_POD_LAUNCH_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_POD_LAUNCH_ID);

    public static final String PURPLE_HAZE_STRANGLE_START = "ph_strangle";
    public static final ResourceLocation PURPLE_HAZE_STRANGLE_START_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_STRANGLE_START);
    public static SoundEvent PURPLE_HAZE_STRANGLE_START_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_STRANGLE_START_ID);
    public static final String PURPLE_HAZE_STRANGLE_RUN = "ph_strangle_run";
    public static final ResourceLocation PURPLE_HAZE_STRANGLE_RUN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_STRANGLE_RUN);
    public static SoundEvent PURPLE_HAZE_STRANGLE_RUN_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_STRANGLE_RUN_ID);
    public static final String PURPLE_HAZE_STRANGLE_GRAB = "ph_strangle_grab";
    public static final ResourceLocation PURPLE_HAZE_STRANGLE_GRAB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_STRANGLE_GRAB);
    public static SoundEvent PURPLE_HAZE_STRANGLE_GRAB_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_STRANGLE_GRAB_ID);
    public static final String PURPLE_HAZE_SWITCH_POD = "ph_type_switch";
    public static final ResourceLocation PURPLE_HAZE_SWITCH_POD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_SWITCH_POD);
    public static SoundEvent PURPLE_HAZE_SWITCH_POD_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_SWITCH_POD_ID);
    public static final String PURPLE_HAZE_KICK = "ph_kick";
    public static final ResourceLocation PURPLE_HAZE_KICK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_KICK);
    public static SoundEvent PURPLE_HAZE_KICK_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_KICK_ID);
    public static final String PURPLE_HAZE_PHASE_1 = "ph_phase_1";
    public static final ResourceLocation PURPLE_HAZE_PHASE_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_PHASE_1);
    public static SoundEvent PURPLE_HAZE_PHASE_1_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_PHASE_1_ID);
    public static final String PURPLE_HAZE_PHASE_2 = "ph_phase_2";
    public static final ResourceLocation PURPLE_HAZE_PHASE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_PHASE_2);
    public static SoundEvent PURPLE_HAZE_PHASE_2_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_PHASE_2_ID);
    public static final String PURPLE_HAZE_PHASE_3 = "ph_phase_3";
    public static final ResourceLocation PURPLE_HAZE_PHASE_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_PHASE_3);
    public static SoundEvent PURPLE_HAZE_PHASE_3_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_PHASE_3_ID);
    public static final String PURPLE_HAZE_SPIT = "ph_spit";
    public static final ResourceLocation PURPLE_HAZE_SPIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PURPLE_HAZE_SPIT);
    public static SoundEvent PURPLE_HAZE_SPIT_EVENT = SoundEvent.createVariableRangeEvent(PURPLE_HAZE_SPIT_ID);

    public static final String AL_CHARGE = "al_charge";
    public static final ResourceLocation AL_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+AL_CHARGE);
    public static SoundEvent AL_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(AL_CHARGE_ID);
    public static final String AL_MOVE = "al_move";
    public static final ResourceLocation AL_MOVE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+AL_MOVE);
    public static SoundEvent AL_MOVE_EVENT = SoundEvent.createVariableRangeEvent(AL_MOVE_ID);


    public static final String POLNAREFF_SC_SUMMON_1 = "pol_summon_1";
    public static final ResourceLocation POLNAREFF_SC_SUMMON_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POLNAREFF_SC_SUMMON_1);
    public static SoundEvent POLNAREFF_SC_SUMMON_1_EVENT = SoundEvent.createVariableRangeEvent(POLNAREFF_SC_SUMMON_1_ID);
    public static final String POLNAREFF_SC_SUMMON_2 = "pol_summon_2";
    public static final ResourceLocation POLNAREFF_SC_SUMMON_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POLNAREFF_SC_SUMMON_2);
    public static SoundEvent POLNAREFF_SC_SUMMON_2_EVENT = SoundEvent.createVariableRangeEvent(POLNAREFF_SC_SUMMON_2_ID);

    public static final String POLNAREFF_SC_HURT_1 = "pol_hurt_1";
    public static final ResourceLocation POLNAREFF_SC_HURT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POLNAREFF_SC_HURT_1);
    public static SoundEvent POLNAREFF_SC_HURT_1_EVENT = SoundEvent.createVariableRangeEvent(POLNAREFF_SC_SUMMON_1_ID);
    public static final String POLNAREFF_SC_HURT_2 = "pol_hurt_2";
    public static final ResourceLocation POLNAREFF_SC_HURT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POLNAREFF_SC_HURT_2);
    public static SoundEvent POLNAREFF_SC_HURT_2_EVENT = SoundEvent.createVariableRangeEvent(POLNAREFF_SC_SUMMON_2_ID);

    public static final String POLNAREFF_SC_IDLE_1 = "pol_idle_1";
    public static final ResourceLocation POLNAREFF_SC_IDLE_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POLNAREFF_SC_IDLE_1);
    public static SoundEvent POLNAREFF_SC_IDLE_1_EVENT = SoundEvent.createVariableRangeEvent(POLNAREFF_SC_IDLE_1_ID);

    public static final String POLNAREFF_SC_DIE_1 = "pol_die_1";
    public static final ResourceLocation POLNAREFF_SC_DIE_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POLNAREFF_SC_DIE_1);
    public static SoundEvent POLNAREFF_SC_DIE_1_EVENT = SoundEvent.createVariableRangeEvent(POLNAREFF_SC_DIE_1_ID);

    public static final String POLNAREFF_SC_ARMOR_OFF = "pol_armor_off";
    public static final ResourceLocation POLNAREFF_SC_ARMOR_OFF_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POLNAREFF_SC_ARMOR_OFF);
    public static SoundEvent POLNAREFF_SC_ARMOR_OFF_EVENT = SoundEvent.createVariableRangeEvent(POLNAREFF_SC_ARMOR_OFF_ID);


    public static final String SILVER_CHARIOT_SUMMON = "silver_chariot_summon";
    public static final ResourceLocation SILVER_CHARIOT_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_SUMMON);
    public static SoundEvent SILVER_CHARIOT_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_SUMMON_ID);

    public static final String SILVER_CHARIOT_BARRAGE = "silver_chariot_barrage";
    public static final ResourceLocation SILVER_CHARIOT_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_BARRAGE);
    public static SoundEvent SILVER_CHARIOT_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_BARRAGE_ID);

    public static final String SILVER_CHARIOT_BARRAGE_CRY = "silver_chariot_barrage_cry";
    public static final ResourceLocation SILVER_CHARIOT_BARRAGE_CRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_BARRAGE_CRY);
    public static SoundEvent SILVER_CHARIOT_BARRAGE_CRY_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_BARRAGE_CRY_ID);

    public static final String SILVER_CHARIOT_ARMOR_SHED = "silver_chariot_armor_shed";
    public static final ResourceLocation SILVER_CHARIOT_ARMOR_SHED_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_ARMOR_SHED);
    public static SoundEvent SILVER_CHARIOT_ARMOR_SHED_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_ARMOR_SHED_ID);

    public static final String SILVER_CHARIOT_RAPIER_SLASH = "silver_chariot_rapier_slash";
    public static final ResourceLocation SILVER_CHARIOT_RAPIER_SLASH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_RAPIER_SLASH);
    public static SoundEvent SILVER_CHARIOT_RAPIER_SLASH_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_RAPIER_SLASH_ID);

    public static final String SILVER_CHARIOT_RAPIER_SLASH_ENTITY_HIT = "silver_chariot_rapier_slash_entity_hit";
    public static final ResourceLocation SILVER_CHARIOT_RAPIER_SLASH_ENTITY_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_RAPIER_SLASH_ENTITY_HIT);
    public static SoundEvent SILVER_CHARIOT_RAPIER_SLASH_ENTITY_HIT_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_RAPIER_SLASH_ENTITY_HIT_ID);

    public static final String SILVER_CHARIOT_OFFHAND_WEAPON_HIT = "silver_chariot_offhand_weapon_hit";
    public static final ResourceLocation SILVER_CHARIOT_OFFHAND_WEAPON_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_OFFHAND_WEAPON_HIT);
    public static SoundEvent SILVER_CHARIOT_OFFHAND_WEAPON_HIT_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_OFFHAND_WEAPON_HIT_ID);

    public static final String SILVER_CHARIOT_RAPIER_SHOT = "silver_chariot_rapier_shot";
    public static final ResourceLocation SILVER_CHARIOT_RAPIER_SHOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_RAPIER_SHOT);
    public static SoundEvent SILVER_CHARIOT_RAPIER_SHOT_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_RAPIER_SHOT_ID);

    public static final String SILVER_CHARIOT_FINAL_HIT_CRY = "silver_chariot_final_hit_cry";
    public static final ResourceLocation SILVER_CHARIOT_FINAL_HIT_CRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_FINAL_HIT_CRY);
    public static SoundEvent SILVER_CHARIOT_FINAL_HIT_CRY_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_FINAL_HIT_CRY_ID);

    public static final String SILVER_CHARIOT_HIT_1 = "silver_chariot_hit_1";
    public static final ResourceLocation SILVER_CHARIOT_HIT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_HIT_1);
    public static SoundEvent SILVER_CHARIOT_HIT_1_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_HIT_1_ID);

    public static final String SILVER_CHARIOT_HIT_2 = "silver_chariot_hit_2";
    public static final ResourceLocation SILVER_CHARIOT_HIT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_HIT_2);
    public static SoundEvent SILVER_CHARIOT_HIT_2_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_HIT_2_ID);

    public static final String SILVER_CHARIOT_HIT_3 = "silver_chariot_hit_3";
    public static final ResourceLocation SILVER_CHARIOT_HIT_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_HIT_3);
    public static SoundEvent SILVER_CHARIOT_HIT_3_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_HIT_3_ID);

    public static final String SILVER_CHARIOT_HIT_4 = "silver_chariot_hit_4";
    public static final ResourceLocation SILVER_CHARIOT_HIT_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_HIT_4);
    public static SoundEvent SILVER_CHARIOT_HIT_4_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_HIT_4_ID);

    public static final String SILVER_CHARIOT_AFTERIMAGE = "silver_chariot_afterimage";
    public static final ResourceLocation SILVER_CHARIOT_AFTERIMAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_AFTERIMAGE);
    public static SoundEvent SILVER_CHARIOT_AFTERIMAGE_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_AFTERIMAGE_ID);

    public static final String SILVER_CHARIOT_RAPIER_SHOT_REDIRECT = "silver_chariot_rapier_shot_redirect";
    public static final ResourceLocation SILVER_CHARIOT_RAPIER_SHOT_REDIRECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_RAPIER_SHOT_REDIRECT);
    public static SoundEvent SILVER_CHARIOT_RAPIER_SHOT_REDIRECT_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_RAPIER_SHOT_REDIRECT_ID);

    public static final String SILVER_CHARIOT_RAPIER_SHOT_BLOCK_IMPACT = "silver_chariot_rapier_shot_block_impact";
    public static final ResourceLocation SILVER_CHARIOT_RAPIER_SHOT_BLOCK_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_RAPIER_SHOT_BLOCK_IMPACT);
    public static SoundEvent SILVER_CHARIOT_RAPIER_SHOT_BLOCK_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_RAPIER_SHOT_BLOCK_IMPACT_ID);

    public static final String SILVER_CHARIOT_RAPIER_SHOT_ENTITY_IMPACT = "silver_chariot_rapier_shot_entity_impact";
    public static final ResourceLocation SILVER_CHARIOT_RAPIER_SHOT_ENTITY_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_RAPIER_SHOT_ENTITY_IMPACT);
    public static SoundEvent SILVER_CHARIOT_RAPIER_SHOT_ENTITY_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_RAPIER_SHOT_ENTITY_IMPACT_ID);

    public static final String SILVER_CHARIOT_STATUE_CUTTING = "silver_chariot_statue_cutting";
    public static final ResourceLocation SILVER_CHARIOT_STATUE_CUTTING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_STATUE_CUTTING);
    public static SoundEvent SILVER_CHARIOT_STATUE_CUTTING_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_STATUE_CUTTING_ID);

    public static final String SILVER_CHARIOT_SLAB_CUTTING = "silver_chariot_slab_cutting";
    public static final ResourceLocation SILVER_CHARIOT_SLAB_CUTTING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_SLAB_CUTTING);
    public static SoundEvent SILVER_CHARIOT_SLAB_CUTTING_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_SLAB_CUTTING_ID);

    public static final String SILVER_CHARIOT_SELF_GRAB = "silver_chariot_self_grab";
    public static final ResourceLocation SILVER_CHARIOT_SELF_GRAB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_SELF_GRAB);
    public static SoundEvent SILVER_CHARIOT_SELF_GRAB_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_SELF_GRAB_ID);

    public static final String SILVER_CHARIOT_SELF_THROW = "silver_chariot_self_throw";
    public static final ResourceLocation SILVER_CHARIOT_SELF_THROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_SELF_THROW);
    public static SoundEvent SILVER_CHARIOT_SELF_THROW_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_SELF_THROW_ID);

    public static final String SILVER_CHARIOT_RAPIER_SPIN = "silver_chariot_rapier_spin";
    public static final ResourceLocation SILVER_CHARIOT_RAPIER_SPIN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_RAPIER_SPIN);
    public static SoundEvent SILVER_CHARIOT_RAPIER_SPIN_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_RAPIER_SPIN_ID);

    public static final String SILVER_CHARIOT_VAULT = "silver_chariot_vault";
    public static final ResourceLocation SILVER_CHARIOT_VAULT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_VAULT);
    public static SoundEvent SILVER_CHARIOT_VAULT_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_VAULT_ID);

    public static final String SILVER_CHARIOT_REBOUND = "silver_chariot_rebound";
    public static final ResourceLocation SILVER_CHARIOT_REBOUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_REBOUND);
    public static SoundEvent SILVER_CHARIOT_REBOUND_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_REBOUND_ID);

    public static final String SILVER_CHARIOT_WHIFF_1 = "silver_chariot_whiff_1";
    public static final ResourceLocation SILVER_CHARIOT_WHIFF_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_WHIFF_1);
    public static SoundEvent SILVER_CHARIOT_WHIFF_1_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_WHIFF_1_ID);

    public static final String SILVER_CHARIOT_WHIFF_2 = "silver_chariot_whiff_2";
    public static final ResourceLocation SILVER_CHARIOT_WHIFF_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SILVER_CHARIOT_WHIFF_2);
    public static SoundEvent SILVER_CHARIOT_WHIFF_2_EVENT = SoundEvent.createVariableRangeEvent(SILVER_CHARIOT_WHIFF_2_ID);

    public static final String RATT_SUMMON = "ratt_summon";
    public static final ResourceLocation RATT_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_SUMMON);
    public static SoundEvent RATT_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(RATT_SUMMON_ID);
    public static final String RATT_PLACE = "ratt_place";
    public static final ResourceLocation RATT_PLACE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_PLACE);
    public static SoundEvent RATT_PLACE_EVENT = SoundEvent.createVariableRangeEvent(RATT_PLACE_ID);
    public static final String RATT_DEPLACE = "ratt_deplace";
    public static final ResourceLocation RATT_DEPLACE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_DEPLACE);
    public static SoundEvent RATT_DEPLACE_EVENT = SoundEvent.createVariableRangeEvent(RATT_DEPLACE_ID);
    public static final String RATT_SCOPE = "ratt_scope";
    public static final ResourceLocation RATT_SCOPE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_SCOPE);
    public static SoundEvent RATT_SCOPE_EVENT = SoundEvent.createVariableRangeEvent(RATT_SCOPE_ID);
    public static final String RATT_DESCOPE = "ratt_descope";
    public static final ResourceLocation RATT_DESCOPE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_DESCOPE);
    public static SoundEvent RATT_DESCOPE_EVENT = SoundEvent.createVariableRangeEvent(RATT_DESCOPE_ID);
    public static final String RATT_DART_THUNK = "ratt_dart_thunk";
    public static final ResourceLocation RATT_DART_THUNK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_DART_THUNK);
    public static SoundEvent RATT_DART_THUNK_EVENT = SoundEvent.createVariableRangeEvent(RATT_DART_THUNK_ID);
    public static final String RATT_DART_IMPACT = "ratt_dart_impact";
    public static final ResourceLocation RATT_DART_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_DART_IMPACT);
    public static SoundEvent RATT_DART_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(RATT_DART_THUNK_ID);
    public static final String RATT_LOADING = "ratt_loading";
    public static final ResourceLocation RATT_LOADING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_LOADING);
    public static SoundEvent RATT_LOADING_EVENT = SoundEvent.createVariableRangeEvent(RATT_LOADING_ID);
    public static final String RATT_FIRING = "ratt_firing";
    public static final ResourceLocation RATT_FIRING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_FIRING);
    public static SoundEvent RATT_FIRING_EVENT = SoundEvent.createVariableRangeEvent(RATT_FIRING_ID);
    public static final String RATT_LEAP = "ratt_leap";
    public static final ResourceLocation RATT_LEAP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_LEAP);
    public static SoundEvent RATT_LEAP_EVENT = SoundEvent.createVariableRangeEvent(RATT_LEAP_ID);
    public static final String RATT_MODE_CHANGE = "ratt_mode_change";
    public static final ResourceLocation RATT_MODE_CHANGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RATT_MODE_CHANGE);
    public static SoundEvent RATT_MODE_CHANGE_EVENT = SoundEvent.createVariableRangeEvent(RATT_MODE_CHANGE_ID);
    public static final String RATT_BOUNCE = "ratt_bounce";
    public static final ResourceLocation RATT_BOUNCE_ID = new ResourceLocation(Roundabout.MOD_ID,RATT_BOUNCE);
    public static SoundEvent RATT_BOUNCE_EVENT = SoundEvent.createVariableRangeEvent(RATT_BOUNCE_ID);


    public static final String ANUBIS_POSSESSION = "anubis_possession";
    public static final ResourceLocation ANUBIS_POSSESSION_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_POSSESSION);
    public static SoundEvent ANUBIS_POSSESSION_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_POSSESSION_ID);
    public static final String ANUBIS_SUMMON = "anubis_summon";
    public static final ResourceLocation ANUBIS_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_SUMMON);
    public static SoundEvent ANUBIS_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_SUMMON_ID);
    public static final String ANUBIS_ALLURING = "anubis_alluring";
    public static final ResourceLocation ANUBIS_ALLURING_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_ALLURING);
    public static SoundEvent ANUBIS_ALLURING_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_ALLURING_ID);
    public static final String ANUBIS_RAGING = "anubis_raging";
    public static final ResourceLocation ANUBIS_RAGING_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_RAGING);
    public static SoundEvent ANUBIS_RAGING_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_RAGING_ID);
    public static final String ANUBIS_BACKFLIP = "anubis_backflip";
    public static final ResourceLocation ANUBIS_BACKFLIP_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_BACKFLIP);
    public static SoundEvent ANUBIS_BACKFLIP_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_BACKFLIP_ID);
    public static final String ANUBIS_POGO_LAUNCH = "anubis_pogo_launch";
    public static final ResourceLocation ANUBIS_POGO_LAUNCH_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_POGO_LAUNCH);
    public static SoundEvent ANUBIS_POGO_LAUNCH_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_POGO_LAUNCH_ID);
    public static final String ANUBIS_POGO_HIT = "anubis_pogo_hit";
    public static final ResourceLocation ANUBIS_POGO_HIT_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_POGO_HIT);
    public static SoundEvent ANUBIS_POGO_HIT_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_POGO_HIT_ID);
    public static final String ANUBIS_BARRAGE_1 = "anubis_barrage_1";
    public static final ResourceLocation ANUBIS_BARRAGE_1_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_BARRAGE_1);
    public static SoundEvent ANUBIS_BARRAGE_1_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_BARRAGE_1_ID);
    public static final String ANUBIS_BARRAGE_1_HIT = "anubis_barrage_1_hit";
    public static final ResourceLocation ANUBIS_BARRAGE_1_HIT_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_BARRAGE_1_HIT);
    public static SoundEvent ANUBIS_BARRAGE_1_HIT_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_BARRAGE_1_HIT_ID);
    public static final String ANUBIS_BARRAGE_END = "anubis_barrage_end";
    public static final ResourceLocation ANUBIS_BARRAGE_END_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_BARRAGE_END);
    public static SoundEvent ANUBIS_BARRAGE_END_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_BARRAGE_END_ID);
    public static final String ANUBIS_SWING = "anubis_swing";
    public static final ResourceLocation ANUBIS_SWING_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_SWING);
    public static SoundEvent ANUBIS_SWING_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_SWING_ID);
    public static final String ANUBIS_CROUCH_SWING = "anubis_crouch_swing";
    public static final ResourceLocation ANUBIS_CROUCH_SWING_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_CROUCH_SWING);
    public static SoundEvent ANUBIS_CROUCH_SWING_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_CROUCH_SWING_ID);
    public static final String ANUBIS_DOUBLE_CUT = "anubis_double_cut";
    public static final ResourceLocation ANUBIS_DOUBLE_CUT_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_DOUBLE_CUT);
    public static SoundEvent ANUBIS_DOUBLE_CUT_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_DOUBLE_CUT_ID);
    public static final String ANUBIS_THRUST_CUT = "anubis_thrust_cut";
    public static final ResourceLocation ANUBIS_THRUST_CUT_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_THRUST_CUT);
    public static SoundEvent ANUBIS_THRUST_CUT_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_THRUST_CUT_ID);
    public static final String ANUBIS_THRUST_MISS = "anubis_thrust_miss";
    public static final ResourceLocation ANUBIS_THRUST_MISS_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_THRUST_MISS);
    public static SoundEvent ANUBIS_THRUST_MISS_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_THRUST_MISS_ID);
    public static final String ANUBIS_UPPERCUT = "anubis_uppercut";
    public static final ResourceLocation ANUBIS_UPPERCUT_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_UPPERCUT);
    public static SoundEvent ANUBIS_UPPERCUT_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_UPPERCUT_ID);
    public static final String ANUBIS_SHIELDBREAK = "anubis_shieldbreak";
    public static final ResourceLocation ANUBIS_SHIELDBREAK_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_SHIELDBREAK);
    public static SoundEvent ANUBIS_SHIELDBREAK_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_SHIELDBREAK_ID);
    public static final String ANUBIS_EXTRA = "anubis_extra";
    public static final ResourceLocation ANUBIS_EXTRA_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_EXTRA);
    public static SoundEvent ANUBIS_EXTRA_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_EXTRA_ID);
    public static final String ANUBIS_EMPOWER = "anubis_empower";
    public static final ResourceLocation ANUBIS_EMPOWER_ID = new ResourceLocation(Roundabout.MOD_ID,ANUBIS_EMPOWER);
    public static SoundEvent ANUBIS_EMPOWER_EVENT = SoundEvent.createVariableRangeEvent(ANUBIS_EMPOWER_ID);

    public static final String TUSK_SAW_MINE = "tusk_saw_mine";
    public static final ResourceLocation TUSK_SAW_MINE_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_SAW_MINE);
    public static SoundEvent TUSK_SAW_MINE_EVENT = SoundEvent.createVariableRangeEvent(TUSK_SAW_MINE_ID);
    public static final String TUSK_LEAP = "tusk_leap";
    public static final ResourceLocation TUSK_LEAP_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_LEAP);
    public static SoundEvent TUSK_LEAP_EVENT = SoundEvent.createVariableRangeEvent(TUSK_LEAP_ID);
    public static final String TUSK_SHOCKWAVE = "tusk_shockwave";
    public static final ResourceLocation TUSK_SHOCKWAVE_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_SHOCKWAVE);
    public static SoundEvent TUSK_SHOCKWAVE_EVENT = SoundEvent.createVariableRangeEvent(TUSK_SHOCKWAVE_ID);
    public static final String TUSK_SPIN_THROW = "tusk_spin_throw";
    public static final ResourceLocation TUSK_SPIN_THROW_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_SPIN_THROW);
    public static SoundEvent TUSK_SPIN_THROW_EVENT = SoundEvent.createVariableRangeEvent(TUSK_SPIN_THROW_ID);
    public static final String TUSK_1_SUMMON = "tusk_1_summon";
    public static final ResourceLocation TUSK_1_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_1_SUMMON);
    public static SoundEvent TUSK_1_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(TUSK_1_SUMMON_ID);
    public static final String TUSK_2_SUMMON = "tusk_2_summon";
    public static final ResourceLocation TUSK_2_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_2_SUMMON);
    public static SoundEvent TUSK_2_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(TUSK_2_SUMMON_ID);
    public static final String TUSK_3_SUMMON = "tusk_3_summon";
    public static final ResourceLocation TUSK_3_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_3_SUMMON);
    public static SoundEvent TUSK_3_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(TUSK_3_SUMMON_ID);
    public static final String TUSK_FLATTEN = "tusk_flatten";
    public static final ResourceLocation TUSK_FLATTEN_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_FLATTEN);
    public static SoundEvent TUSK_FLATTEN_EVENT = SoundEvent.createVariableRangeEvent(TUSK_FLATTEN_ID);
    public static final String TUSK_WARP = "tusk_warp";
    public static final ResourceLocation TUSK_WARP_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_WARP);
    public static SoundEvent TUSK_WARP_EVENT = SoundEvent.createVariableRangeEvent(TUSK_WARP_ID);
    public static final String TUSK_4_SUMMON = "tusk_4_summon";
    public static final ResourceLocation TUSK_4_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_4_SUMMON);
    public static SoundEvent TUSK_4_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(TUSK_4_SUMMON_ID);
    public static final String TUSK_2_SHOOT = "tusk_2_shoot";
    public static final ResourceLocation TUSK_2_SHOOT_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_2_SHOOT);
    public static SoundEvent TUSK_2_SHOOT_EVENT = SoundEvent.createVariableRangeEvent(TUSK_2_SHOOT_ID);
    public static final String TUSK_2_CHARGE = "tusk_2_charge";
    public static final ResourceLocation TUSK_2_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_2_CHARGE);
    public static SoundEvent TUSK_2_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(TUSK_2_CHARGE_ID);
    public static final String TUSK_1_CHARGE = "tusk_1_charge";
    public static final ResourceLocation TUSK_1_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_1_CHARGE);
    public static SoundEvent TUSK_1_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(TUSK_1_CHARGE_ID);
    public static final String TUSK_1_SHOOT = "tusk_1_shoot";
    public static final ResourceLocation TUSK_1_SHOOT_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_1_SHOOT);
    public static SoundEvent TUSK_1_SHOOT_EVENT = SoundEvent.createVariableRangeEvent(TUSK_1_SHOOT_ID);
    public static final String TUSK_HOLE_MOVE = "tusk_hole_move";
    public static final ResourceLocation TUSK_HOLE_MOVE_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_HOLE_MOVE);
    public static SoundEvent TUSK_HOLE_MOVE_EVENT = SoundEvent.createVariableRangeEvent(TUSK_HOLE_MOVE_ID);
    public static final String TUSK_GRAB = "tusk_grab";
    public static final ResourceLocation TUSK_GRAB_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_GRAB);
    public static SoundEvent TUSK_GRAB_EVENT = SoundEvent.createVariableRangeEvent(TUSK_GRAB_ID);
    public static final String TUSK_HOLE_IMPACT = "tusk_hole_impact";
    public static final ResourceLocation TUSK_HOLE_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_HOLE_IMPACT);
    public static SoundEvent TUSK_HOLE_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(TUSK_HOLE_IMPACT_ID);
    public static final String TUSK_REVERSE = "tusk_reverse";
    public static final ResourceLocation TUSK_REVERSE_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_REVERSE);
    public static SoundEvent TUSK_REVERSE_EVENT = SoundEvent.createVariableRangeEvent(TUSK_REVERSE_ID);
    public static final String TUSK_ORA_RUSH = "tusk_ora_rush";
    public static final ResourceLocation TUSK_ORA_RUSH_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_ORA_RUSH);
    public static SoundEvent TUSK_ORA_RUSH_EVENT = SoundEvent.createVariableRangeEvent(TUSK_ORA_RUSH_ID);
    public static final String TUSK_FINAL_ORA = "tusk_final_ora";
    public static final ResourceLocation TUSK_FINAL_ORA_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_FINAL_ORA);
    public static SoundEvent TUSK_FINAL_ORA_EVENT = SoundEvent.createVariableRangeEvent(TUSK_FINAL_ORA_ID);
    public static final String TUSK_WALL_BREAK = "tusk_wall_break";
    public static final ResourceLocation TUSK_WALL_BREAK_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_WALL_BREAK);
    public static SoundEvent TUSK_WALL_BREAK_EVENT = SoundEvent.createVariableRangeEvent(TUSK_WALL_BREAK_ID);
    public static final String TUSK_ADVANCE = "tusk_advance";
    public static final ResourceLocation TUSK_ADVANCE_ID = new ResourceLocation(Roundabout.MOD_ID,TUSK_ADVANCE);
    public static SoundEvent TUSK_ADVANCE_EVENT = SoundEvent.createVariableRangeEvent(TUSK_ADVANCE_ID);



    public static final String UNLOCK_SKIN = "unlock_skin";
    public static final ResourceLocation UNLOCK_SKIN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+UNLOCK_SKIN);
    public static SoundEvent UNLOCK_SKIN_EVENT = SoundEvent.createVariableRangeEvent(UNLOCK_SKIN_ID);

    public static final String CAN_BOUNCE = "can_bounce";
    public static final ResourceLocation CAN_BOUNCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CAN_BOUNCE);
    public static SoundEvent CAN_BOUNCE_EVENT = SoundEvent.createVariableRangeEvent(CAN_BOUNCE_ID);

    public static final String CAN_BOUNCE_END = "can_bounce_end";
    public static final ResourceLocation CAN_BOUNCE_END_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CAN_BOUNCE_END);
    public static SoundEvent CAN_BOUNCE_END_EVENT = SoundEvent.createVariableRangeEvent(CAN_BOUNCE_END_ID);

    public static final String GASOLINE_EXPLOSION = "gasoline_explosion";
    public static final ResourceLocation GASOLINE_EXPLOSION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GASOLINE_EXPLOSION);
    public static SoundEvent GASOLINE_EXPLOSION_EVENT = SoundEvent.createVariableRangeEvent(GASOLINE_EXPLOSION_ID);
    public static final String GAS_CAN_THROW = "gas_can_throw";
    public static final ResourceLocation GAS_CAN_THROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GAS_CAN_THROW);
    public static SoundEvent GAS_CAN_THROW_EVENT = SoundEvent.createVariableRangeEvent(GAS_CAN_THROW_ID);
    public static final String MATCH_THROW = "match_throw";
    public static final ResourceLocation MATCH_THROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+MATCH_THROW);
    public static SoundEvent MATCH_THROW_EVENT = SoundEvent.createVariableRangeEvent(MATCH_THROW_ID);

    public static final String BLOOD_REGEN = "blood_regen";
    public static final ResourceLocation BLOOD_REGEN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOOD_REGEN);
    public static SoundEvent BLOOD_REGEN_EVENT = SoundEvent.createVariableRangeEvent(BLOOD_REGEN_ID);
    public static final String BLOOD_REGEN_FINISH = "blood_regen_finish";
    public static final ResourceLocation BLOOD_REGEN_FINISH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOOD_REGEN_FINISH);
    public static SoundEvent BLOOD_REGEN_FINISH_EVENT = SoundEvent.createVariableRangeEvent(BLOOD_REGEN_FINISH_ID);

    public static final String HARPOON_THROW = "harpoon_throw";
    public static final ResourceLocation HARPOON_THROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HARPOON_THROW);
    public static SoundEvent HARPOON_THROW_EVENT = SoundEvent.createVariableRangeEvent(HARPOON_THROW_ID);
    public static final String HARPOON_HIT = "harpoon_hit";
    public static final ResourceLocation HARPOON_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HARPOON_HIT);
    public static SoundEvent HARPOON_HIT_EVENT = SoundEvent.createVariableRangeEvent(HARPOON_HIT_ID);
    public static final String HARPOON_CRIT = "harpoon_crit";
    public static final ResourceLocation HARPOON_CRIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HARPOON_CRIT);
    public static SoundEvent HARPOON_CRIT_EVENT = SoundEvent.createVariableRangeEvent(HARPOON_CRIT_ID);
    public static final String HARPOON_GROUND = "harpoon_ground";
    public static final ResourceLocation HARPOON_GROUND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HARPOON_GROUND);
    public static SoundEvent HARPOON_GROUND_EVENT = SoundEvent.createVariableRangeEvent(HARPOON_GROUND_ID);
    public static final String HARPOON_RETURN = "harpoon_return";
    public static final ResourceLocation HARPOON_RETURN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HARPOON_RETURN);
    public static SoundEvent HARPOON_RETURN_EVENT = SoundEvent.createVariableRangeEvent(HARPOON_RETURN_ID);

    public static final String BOWLER_HAT_AIM_SOUND = "bowler_hat_aim";
    public static final ResourceLocation BOWLER_HAT_AIM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BOWLER_HAT_AIM_SOUND);
    public static SoundEvent BOWLER_HAT_AIM_SOUND_EVENT = SoundEvent.createVariableRangeEvent(BOWLER_HAT_AIM_ID);
    public static final String BOWLER_HAT_FLY_SOUND = "bowler_hat_fly";
    public static final ResourceLocation BOWLER_HAT_FLY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BOWLER_HAT_FLY_SOUND);
    public static SoundEvent BOWLER_HAT_FLY_SOUND_EVENT = SoundEvent.createVariableRangeEvent(BOWLER_HAT_FLY_ID);


    public static final String VAMPIRE_DASH = "vampire_dash";
    public static final ResourceLocation VAMPIRE_DASH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_DASH);
    public static SoundEvent VAMPIRE_DASH_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_DASH_ID);
    public static final String VAMPIRE_GLEAM = "vampire_gleam";
    public static final ResourceLocation VAMPIRE_GLEAM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_GLEAM);
    public static SoundEvent VAMPIRE_GLEAM_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_GLEAM_ID);

    public static final String ICY_WIND = "icy_wind";
    public static final ResourceLocation ICY_WIND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ICY_WIND);
    public static SoundEvent ICY_WIND_EVENT = SoundEvent.createVariableRangeEvent(ICY_WIND_ID);


    public static final String GLAIVE_CHARGE = "glaive_charge";
    public static final ResourceLocation GLAIVE_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GLAIVE_CHARGE);
    public static SoundEvent GLAIVE_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(GLAIVE_CHARGE_ID);
    public static final String GLAIVE_ATTACK = "glaive_attack";
    public static final ResourceLocation GLAIVE_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GLAIVE_ATTACK);
    public static SoundEvent GLAIVE_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(GLAIVE_ATTACK_ID);

    public static final String FOG_CLONE = "fog_clone";
    public static final ResourceLocation FOG_CLONE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FOG_CLONE);
    public static SoundEvent FOG_CLONE_EVENT = SoundEvent.createVariableRangeEvent(FOG_CLONE_ID);
    public static final String POP = "pop";
    public static final ResourceLocation POP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+POP);
    public static SoundEvent POP_EVENT = SoundEvent.createVariableRangeEvent(POP_ID);


    public static final String BLOCK_GRAB = "block_grab";
    public static final ResourceLocation BLOCK_GRAB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOCK_GRAB);
    public static SoundEvent BLOCK_GRAB_EVENT = SoundEvent.createVariableRangeEvent(BLOCK_GRAB_ID);
    public static final String BLOCK_THROW = "block_throw";
    public static final ResourceLocation BLOCK_THROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BLOCK_THROW);
    public static SoundEvent BLOCK_THROW_EVENT = SoundEvent.createVariableRangeEvent(BLOCK_THROW_ID);
    public static final String ITEM_CATCH = "star_platinum_catch";
    public static final ResourceLocation ITEM_CATCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ITEM_CATCH);
    public static SoundEvent ITEM_CATCH_EVENT = SoundEvent.createVariableRangeEvent(ITEM_CATCH_ID);

    public static final String BALL_BEARING_SHOT = "ball_bearing_shot";
    public static final ResourceLocation BALL_BEARING_SHOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BALL_BEARING_SHOT);
    public static SoundEvent BALL_BEARING_SHOT_EVENT = SoundEvent.createVariableRangeEvent(BALL_BEARING_SHOT_ID);


    public static final String EVIL_AURA_BLAST = "evil_aura_blast";
    public static final ResourceLocation EVIL_AURA_BLAST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EVIL_AURA_BLAST);
    public static SoundEvent EVIL_AURA_BLAST_EVENT = SoundEvent.createVariableRangeEvent(EVIL_AURA_BLAST_ID);
    public static final String AURA_IMPACT = "aura_impact";
    public static final ResourceLocation AURA_IMPACT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+AURA_IMPACT);
    public static SoundEvent AURA_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(AURA_IMPACT_ID);

    public static final String VAMPIRE_CAMO = "vampire_camo";
    public static final ResourceLocation VAMPIRE_CAMO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_CAMO);
    public static SoundEvent VAMPIRE_CAMO_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_CAMO_ID);



    public static final String HEY_YA_1 = "hey_ya_1";
    public static final ResourceLocation HEY_YA_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_1);
    public static SoundEvent HEY_YA_1_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_1_ID);
    public static final String HEY_YA_2 = "hey_ya_2";
    public static final ResourceLocation HEY_YA_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_2);
    public static SoundEvent HEY_YA_2_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_2_ID);
    public static final String HEY_YA_3 = "hey_ya_3";
    public static final ResourceLocation HEY_YA_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_3);
    public static SoundEvent HEY_YA_3_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_3_ID);
    public static final String HEY_YA_4 = "hey_ya_4";
    public static final ResourceLocation HEY_YA_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_4);
    public static SoundEvent HEY_YA_4_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_4_ID);
    public static final String HEY_YA_5 = "hey_ya_5";
    public static final ResourceLocation HEY_YA_5_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_5);
    public static SoundEvent HEY_YA_5_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_5_ID);
    public static final String HEY_YA_6 = "hey_ya_6";
    public static final ResourceLocation HEY_YA_6_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_6);
    public static SoundEvent HEY_YA_6_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_6_ID);
    public static final String HEY_YA_7 = "hey_ya_7";
    public static final ResourceLocation HEY_YA_7_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_7);
    public static SoundEvent HEY_YA_7_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_7_ID);

    public static final String HEY_YA_SUMMON = "hey_ya_summon";
    public static final ResourceLocation HEY_YA_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEY_YA_SUMMON);
    public static SoundEvent HEY_YA_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(HEY_YA_SUMMON_ID);

    public static final String SUMMON_ACHTUNG = "summon_achtung";
    public static final ResourceLocation SUMMON_ACHTUNG_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_ACHTUNG);
    public static SoundEvent SUMMON_ACHTUNG_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_ACHTUNG_ID);
    public static final String SURVIVOR_SUMMON = "survivor_summon";
    public static final ResourceLocation SURVIVOR_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SURVIVOR_SUMMON);
    public static SoundEvent SURVIVOR_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(SURVIVOR_SUMMON_ID);

    public static final String SURVIVOR_SHOCK = "survivor_shock";
    public static final ResourceLocation SURVIVOR_SHOCK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SURVIVOR_SHOCK);
    public static SoundEvent SURVIVOR_SHOCK_EVENT = SoundEvent.createVariableRangeEvent(SURVIVOR_SHOCK_ID);

    public static final String SURVIVOR_PLACE = "survivor_place";
    public static final ResourceLocation SURVIVOR_PLACE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SURVIVOR_PLACE);
    public static SoundEvent SURVIVOR_PLACE_EVENT = SoundEvent.createVariableRangeEvent(SURVIVOR_PLACE_ID);

    public static final String SURVIVOR_REMOVE = "survivor_remove";
    public static final ResourceLocation SURVIVOR_REMOVE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SURVIVOR_REMOVE);
    public static SoundEvent SURVIVOR_REMOVE_EVENT = SoundEvent.createVariableRangeEvent(SURVIVOR_REMOVE_ID);


    public static final String BC_UI_SELECT = "bc_ui_select";
    public static final ResourceLocation BC_UI_SELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_UI_SELECT);
    public static SoundEvent BC_UI_SELECT_EVENT = SoundEvent.createVariableRangeEvent(BC_UI_SELECT_ID);
    public static final String BC_SOLDIER_SHOT = "bc_soldier_shot";
    public static final ResourceLocation BC_SOLDIER_SHOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_SOLDIER_SHOT);
    public static SoundEvent BC_SOLDIER_SHOT_EVENT = SoundEvent.createVariableRangeEvent(BC_SOLDIER_SHOT_ID);
    public static final String BC_BUNDLE_SHOT = "bc_bundle_shot";
    public static final ResourceLocation BC_BUNDLE_SHOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_BUNDLE_SHOT);
    public static SoundEvent BC_BUNDLE_SHOT_EVENT = SoundEvent.createVariableRangeEvent(BC_BUNDLE_SHOT_ID);

    public static final String BC_SUMMON = "bc_summon";
    public static final ResourceLocation BC_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_SUMMON);
    public static SoundEvent BC_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(BC_SUMMON_ID);
    public static final String BC_TROOP_SUMMON = "bc_troop_summon";
    public static final ResourceLocation BC_TROOP_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_TROOP_SUMMON);
    public static SoundEvent BC_TROOP_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(BC_TROOP_SUMMON_ID);
    public static final String BC_BUNDLE_SUMMON = "bc_bundle_summon";
    public static final ResourceLocation BC_BUNDLE_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_BUNDLE_SUMMON);
    public static SoundEvent BC_BUNDLE_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(BC_BUNDLE_SUMMON_ID);
    public static final String BC_HELICOPTER_SUMMON = "bc_helicopter_summon";
    public static final ResourceLocation BC_HELICOPTER_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_HELICOPTER_SUMMON);
    public static SoundEvent BC_HELICOPTER_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(BC_HELICOPTER_SUMMON_ID);
    public static final String BC_TANK_SUMMON = "bc_tank_summon";
    public static final ResourceLocation BC_TANK_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_TANK_SUMMON);
    public static SoundEvent BC_TANK_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(BC_TANK_SUMMON_ID);

    public static final String BC_PARACHUTE_LOOP = "bc_parachute_loop";
    public static final ResourceLocation BC_PARACHUTE_LOOP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_PARACHUTE_LOOP);
    public static SoundEvent BC_PARACHUTE_LOOP_EVENT = SoundEvent.createVariableRangeEvent(BC_PARACHUTE_LOOP_ID);
    public static final String BC_PARACHUTE_OPEN = "bc_parachute_open";
    public static final ResourceLocation BC_PARACHUTE_OPEN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BC_PARACHUTE_OPEN);
    public static SoundEvent BC_PARACHUTE_OPEN_EVENT = SoundEvent.createVariableRangeEvent(BC_PARACHUTE_OPEN_ID);


    public static final String ZOMBIE_CHARGE = "zombie_charge";
    public static final ResourceLocation ZOMBIE_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ZOMBIE_CHARGE);
    public static SoundEvent ZOMBIE_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(ZOMBIE_CHARGE_ID);

    public static final String GOAT_CHARGE = "goat_charge";
    public static final ResourceLocation GOAT_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOAT_CHARGE);
    public static SoundEvent GOAT_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(GOAT_CHARGE_ID);

    public static final String GOAT_DASH = "goat_dash";
    public static final ResourceLocation GOAT_DASH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOAT_DASH);
    public static SoundEvent GOAT_DASH_EVENT = SoundEvent.createVariableRangeEvent(GOAT_DASH_ID);

    public static final String ACHTUNG_BURST = "achtung_burst";
    public static final ResourceLocation ACHTUNG_BURST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ACHTUNG_BURST);
    public static SoundEvent ACHTUNG_BURST_EVENT = SoundEvent.createVariableRangeEvent(ACHTUNG_BURST_ID);


    public static final String RIPPER_EYES_CHARGE = "ripper_eyes_charge";
    public static final ResourceLocation RIPPER_EYES_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RIPPER_EYES_CHARGE);
    public static SoundEvent RIPPER_EYES_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(RIPPER_EYES_CHARGE_ID);
    public static final String RIPPER_EYES_SHORT = "ripper_eyes_short";
    public static final ResourceLocation RIPPER_EYES_SHORT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RIPPER_EYES_SHORT);
    public static SoundEvent RIPPER_EYES_SHORT_EVENT = SoundEvent.createVariableRangeEvent(RIPPER_EYES_SHORT_ID);
    public static final String RIPPER_EYES_BEAM = "ripper_eyes_beam";
    public static final ResourceLocation RIPPER_EYES_BEAM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RIPPER_EYES_BEAM);
    public static SoundEvent RIPPER_EYES_BEAM_EVENT = SoundEvent.createVariableRangeEvent(RIPPER_EYES_BEAM_ID);


    public static final String SUMMON_DIVER_DOWN = "summon_diver_down";
    public static final ResourceLocation SUMMON_DIVER_DOWN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_DIVER_DOWN);
    public static SoundEvent SUMMON_DIVER_DOWN_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_DIVER_DOWN_ID);
    public static final String DIVER_DOWN_HIT = "diver_down_hit";
    public static final ResourceLocation DIVER_DOWN_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_HIT);
    public static SoundEvent DIVER_DOWN_HIT_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_HIT_ID);
    public static final String DIVER_DOWN_HIT_HEAVY = "diver_down_hit_heavy";
    public static final ResourceLocation DIVER_DOWN_HIT_HEAVY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_HIT_HEAVY);
    public static SoundEvent DIVER_DOWN_HIT_HEAVY_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_HIT_HEAVY_ID);
    public static final String DIVER_DOWN_UI_SELECT = "diver_down_ui_select";
    public static final ResourceLocation DIVER_DOWN_UI_SELECT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_UI_SELECT);
    public static SoundEvent DIVER_DOWN_UI_SELECT_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_UI_SELECT_ID);
    public static final String DIVER_DOWN_CHARGE = "diver_down_charge";
    public static final ResourceLocation DIVER_DOWN_CHARGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_CHARGE);
    public static SoundEvent DIVER_DOWN_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_CHARGE_ID);
    public static final String DIVER_DOWN_DIVE = "diver_down_dive";
    public static final ResourceLocation DIVER_DOWN_DIVE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_DIVE);
    public static SoundEvent DIVER_DOWN_DIVE_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_DIVE_ID);
    public static final String DIVER_DOWN_DIVE2 = "diver_down_dive2";
    public static final ResourceLocation DIVER_DOWN_DIVE2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_DIVE2);
    public static SoundEvent DIVER_DOWN_DIVE2_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_DIVE2_ID);
    public static final String DIVER_DOWN_BARRAGE = "diver_down_barrage";
    public static final ResourceLocation DIVER_DOWN_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID + ":" + DIVER_DOWN_BARRAGE);
    public static SoundEvent DIVER_DOWN_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_BARRAGE_ID);
    public static final String DIVER_DOWN_GROUND_BARRAGE = "diver_down_ground_barrage";
    public static final ResourceLocation DIVER_DOWN_GROUND_BARRAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_GROUND_BARRAGE);
    public static SoundEvent DIVER_DOWN_GROUND_BARRAGE_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_GROUND_BARRAGE_ID);
    public static final String DIVER_DOWN_GROUND_DIVE = "diver_down_ground_dive";
    public static final ResourceLocation DIVER_DOWN_GROUND_DIVE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_GROUND_DIVE);
    public static SoundEvent DIVER_DOWN_GROUND_DIVE_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_GROUND_DIVE_ID);
    public static final String DIVER_DOWN_BUBBLING = "diver_down_bubbling";
    public static final ResourceLocation DIVER_DOWN_BUBBLING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_BUBBLING);
    public static SoundEvent DIVER_DOWN_BUBBLING_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_BUBBLING_ID);
    public static final String DIVER_DOWN_ZIP = "diver_down_zip";
    public static final ResourceLocation DIVER_DOWN_ZIP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_ZIP);
    public static SoundEvent DIVER_DOWN_ZIP_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_ZIP_ID);
    public static final String DIVER_DOWN_TRANSFER = "diver_down_transfer";
    public static final ResourceLocation DIVER_DOWN_TRANSFER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_TRANSFER);
    public static SoundEvent DIVER_DOWN_TRANSFER_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_TRANSFER_ID);
    public static final String DIVER_DOWN_SPRING = "diver_down_spring";
    public static final ResourceLocation DIVER_DOWN_SPRING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_SPRING);
    public static SoundEvent DIVER_DOWN_SPRING_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_SPRING_ID);
    public static final String DIVER_DOWN_RIBCAGE = "diver_down_ribcage";
    public static final ResourceLocation DIVER_DOWN_RIBCAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_RIBCAGE);
    public static SoundEvent DIVER_DOWN_RIBCAGE_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_RIBCAGE_ID);
    public static final String DIVER_DOWN_BOMB = "diver_down_bomb";
    public static final ResourceLocation DIVER_DOWN_BOMB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIVER_DOWN_BOMB);
    public static SoundEvent DIVER_DOWN_BOMB_EVENT = SoundEvent.createVariableRangeEvent(DIVER_DOWN_BOMB_ID);
    public static final String ANASUI_VISAGE_EQUIP = "anasui_visage_equip";
    public static final ResourceLocation ANASUI_VISAGE_EQUIP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_VISAGE_EQUIP);
    public static SoundEvent ANASUI_VISAGE_EQUIP_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_VISAGE_EQUIP_ID);
    public static final String ANASUI_HURT_1 = "anasui_hurt_1";
    public static final ResourceLocation ANASUI_HURT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_HURT_1);
    public static SoundEvent ANASUI_HURT_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_HURT_1_ID);
    public static final String ANASUI_HURT_2 = "anasui_hurt_2";
    public static final ResourceLocation ANASUI_HURT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_HURT_2);
    public static SoundEvent ANASUI_HURT_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_HURT_2_ID);
    public static final String ANASUI_HURT_3 = "anasui_hurt_3";
    public static final ResourceLocation ANASUI_HURT_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_HURT_3);
    public static SoundEvent ANASUI_HURT_3_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_HURT_3_ID);
    public static final String ANASUI_STAND_SUMMON_1 = "anasui_stand_summon_1";
    public static final ResourceLocation ANASUI_STAND_SUMMON_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_STAND_SUMMON_1);
    public static SoundEvent ANASUI_STAND_SUMMON_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_STAND_SUMMON_1_ID);
    public static final String ANASUI_STAND_SUMMON_2 = "anasui_stand_summon_2";
    public static final ResourceLocation ANASUI_STAND_SUMMON_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_STAND_SUMMON_2);
    public static SoundEvent ANASUI_STAND_SUMMON_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_STAND_SUMMON_2_ID);
    public static final String ANASUI_KILL_1 = "anasui_kill_1";
    public static final ResourceLocation ANASUI_KILL_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_KILL_1);
    public static SoundEvent ANASUI_KILL_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_KILL_1_ID);
    public static final String ANASUI_KILL_2 = "anasui_kill_2";
    public static final ResourceLocation ANASUI_KILL_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_KILL_2);
    public static SoundEvent ANASUI_KILL_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_KILL_2_ID);
    public static final String ANASUI_KILL_3 = "anasui_kill_3";
    public static final ResourceLocation ANASUI_KILL_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_KILL_3);
    public static SoundEvent ANASUI_KILL_3_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_KILL_3_ID);
    public static final String ANASUI_KILL_4 = "anasui_kill_4";
    public static final ResourceLocation ANASUI_KILL_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_KILL_4);
    public static SoundEvent ANASUI_KILL_4_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_KILL_4_ID);
    public static final String ANASUI_KILL_5 = "anasui_kill_5";
    public static final ResourceLocation ANASUI_KILL_5_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_KILL_5);
    public static SoundEvent ANASUI_KILL_5_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_KILL_5_ID);
    public static final String ANASUI_KILL_6 = "anasui_kill_6";
    public static final ResourceLocation ANASUI_KILL_6_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_KILL_6);
    public static SoundEvent ANASUI_KILL_6_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_KILL_6_ID);
    public static final String ANASUI_IDLE_1 = "anasui_idle_1";
    public static final ResourceLocation ANASUI_IDLE_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_IDLE_1);
    public static SoundEvent ANASUI_IDLE_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_IDLE_1_ID);
    public static final String ANASUI_IDLE_2 = "anasui_idle_2";
    public static final ResourceLocation ANASUI_IDLE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_IDLE_2);
    public static SoundEvent ANASUI_IDLE_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_IDLE_2_ID);
    public static final String ANASUI_IDLE_3 = "anasui_idle_3";
    public static final ResourceLocation ANASUI_IDLE_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_IDLE_3);
    public static SoundEvent ANASUI_IDLE_3_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_IDLE_3_ID);
    public static final String ANASUI_IDLE_4 = "anasui_idle_4";
    public static final ResourceLocation ANASUI_IDLE_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_IDLE_4);
    public static SoundEvent ANASUI_IDLE_4_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_IDLE_4_ID);
    public static final String ANASUI_IDLE_5 = "anasui_idle_5";
    public static final ResourceLocation ANASUI_IDLE_5_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_IDLE_5);
    public static SoundEvent ANASUI_IDLE_5_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_IDLE_5_ID);
    public static final String ANASUI_IDLE_6 = "anasui_idle_6";
    public static final ResourceLocation ANASUI_IDLE_6_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_IDLE_6);
    public static SoundEvent ANASUI_IDLE_6_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_IDLE_6_ID);
    public static final String ANASUI_IDLE_7 = "anasui_idle_7";
    public static final ResourceLocation ANASUI_IDLE_7_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_IDLE_7);
    public static SoundEvent ANASUI_IDLE_7_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_IDLE_7_ID);
    public static final String ANASUI_DEATH_1 = "anasui_death_1";
    public static final ResourceLocation ANASUI_DEATH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_DEATH_1);
    public static SoundEvent ANASUI_DEATH_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_DEATH_1_ID);
    public static final String ANASUI_DEATH_2 = "anasui_death_2";
    public static final ResourceLocation ANASUI_DEATH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_DEATH_2);
    public static SoundEvent ANASUI_DEATH_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_DEATH_2_ID);
    public static final String ANASUI_PHASE_PUNCH = "anasui_phase_punch";
    public static final ResourceLocation ANASUI_PHASE_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_PHASE_PUNCH);
    public static SoundEvent ANASUI_PHASE_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_PHASE_PUNCH_ID);
    public static final String ANASUI_ZIP_1 = "anasui_zip_1";
    public static final ResourceLocation ANASUI_ZIP_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_ZIP_1);
    public static SoundEvent ANASUI_ZIP_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_ZIP_1_ID);
    public static final String ANASUI_ZIP_2 = "anasui_zip_2";
    public static final ResourceLocation ANASUI_ZIP_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_ZIP_2);
    public static SoundEvent ANASUI_ZIP_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_ZIP_2_ID);
    public static final String ANASUI_ZIP_3 = "anasui_zip_3";
    public static final ResourceLocation ANASUI_ZIP_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_ZIP_3);
    public static SoundEvent ANASUI_ZIP_3_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_ZIP_3_ID);
    public static final String ANASUI_SUBMERGE = "anasui_submerge";
    public static final ResourceLocation ANASUI_SUBMERGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_SUBMERGE);
    public static SoundEvent ANASUI_SUBMERGE_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_SUBMERGE_ID);
    public static final String ANASUI_TRAP_TRIGGER_1 = "anasui_trap_trigger_1";
    public static final ResourceLocation ANASUI_TRAP_TRIGGER_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_TRAP_TRIGGER_1);
    public static SoundEvent ANASUI_TRAP_TRIGGER_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_TRAP_TRIGGER_1_ID);
    public static final String ANASUI_TRAP_TRIGGER_2 = "anasui_trap_trigger_2";
    public static final ResourceLocation ANASUI_TRAP_TRIGGER_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_TRAP_TRIGGER_2);
    public static SoundEvent ANASUI_TRAP_TRIGGER_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_TRAP_TRIGGER_2_ID);
    public static final String ANASUI_TRAP = "anasui_trap";
    public static final ResourceLocation ANASUI_TRAP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_TRAP);
    public static SoundEvent ANASUI_TRAP_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_TRAP_ID);
    public static final String ANASUI_GROUND_DIVE_1 = "anasui_ground_dive_1";
    public static final ResourceLocation ANASUI_GROUND_DIVE_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_GROUND_DIVE_1);
    public static SoundEvent ANASUI_GROUND_DIVE_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_GROUND_DIVE_1_ID);
    public static final String ANASUI_GROUND_DIVE_2 = "anasui_ground_dive_2";
    public static final ResourceLocation ANASUI_GROUND_DIVE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_GROUND_DIVE_2);
    public static SoundEvent ANASUI_GROUND_DIVE_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_GROUND_DIVE_2_ID);
    public static final String ANASUI_JOTARO_1 = "anasui_jotaro_1";
    public static final ResourceLocation ANASUI_JOTARO_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_JOTARO_1);
    public static SoundEvent ANASUI_JOTARO_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_JOTARO_1_ID);
    public static final String ANASUI_JOTARO_2 = "anasui_jotaro_2";
    public static final ResourceLocation ANASUI_JOTARO_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_JOTARO_2);
    public static SoundEvent ANASUI_JOTARO_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_JOTARO_2_ID);
    public static final String ANASUI_PUCCI_1 = "anasui_pucci_1";
    public static final ResourceLocation ANASUI_PUCCI_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_PUCCI_1);
    public static SoundEvent ANASUI_PUCCI_1_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_PUCCI_1_ID);
    public static final String ANASUI_PUCCI_2 = "anasui_pucci_2";
    public static final ResourceLocation ANASUI_PUCCI_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ANASUI_PUCCI_2);
    public static SoundEvent ANASUI_PUCCI_2_EVENT = SoundEvent.createVariableRangeEvent(ANASUI_PUCCI_2_ID);

    public static final String LYIN_EYES_SUMMON = "lyin_eyes_summon";
    public static final ResourceLocation LYIN_EYES_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LYIN_EYES_SUMMON);
    public static SoundEvent LYIN_EYES_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(LYIN_EYES_SUMMON_ID);
    public static final String VILLAGER_CALLED_OUT = "villager_called_out";
    public static final ResourceLocation VILLAGER_CALLED_OUT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VILLAGER_CALLED_OUT);
    public static SoundEvent VILLAGER_CALLED_OUT_EVENT = SoundEvent.createVariableRangeEvent(VILLAGER_CALLED_OUT_ID);
    public static final String LYIN_EYES_VISION = "lyin_eyes_vision";
    public static final ResourceLocation LYIN_EYES_VISION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LYIN_EYES_VISION);
    public static SoundEvent LYIN_EYES_VISION_EVENT = SoundEvent.createVariableRangeEvent(LYIN_EYES_VISION_ID);
    public static final String LYIN_EYES_GATHER = "lyin_eyes_gather";
    public static final ResourceLocation LYIN_EYES_GATHER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LYIN_EYES_GATHER);
    public static SoundEvent LYIN_EYES_GATHER_EVENT = SoundEvent.createVariableRangeEvent(LYIN_EYES_GATHER_ID);

    public static final String SUMMON_GOLD_EXPERIENCE = "ge_summon";
    public static final ResourceLocation SUMMON_GOLD_EXPERIENCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_GOLD_EXPERIENCE);
    public static SoundEvent SUMMON_GOLD_EXPERIENCE_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_GOLD_EXPERIENCE_ID);
    public static final String GOLD_EXPERIENCE_HIT = "ge_hit";
    public static final ResourceLocation GOLD_EXPERIENCE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_HIT);
    public static SoundEvent GOLD_EXPERIENCE_HIT_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_HIT_ID);
    public static final String GOLD_EXPERIENCE_LIFE_CREATION = "ge_life";
    public static final ResourceLocation GOLD_EXPERIENCE_LIFE_CREATION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_LIFE_CREATION);
    public static SoundEvent GOLD_EXPERIENCE_LIFE_CREATION_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_LIFE_CREATION_ID);
    public static final String GOLD_EXPERIENCE_LIFE_PUNCH_WINDUP = "ge_life_punch_windup";
    public static final ResourceLocation GOLD_EXPERIENCE_LIFE_PUNCH_WINDUP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_LIFE_PUNCH_WINDUP);
    public static SoundEvent GOLD_EXPERIENCE_LIFE_PUNCH_WINDUP_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_LIFE_PUNCH_WINDUP_ID);
    public static final String GOLD_EXPERIENCE_LIFE_PUNCH = "ge_life_punch";
    public static final ResourceLocation GOLD_EXPERIENCE_LIFE_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_LIFE_PUNCH);
    public static SoundEvent GOLD_EXPERIENCE_LIFE_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_LIFE_PUNCH_ID);
    public static final String GOLD_EXPERIENCE_MUDA_RUSH = "ge_muda_rush";
    public static final ResourceLocation GOLD_EXPERIENCE_MUDA_RUSH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_MUDA_RUSH);
    public static SoundEvent GOLD_EXPERIENCE_MUDA_RUSH_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_MUDA_RUSH_ID);
    public static final String GOLD_EXPERIENCE_MUDA = "ge_muda";
    public static final ResourceLocation GOLD_EXPERIENCE_MUDA_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_MUDA);
    public static SoundEvent GOLD_EXPERIENCE_MUDA_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_MUDA_ID);
    public static final String GOLD_EXPERIENCE_DNA_GROW = "ge_dna_grow";
    public static final ResourceLocation GOLD_EXPERIENCE_DNA_GROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_DNA_GROW);
    public static SoundEvent GOLD_EXPERIENCE_DNA_GROW_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_DNA_GROW_ID);
    public static final String GOLD_EXPERIENCE_MENU = "ge_menu";
    public static final ResourceLocation GOLD_EXPERIENCE_MENU_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_MENU);
    public static SoundEvent GOLD_EXPERIENCE_MENU_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_MENU_ID);
    public static final String GOLD_EXPERIENCE_SPIKES = "ge_spikes";
    public static final ResourceLocation GOLD_EXPERIENCE_SPIKES_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_SPIKES);
    public static SoundEvent GOLD_EXPERIENCE_SPIKES_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_SPIKES_ID);
    public static final String GOLD_EXPERIENCE_TREE = "ge_tree";
    public static final ResourceLocation GOLD_EXPERIENCE_TREE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_TREE);
    public static SoundEvent GOLD_EXPERIENCE_TREE_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_TREE_ID);
    public static final String GOLD_EXPERIENCE_VINE = "ge_vine";
    public static final ResourceLocation GOLD_EXPERIENCE_VINE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_VINE);
    public static SoundEvent GOLD_EXPERIENCE_VINE_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_VINE_ID);
    public static final String RETURN_TO_ZERO = "return_to_zero";
    public static final ResourceLocation RETURN_TO_ZERO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RETURN_TO_ZERO);
    public static SoundEvent RETURN_TO_ZERO_EVENT = SoundEvent.createVariableRangeEvent(RETURN_TO_ZERO_ID);
    public static final String RETURN_TO_ZERO_REWIND = "return_to_zero_rewind";
    public static final ResourceLocation RETURN_TO_ZERO_REWIND_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RETURN_TO_ZERO_REWIND);
    public static SoundEvent RETURN_TO_ZERO_REWIND_EVENT = SoundEvent.createVariableRangeEvent(RETURN_TO_ZERO_REWIND_ID);
    public static final String GER_BARRAGE_HIT = "ger_barrage";
    public static final ResourceLocation GER_BARRAGE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GER_BARRAGE_HIT);
    public static SoundEvent GER_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(GER_BARRAGE_HIT_ID);
    public static final String GER_BARRAGE_WINDUP = "ger_barrage_windup";
    public static final ResourceLocation GER_BARRAGE_WINDUP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GER_BARRAGE_WINDUP);
    public static SoundEvent GER_BARRAGE_WINDUP_EVENT = SoundEvent.createVariableRangeEvent(GER_BARRAGE_WINDUP_ID);
    public static final String GER_MUDA_RUSH = "requiem_muda";
    public static final ResourceLocation GER_MUDA_RUSH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GER_MUDA_RUSH);
    public static SoundEvent GER_MUDA_RUSH_EVENT = SoundEvent.createVariableRangeEvent(GER_MUDA_RUSH_ID);
    public static final String GOLD_EXPERIENCE_PS2_RUSH = "ge_ps2_muda_rush";
    public static final ResourceLocation GOLD_EXPERIENCE_PS2_RUSH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_PS2_RUSH);
    public static SoundEvent GOLD_EXPERIENCE_PS2_RUSH_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_PS2_RUSH_ID);
    public static final String GOLD_EXPERIENCE_PS2 = "ge_ps2_muda";
    public static final ResourceLocation GOLD_EXPERIENCE_PS2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GOLD_EXPERIENCE_PS2);
    public static SoundEvent GOLD_EXPERIENCE_PS2_EVENT = SoundEvent.createVariableRangeEvent(GOLD_EXPERIENCE_PS2_ID);
    public static final String RTZ_SHORT = "rtz_short";
    public static final ResourceLocation RTZ_SHORT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+RTZ_SHORT);
    public static SoundEvent RTZ_SHORT_EVENT = SoundEvent.createVariableRangeEvent(RTZ_SHORT_ID);
    public static final String GE_REQUIEM_ARROW = "ge_requiem_obtain";
    public static final ResourceLocation GE_REQUIEM_ARROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GE_REQUIEM_ARROW);
    public static SoundEvent GE_REQUIEM_ARROW_EVENT = SoundEvent.createVariableRangeEvent(GE_REQUIEM_ARROW_ID);
    public static final String GER_BLOCK_GRAB = "ger_block_grab";
    public static final ResourceLocation GER_BLOCK_GRAB_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GER_BLOCK_GRAB);
    public static SoundEvent GER_BLOCK_GRAB_EVENT = SoundEvent.createVariableRangeEvent(GER_BLOCK_GRAB_ID);
    public static final String GER_BLOCK_THROW = "ger_block_throw";
    public static final ResourceLocation GER_BLOCK_THROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GER_BLOCK_THROW);
    public static SoundEvent GER_BLOCK_THROW_EVENT = SoundEvent.createVariableRangeEvent(GER_BLOCK_THROW_ID);

    public static final String GIORNO_IDLE = "giorno_idle";
    public static final ResourceLocation GIORNO_IDLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GIORNO_IDLE);
    public static SoundEvent GIORNO_IDLE_EVENT = SoundEvent.createVariableRangeEvent(GIORNO_IDLE_ID);
    public static final String GIORNO_KILL = "giorno_kill";
    public static final ResourceLocation GIORNO_KILL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GIORNO_KILL);
    public static SoundEvent GIORNO_KILL_EVENT = SoundEvent.createVariableRangeEvent(GIORNO_KILL_ID);
    public static final String GIORNO_DEATH = "giorno_death";
    public static final ResourceLocation GIORNO_DEATH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GIORNO_DEATH);
    public static SoundEvent GIORNO_DEATH_EVENT = SoundEvent.createVariableRangeEvent(GIORNO_DEATH_ID);
    public static final String GIORNO_HURT = "giorno_hurt";
    public static final ResourceLocation GIORNO_HURT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GIORNO_HURT);
    public static SoundEvent GIORNO_HURT_EVENT = SoundEvent.createVariableRangeEvent(GIORNO_HURT_ID);
    public static final String GIORNO_SUMMON = "giorno_summon";
    public static final ResourceLocation GIORNO_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GIORNO_SUMMON);
    public static SoundEvent GIORNO_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(GIORNO_SUMMON_ID);
    public static final String GIORNO_LIFE = "giorno_life";
    public static final ResourceLocation GIORNO_LIFE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GIORNO_LIFE);
    public static SoundEvent GIORNO_LIFE_EVENT = SoundEvent.createVariableRangeEvent(GIORNO_LIFE_ID);
    public static final String GIORNO_DIAVOLO = "giorno_diavolo";
    public static final ResourceLocation GIORNO_DIAVOLO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+GIORNO_DIAVOLO);
    public static SoundEvent GIORNO_DIAVOLO_EVENT = SoundEvent.createVariableRangeEvent(GIORNO_DIAVOLO_ID);

    public static final String SPIN_ITEM_THROW = "spin_item_throw";
    public static final ResourceLocation SPIN_ITEM_THROW_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SPIN_ITEM_THROW);
    public static SoundEvent SPIN_ITEM_THROW_EVENT = SoundEvent.createVariableRangeEvent(SPIN_ITEM_THROW_ID);

    public static final String SUMMON_GREEN_DAY = "summon_green_day";
    public static final ResourceLocation SUMMON_GREEN_DAY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_GREEN_DAY);
    public static SoundEvent SUMMON_GREEN_DAY_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_GREEN_DAY_ID);

    public static final String GREEN_DAY_ARM_SPIN = "green_day_arm_spin";
    public static final ResourceLocation GREEN_DAY_ARM_SPIN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ GREEN_DAY_ARM_SPIN);
    public static SoundEvent GREEN_DAY_ARM_SPIN_EVENT = SoundEvent.createVariableRangeEvent(GREEN_DAY_ARM_SPIN_ID);

    public static final String GREEN_DAY_PUNCH = "green_day_punch";
    public static final ResourceLocation GREEN_DAY_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ GREEN_DAY_PUNCH);
    public static SoundEvent GREEN_DAY_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(GREEN_DAY_PUNCH_ID);

    public static final String GREEN_DAY_HEAVY_PUNCH = "green_day_heavy_punch";
    public static final ResourceLocation GREEN_DAY_HEAVY_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ GREEN_DAY_HEAVY_PUNCH);
    public static SoundEvent GREEN_DAY_HEAVY_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(GREEN_DAY_HEAVY_PUNCH_ID);

    public static final String GREEN_DAY_BARRAGE_HIT = "green_day_barrage_hit";
    public static final ResourceLocation GREEN_DAY_BARRAGE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ GREEN_DAY_BARRAGE_HIT);
    public static SoundEvent GREEN_DAY_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(GREEN_DAY_BARRAGE_HIT_ID);

    public static final String GREEN_DAY_SPLIT = "green_day_split";
    public static final ResourceLocation GREEN_DAY_SPLIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ GREEN_DAY_SPLIT);
    public static SoundEvent GREEN_DAY_SPLIT_EVENT = SoundEvent.createVariableRangeEvent(GREEN_DAY_SPLIT_ID);

    public static final String GREEN_DAY_MOLD_SPREAD = "green_day_mold_spread";
    public static final ResourceLocation GREEN_DAY_MOLD_SPREAD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ GREEN_DAY_MOLD_SPREAD);
    public static SoundEvent GREEN_DAY_MOLD_SPREAD_EVENT = SoundEvent.createVariableRangeEvent(GREEN_DAY_MOLD_SPREAD_ID);

    public static final String GREEN_DAY_STITCH = "green_day_stitch";
    public static final ResourceLocation GREEN_DAY_STITCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ GREEN_DAY_STITCH);
    public static SoundEvent GREEN_DAY_STITCH_EVENT = SoundEvent.createVariableRangeEvent(GREEN_DAY_STITCH_ID);

    public static final String SUMMON_KING_CRIMSON = "summon_king_crimson";
    public static final ResourceLocation SUMMON_KING_CRIMSON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ SUMMON_KING_CRIMSON);
    public static SoundEvent SUMMON_KING_CRIMSON_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_KING_CRIMSON_ID);

    public static final String EPITAPH_ACTIVATE = "epitaph_activate";
    public static final ResourceLocation EPITAPH_ACTIVATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ EPITAPH_ACTIVATE);
    public static SoundEvent EPITAPH_ACTIVATE_EVENT = SoundEvent.createVariableRangeEvent(EPITAPH_ACTIVATE_ID);

    public static final String EPITAPH_FADE = "epitaph_fade";
    public static final ResourceLocation EPITAPH_FADE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ EPITAPH_FADE);
    public static SoundEvent EPITAPH_FADE_EVENT = SoundEvent.createVariableRangeEvent(EPITAPH_FADE_ID);
    public static final String D4C_EXPLOSION = "d4c_explosion";
    public static final ResourceLocation D4C_EXPLOSION_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ D4C_EXPLOSION);
    public static SoundEvent D4C_EXPLOSION_EVENT = SoundEvent.createVariableRangeEvent(D4C_EXPLOSION_ID);


    public static final String D4C_PUNCH = "d4c_punch";
    public static final ResourceLocation D4C_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ D4C_PUNCH);
    public static SoundEvent D4C_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(D4C_PUNCH_ID);
    public static final String D4C_PUNCH_2 = "d4c_punch_2";
    public static final ResourceLocation D4C_PUNCH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ D4C_PUNCH_2);
    public static SoundEvent D4C_PUNCH_2_EVENT = SoundEvent.createVariableRangeEvent(D4C_PUNCH_2_ID);

    public static final String KING_CRIMSON_PUNCH = "king_crimson_punch";
    public static final ResourceLocation KING_CRIMSON_PUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KING_CRIMSON_PUNCH);
    public static SoundEvent KING_CRIMSON_PUNCH_EVENT = SoundEvent.createVariableRangeEvent(KING_CRIMSON_PUNCH_ID);
    public static final String KING_CRIMSON_IMPALE = "king_crimson_impale";
    public static final ResourceLocation KING_CRIMSON_IMPALE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KING_CRIMSON_IMPALE);
    public static SoundEvent KING_CRIMSON_IMPALE_EVENT = SoundEvent.createVariableRangeEvent(KING_CRIMSON_IMPALE_ID);

    public static final String KING_CRIMSON_PUNCH_2 = "king_crimson_punch_2";
    public static final ResourceLocation KING_CRIMSON_PUNCH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KING_CRIMSON_PUNCH_2);
    public static SoundEvent KING_CRIMSON_PUNCH_2_EVENT = SoundEvent.createVariableRangeEvent(KING_CRIMSON_PUNCH_2_ID);
    public static final String KING_CRIMSON_PUNCH_3 = "king_crimson_punch_3";
    public static final ResourceLocation KING_CRIMSON_PUNCH_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KING_CRIMSON_PUNCH_3);
    public static SoundEvent KING_CRIMSON_PUNCH_3_EVENT = SoundEvent.createVariableRangeEvent(KING_CRIMSON_PUNCH_3_ID);
    public static final String KING_CRIMSON_PUNCH_4 = "king_crimson_punch_4";
    public static final ResourceLocation KING_CRIMSON_PUNCH_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KING_CRIMSON_PUNCH_4);
    public static SoundEvent KING_CRIMSON_PUNCH_4_EVENT = SoundEvent.createVariableRangeEvent(KING_CRIMSON_PUNCH_4_ID);
    public static final String KING_CRIMSON_PUNCH_5 = "king_crimson_punch_5";
    public static final ResourceLocation KING_CRIMSON_PUNCH_5_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KING_CRIMSON_PUNCH_5);
    public static SoundEvent KING_CRIMSON_PUNCH_5_EVENT = SoundEvent.createVariableRangeEvent(KING_CRIMSON_PUNCH_5_ID);

    public static final String KING_CRIMSON_BARRAGE_HIT = "king_crimson_barrage_hit";
    public static final ResourceLocation KING_CRIMSON_BARRAGE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ KING_CRIMSON_BARRAGE_HIT);
    public static SoundEvent KING_CRIMSON_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(KING_CRIMSON_BARRAGE_HIT_ID);

    public static final String DIAVOLO_IDLE = "diavolo_idle";
    public static final ResourceLocation DIAVOLO_IDLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_IDLE);
    public static SoundEvent DIAVOLO_IDLE_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_IDLE_ID);
    public static final String DIAVOLO_KILL = "diavolo_kill";
    public static final ResourceLocation DIAVOLO_KILL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_KILL);
    public static SoundEvent DIAVOLO_KILL_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_KILL_ID);
    public static final String DIAVOLO_HURT = "diavolo_hurt";
    public static final ResourceLocation DIAVOLO_HURT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_HURT);
    public static SoundEvent DIAVOLO_HURT_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_HURT_ID);
    public static final String DIAVOLO_DEATH = "diavolo_death";
    public static final ResourceLocation DIAVOLO_DEATH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_DEATH);
    public static SoundEvent DIAVOLO_DEATH_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_DEATH_ID);
    public static final String DIAVOLO_SUMMON = "diavolo_summon";
    public static final ResourceLocation DIAVOLO_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_SUMMON);
    public static SoundEvent DIAVOLO_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_SUMMON_ID);
    public static final String DIAVOLO_GIORNO = "diavolo_giorno";
    public static final ResourceLocation DIAVOLO_GIORNO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_GIORNO);
    public static SoundEvent DIAVOLO_GIORNO_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_GIORNO_ID);
    public static final String DIAVOLO_EPITAPH = "diavolo_epitaph";
    public static final ResourceLocation DIAVOLO_EPITAPH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_EPITAPH);
    public static SoundEvent DIAVOLO_EPITAPH_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_EPITAPH_ID);
    public static final String DIAVOLO_TIME_ERASE = "diavolo_time_erase";
    public static final ResourceLocation DIAVOLO_TIME_ERASE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ DIAVOLO_TIME_ERASE);
    public static SoundEvent DIAVOLO_TIME_ERASE_EVENT = SoundEvent.createVariableRangeEvent(DIAVOLO_TIME_ERASE_ID);

    public static final String EXTEND_SPIKES = "extend_spikes";
    public static final ResourceLocation EXTEND_SPIKES_ID = new ResourceLocation(Roundabout.MOD_ID+":"+EXTEND_SPIKES);
    public static SoundEvent EXTEND_SPIKES_EVENT = SoundEvent.createVariableRangeEvent(EXTEND_SPIKES_ID);
    public static final String WALL_LATCH = "wall_latch";
    public static final ResourceLocation WALL_LATCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+WALL_LATCH);
    public static SoundEvent WALL_LATCH_EVENT = SoundEvent.createVariableRangeEvent(WALL_LATCH_ID);


    public static final String STONE_MASK_ACTIVATE = "stone_mask_activate";
    public static final ResourceLocation STONE_MASK_ACTIVATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STONE_MASK_ACTIVATE);
    public static SoundEvent STONE_MASK_ACTIVATE_EVENT = SoundEvent.createVariableRangeEvent(STONE_MASK_ACTIVATE_ID);


    public static final String SUMMON_WALKING = "summon_walking";
    public static final ResourceLocation SUMMON_WALKING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_WALKING);
    public static SoundEvent SUMMON_WALKING_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_WALKING_ID);

    public static final String HEEL_RAISE = "heel_raise";
    public static final ResourceLocation HEEL_RAISE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEEL_RAISE);
    public static SoundEvent HEEL_RAISE_EVENT = SoundEvent.createVariableRangeEvent(HEEL_RAISE_ID);
    public static final String HEEL_STOMP = "heel_stomp";
    public static final ResourceLocation HEEL_STOMP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEEL_STOMP);
    public static SoundEvent HEEL_STOMP_EVENT = SoundEvent.createVariableRangeEvent(HEEL_STOMP_ID);

    public static final String SUMMON_PEARL_JAM = "summon_pearl_jam";
    public static final ResourceLocation SUMMON_PEARL_JAM_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUMMON_PEARL_JAM);
    public static SoundEvent SUMMON_PEARL_JAM_EVENT = SoundEvent.createVariableRangeEvent(SUMMON_PEARL_JAM_ID);
    public static final String PEARL_JAM_PALM_READ = "pearl_jam_palm_read";
    public static final ResourceLocation PEARL_JAM_PALM_READ_ID = new ResourceLocation(Roundabout.MOD_ID+":"+PEARL_JAM_PALM_READ);
    public static SoundEvent PEARL_JAM_PALM_READ_EVENT = SoundEvent.createVariableRangeEvent(PEARL_JAM_PALM_READ_ID);

    public static final String SPIKE_HIT = "spike_hit";
    public static final ResourceLocation SPIKE_HIT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SPIKE_HIT);
    public static SoundEvent SPIKE_HIT_EVENT = SoundEvent.createVariableRangeEvent(SPIKE_HIT_ID);
    public static final String SPIKE_MISS = "spike_miss";
    public static final ResourceLocation SPIKE_MISS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SPIKE_MISS);
    public static SoundEvent SPIKE_MISS_EVENT = SoundEvent.createVariableRangeEvent(SPIKE_MISS_ID);

    public static final String VAMPIRE_DRAIN = "vampire_drain";
    public static final ResourceLocation VAMPIRE_DRAIN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_DRAIN);
    public static SoundEvent VAMPIRE_DRAIN_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_DRAIN_ID);

    public static final String VAMPIRE_CRUMBLE = "vampire_crumble";
    public static final ResourceLocation VAMPIRE_CRUMBLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_CRUMBLE);
    public static SoundEvent VAMPIRE_CRUMBLE_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_CRUMBLE_ID);

    public static final String VAMPIRE_WALL_GRIP = "vampire_wall_grip";
    public static final ResourceLocation VAMPIRE_WALL_GRIP_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_WALL_GRIP);
    public static SoundEvent VAMPIRE_WALL_GRIP_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_WALL_GRIP_ID);

    //eraweB
    public static final String VAMPIRE_MESSAGE = "vampire_message";
    public static final ResourceLocation VAMPIRE_MESSAGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_MESSAGE);
    public static SoundEvent VAMPIRE_MESSAGE_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_MESSAGE_ID);



    public static final String HEARTBEAT = "heartbeat";
    public static final ResourceLocation HEARTBEAT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEARTBEAT);
    public static SoundEvent HEARTBEAT_EVENT = SoundEvent.createVariableRangeEvent(HEARTBEAT_ID);
    public static final String HEARTBEAT2= "heartbeat2";
    public static final ResourceLocation HEARTBEAT2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEARTBEAT2);
    public static SoundEvent HEARTBEAT2_EVENT = SoundEvent.createVariableRangeEvent(HEARTBEAT2_ID);
    public static final String HEARTBEAT3 = "heartbeat3";
    public static final ResourceLocation HEARTBEAT3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HEARTBEAT3);
    public static SoundEvent HEARTBEAT3_EVENT = SoundEvent.createVariableRangeEvent(HEARTBEAT3_ID);



    public static final String DIO_HOHO = "dio_hoho";
    public static final ResourceLocation DIO_HOHO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_HOHO);
    public static SoundEvent DIO_HOHO_EVENT = SoundEvent.createVariableRangeEvent(DIO_HOHO_ID);

    public static final String DIO_DEATH = "dio_death";
    public static final ResourceLocation DIO_DEATH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_DEATH);
    public static SoundEvent DIO_DEATH_EVENT = SoundEvent.createVariableRangeEvent(DIO_DEATH_ID);
    public static final String DIO_HOHO_2 = "dio_hoho_2";
    public static final ResourceLocation DIO_HOHO_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_HOHO_2);
    public static SoundEvent DIO_HOHO_2_EVENT = SoundEvent.createVariableRangeEvent(DIO_HOHO_2_ID);

    public static final String DIO_DEATH_2 = "dio_death_2";
    public static final ResourceLocation DIO_DEATH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_DEATH_2);
    public static SoundEvent DIO_DEATH_2_EVENT = SoundEvent.createVariableRangeEvent(DIO_DEATH_2_ID);

    public static final String DIO_SUBERASHI = "dio_suberashi";
    public static final ResourceLocation DIO_SUBERASHI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_SUBERASHI);
    public static SoundEvent DIO_SUBERASHI_EVENT = SoundEvent.createVariableRangeEvent(DIO_SUBERASHI_ID);

    public static final String DIO_LAUGH = "dio_laugh";
    public static final ResourceLocation DIO_LAUGH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_LAUGH);
    public static SoundEvent DIO_LAUGH_EVENT = SoundEvent.createVariableRangeEvent(DIO_LAUGH_ID);

    public static final String DIO_APPROACHING_ME = "dio_approaching_me";
    public static final ResourceLocation DIO_APPROACHING_ME_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_APPROACHING_ME);
    public static SoundEvent DIO_APPROACHING_ME_EVENT = SoundEvent.createVariableRangeEvent(DIO_APPROACHING_ME_ID);


    public static final String DIO_KUREI = "dio_kurei";
    public static final ResourceLocation DIO_KUREI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_KUREI);
    public static SoundEvent DIO_KUREI_EVENT = SoundEvent.createVariableRangeEvent(DIO_KUREI_ID);

    public static final String DIO_HURT_1 = "dio_hurt_1";
    public static final ResourceLocation DIO_HURT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_HURT_1);
    public static SoundEvent DIO_HURT_1_EVENT = SoundEvent.createVariableRangeEvent(DIO_HURT_1_ID);

    public static final String DIO_HURT_2 = "dio_hurt_2";
    public static final ResourceLocation DIO_HURT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_HURT_2);
    public static SoundEvent DIO_HURT_2_EVENT = SoundEvent.createVariableRangeEvent(DIO_HURT_2_ID);

    public static final String DIO_HURT_3 = "dio_hurt_3";
    public static final ResourceLocation DIO_HURT_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_HURT_3);
    public static SoundEvent DIO_HURT_3_EVENT = SoundEvent.createVariableRangeEvent(DIO_HURT_3_ID);

    public static final String DIO_HURT_4 = "dio_hurt_4";
    public static final ResourceLocation DIO_HURT_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_HURT_4);
    public static SoundEvent DIO_HURT_4_EVENT = SoundEvent.createVariableRangeEvent(DIO_HURT_4_ID);


    public static final String DIO_WRY = "dio_wry";
    public static final ResourceLocation DIO_WRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_WRY);
    public static SoundEvent DIO_WRY_EVENT = SoundEvent.createVariableRangeEvent(DIO_WRY_ID);

    public static final String DIO_SHINE = "dio_shine";
    public static final ResourceLocation DIO_SHINE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_SHINE);
    public static SoundEvent DIO_SHINE_EVENT = SoundEvent.createVariableRangeEvent(DIO_SHINE_ID);
    public static final String DIO_CHECKMATE = "dio_checkmate";
    public static final ResourceLocation DIO_CHECKMATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_CHECKMATE);
    public static SoundEvent DIO_CHECKMATE_EVENT = SoundEvent.createVariableRangeEvent(DIO_CHECKMATE_ID);
    public static final String DIO_NANI = "dio_nani";
    public static final ResourceLocation DIO_NANI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_NANI);
    public static SoundEvent DIO_NANI_EVENT = SoundEvent.createVariableRangeEvent(DIO_NANI_ID);
    public static final String DIO_KONO_DIO = "dio_kono_dio";
    public static final ResourceLocation DIO_KONO_DIO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_KONO_DIO);
    public static SoundEvent DIO_KONO_DIO_EVENT = SoundEvent.createVariableRangeEvent(DIO_KONO_DIO_ID);
    public static final String DIO_NO_WAY = "dio_no_way";
    public static final ResourceLocation DIO_NO_WAY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_NO_WAY);
    public static SoundEvent DIO_NO_WAY_EVENT = SoundEvent.createVariableRangeEvent(DIO_NO_WAY_ID);
    public static final String DIO_ATTACK = "dio_attack";
    public static final ResourceLocation DIO_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_ATTACK);
    public static SoundEvent DIO_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(DIO_ATTACK_ID);
    public static final String DIO_ATTACK_2 = "dio_attack_2";
    public static final ResourceLocation DIO_ATTACK_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_ATTACK_2);
    public static SoundEvent DIO_ATTACK_2_EVENT = SoundEvent.createVariableRangeEvent(DIO_ATTACK_2_ID);

    public static final String DIO_TAUNT = "dio_taunt";
    public static final ResourceLocation DIO_TAUNT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_TAUNT);
    public static SoundEvent DIO_TAUNT_EVENT = SoundEvent.createVariableRangeEvent(DIO_TAUNT_ID);
    public static final String DIO_THE_WORLD = "dio_the_world";
    public static final ResourceLocation DIO_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_THE_WORLD);
    public static SoundEvent DIO_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(DIO_THE_WORLD_ID);
    public static final String DIO_THE_WORLD_2 = "dio_the_world_2";
    public static final ResourceLocation DIO_THE_WORLD_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_THE_WORLD_2);
    public static SoundEvent DIO_THE_WORLD_2_EVENT = SoundEvent.createVariableRangeEvent(DIO_THE_WORLD_2_ID);
    public static final String DIO_THE_WORLD_3 = "dio_the_world_3";
    public static final ResourceLocation DIO_THE_WORLD_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_THE_WORLD_3);
    public static SoundEvent DIO_THE_WORLD_3_EVENT = SoundEvent.createVariableRangeEvent(DIO_THE_WORLD_3_ID);
    public static final String DIO_THE_WORLD_4 = "dio_the_world_4";
    public static final ResourceLocation DIO_THE_WORLD_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_THE_WORLD_4);
    public static SoundEvent DIO_THE_WORLD_4_EVENT = SoundEvent.createVariableRangeEvent(DIO_THE_WORLD_4_ID);
    public static final String DIO_JOTARO = "dio_jotaro";
    public static final ResourceLocation DIO_JOTARO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_JOTARO);
    public static SoundEvent DIO_JOTARO_EVENT = SoundEvent.createVariableRangeEvent(DIO_JOTARO_ID);
    public static final String DIO_JOTARO_2 = "dio_jotaro_2";
    public static final ResourceLocation DIO_JOTARO_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_JOTARO_2);
    public static SoundEvent DIO_JOTARO_2_EVENT = SoundEvent.createVariableRangeEvent(DIO_JOTARO_2_ID);
    public static final String DIO_INTERESTING = "dio_interesting";
    public static final ResourceLocation DIO_INTERESTING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIO_INTERESTING);
    public static SoundEvent DIO_INTERESTING_EVENT = SoundEvent.createVariableRangeEvent(DIO_INTERESTING_ID);


    public static final String DIEGO_HO = "diego_hoho";
    public static final ResourceLocation DIEGO_HO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_HO);
    public static SoundEvent DIEGO_HO_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_HO_ID);

    public static final String DIEGO_DEATH = "diego_death";
    public static final ResourceLocation DIEGO_DEATH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_DEATH);
    public static SoundEvent DIEGO_DEATH_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_DEATH_ID);
    public static final String DIEGO_HO_2 = "diego_hoho_2";
    public static final ResourceLocation DIEGO_HO_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_HO_2);
    public static SoundEvent DIEGO_HO_2_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_HO_2_ID);

    public static final String DIEGO_DEATH_2 = "diego_death_2";
    public static final ResourceLocation DIEGO_DEATH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_DEATH_2);
    public static SoundEvent DIEGO_DEATH_2_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_DEATH_2_ID);

    public static final String DIEGO_LAUGH = "diego_laugh";
    public static final ResourceLocation DIEGO_LAUGH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_LAUGH);
    public static SoundEvent DIEGO_LAUGH_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_LAUGH_ID);

    public static final String DIEGO_KUREI = "diego_kurei";
    public static final ResourceLocation DIEGO_KUREI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_KUREI);
    public static SoundEvent DIEGO_KUREI_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_KUREI_ID);

    public static final String DIEGO_HURT_1 = "diego_hurt_1";
    public static final ResourceLocation DIEGO_HURT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_HURT_1);
    public static SoundEvent DIEGO_HURT_1_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_HURT_1_ID);

    public static final String DIEGO_HURT_2 = "diego_hurt_2";
    public static final ResourceLocation DIEGO_HURT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_HURT_2);
    public static SoundEvent DIEGO_HURT_2_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_HURT_2_ID);

    public static final String DIEGO_HURT_3 = "diego_hurt_3";
    public static final ResourceLocation DIEGO_HURT_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_HURT_3);
    public static SoundEvent DIEGO_HURT_3_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_HURT_3_ID);

    public static final String DIEGO_HURT_4 = "diego_hurt_4";
    public static final ResourceLocation DIEGO_HURT_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_HURT_4);
    public static SoundEvent DIEGO_HURT_4_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_HURT_4_ID);


    public static final String DIEGO_WRY = "diego_wry";
    public static final ResourceLocation DIEGO_WRY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_WRY);
    public static SoundEvent DIEGO_WRY_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_WRY_ID);

    public static final String DIEGO_SHINE = "diego_shine";
    public static final ResourceLocation DIEGO_SHINE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_SHINE);
    public static SoundEvent DIEGO_SHINE_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_SHINE_ID);
    public static final String DIEGO_CHECKMATE = "diego_checkmate";
    public static final ResourceLocation DIEGO_CHECKMATE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_CHECKMATE);
    public static SoundEvent DIEGO_CHECKMATE_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_CHECKMATE_ID);
    public static final String DIEGO_NANI = "diego_nani";
    public static final ResourceLocation DIEGO_NANI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_NANI);
    public static SoundEvent DIEGO_NANI_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_NANI_ID);
    public static final String DIEGO_KONO_DIO = "diego_kono_diego";
    public static final ResourceLocation DIEGO_KONO_DIEGO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_KONO_DIO);
    public static SoundEvent DIEGO_KONO_DIEGO_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_KONO_DIEGO_ID);
    public static final String DIEGO_NO_WAY = "diego_no_way";
    public static final ResourceLocation DIEGO_NO_WAY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_NO_WAY);
    public static SoundEvent DIEGO_NO_WAY_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_NO_WAY_ID);
    public static final String DIEGO_ATTACK = "diego_attack";
    public static final ResourceLocation DIEGO_ATTACK_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_ATTACK);
    public static SoundEvent DIEGO_ATTACK_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_ATTACK_ID);
    public static final String DIEGO_ATTACK_2 = "diego_attack_2";
    public static final ResourceLocation DIEGO_ATTACK_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_ATTACK_2);
    public static SoundEvent DIEGO_ATTACK_2_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_ATTACK_2_ID);

    public static final String DIEGO_TAUNT = "diego_taunt";
    public static final ResourceLocation DIEGO_TAUNT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_TAUNT);
    public static SoundEvent DIEGO_TAUNT_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_TAUNT_ID);
    public static final String DIEGO_THE_WORLD = "diego_the_world";
    public static final ResourceLocation DIEGO_THE_WORLD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_THE_WORLD);
    public static SoundEvent DIEGO_THE_WORLD_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_THE_WORLD_ID);
    public static final String DIEGO_THE_WORLD_2 = "diego_the_world_2";
    public static final ResourceLocation DIEGO_THE_WORLD_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_THE_WORLD_2);
    public static SoundEvent DIEGO_THE_WORLD_2_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_THE_WORLD_2_ID);
    public static final String DIEGO_THE_WORLD_3 = "diego_the_world_3";
    public static final ResourceLocation DIEGO_THE_WORLD_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_THE_WORLD_3);
    public static SoundEvent DIEGO_THE_WORLD_3_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_THE_WORLD_3_ID);
    public static final String DIEGO_THE_WORLD_4 = "diego_the_world_4";
    public static final ResourceLocation DIEGO_THE_WORLD_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_THE_WORLD_4);
    public static SoundEvent DIEGO_THE_WORLD_4_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_THE_WORLD_4_ID);
   public static final String DIEGO_INTERESTING = "diego_interesting";
    public static final ResourceLocation DIEGO_INTERESTING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+DIEGO_INTERESTING);
    public static SoundEvent DIEGO_INTERESTING_EVENT = SoundEvent.createVariableRangeEvent(DIEGO_INTERESTING_ID);


    public static final String JOTARO_YARE_YARE = "jotaro_yare_yare";
    public static final ResourceLocation JOTARO_YARE_YARE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_YARE_YARE);
    public static SoundEvent JOTARO_YARE_YARE_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_YARE_YARE_ID);
    public static final String JOTARO_YARE_YARE_2 = "jotaro_yare_yare_2";
    public static final ResourceLocation JOTARO_YARE_YARE_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_YARE_YARE_2);
    public static SoundEvent JOTARO_YARE_YARE_2_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_YARE_YARE_2_ID);
    public static final String JOTARO_YARE_YARE_3 = "jotaro_yare_yare_3";
    public static final ResourceLocation JOTARO_YARE_YARE_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_YARE_YARE_3);
    public static SoundEvent JOTARO_YARE_YARE_3_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_YARE_YARE_3_ID);
    public static final String JOTARO_YARE_YARE_4 = "jotaro_yare_yare_4";
    public static final ResourceLocation JOTARO_YARE_YARE_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_YARE_YARE_4);
    public static SoundEvent JOTARO_YARE_YARE_4_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_YARE_YARE_4_ID);
    public static final String JOTARO_YARE_YARE_5 = "jotaro_yare_yare_5";
    public static final ResourceLocation JOTARO_YARE_YARE_5_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_YARE_YARE_5);
    public static SoundEvent JOTARO_YARE_YARE_5_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_YARE_YARE_5_ID);
    public static final String JOTARO_PISSED_OFF = "jotaro_pissed_off";
    public static final ResourceLocation JOTARO_PISSED_OFF_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_PISSED_OFF);
    public static SoundEvent JOTARO_PISSED_OFF_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_PISSED_OFF_ID);
    public static final String JOTARO_OI_OI = "jotaro_oi_oi";
    public static final ResourceLocation JOTARO_OI_OI_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_OI_OI);
    public static SoundEvent JOTARO_OI_OI_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_OI_OI_ID);
    public static final String JOTARO_GRUNT = "jotaro_grunt";
    public static final ResourceLocation JOTARO_GRUNT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_GRUNT);
    public static SoundEvent JOTARO_GRUNT_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_GRUNT_ID);
    public static final String JOTARO_JUDGEMENT = "jotaro_judgement";
    public static final ResourceLocation JOTARO_JUDGEMENT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_JUDGEMENT);
    public static SoundEvent JOTARO_JUDGEMENT_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_JUDGEMENT_ID);
    public static final String JOTARO_STAR_PLATINUM_1 = "jotaro_star_platinum_1";
    public static final ResourceLocation JOTARO_STAR_PLATINUM_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_STAR_PLATINUM_1);
    public static SoundEvent JOTARO_STAR_PLATINUM_1_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_STAR_PLATINUM_1_ID);
    public static final String JOTARO_STAR_PLATINUM_2 = "jotaro_star_platinum_2";
    public static final ResourceLocation JOTARO_STAR_PLATINUM_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_STAR_PLATINUM_2);
    public static SoundEvent JOTARO_STAR_PLATINUM_2_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_STAR_PLATINUM_2_ID);
    public static final String JOTARO_STAR_PLATINUM_3 = "jotaro_star_platinum_3";
    public static final ResourceLocation JOTARO_STAR_PLATINUM_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_STAR_PLATINUM_3);
    public static SoundEvent JOTARO_STAR_PLATINUM_3_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_STAR_PLATINUM_3_ID);
    public static final String JOTARO_STAR_PLATINUM_4 = "jotaro_star_platinum_4";
    public static final ResourceLocation JOTARO_STAR_PLATINUM_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_STAR_PLATINUM_4);
    public static SoundEvent JOTARO_STAR_PLATINUM_4_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_STAR_PLATINUM_4_ID);
    public static final String JOTARO_HURT_1 = "jotaro_hurt_1";
    public static final ResourceLocation JOTARO_HURT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_HURT_1);
    public static SoundEvent JOTARO_HURT_1_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_HURT_1_ID);
    public static final String JOTARO_HURT_2 = "jotaro_hurt_2";
    public static final ResourceLocation JOTARO_HURT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_HURT_2);
    public static SoundEvent JOTARO_HURT_2_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_HURT_2_ID);
    public static final String JOTARO_HURT_3 = "jotaro_hurt_3";
    public static final ResourceLocation JOTARO_HURT_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_HURT_3);
    public static SoundEvent JOTARO_HURT_3_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_HURT_3_ID);
    public static final String JOTARO_HURT_4 = "jotaro_hurt_4";
    public static final ResourceLocation JOTARO_HURT_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_HURT_4);
    public static SoundEvent JOTARO_HURT_4_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_HURT_4_ID);
    public static final String JOTARO_HURT_5 = "jotaro_hurt_5";
    public static final ResourceLocation JOTARO_HURT_5_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_HURT_5);
    public static SoundEvent JOTARO_HURT_5_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_HURT_5_ID);
    public static final String JOTARO_DEATH_1 = "jotaro_death_1";
    public static final ResourceLocation JOTARO_DEATH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_DEATH_1);
    public static SoundEvent JOTARO_DEATH_1_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_DEATH_1_ID);
    public static final String JOTARO_DEATH_2 = "jotaro_death_2";
    public static final ResourceLocation JOTARO_DEATH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_DEATH_2);
    public static SoundEvent JOTARO_DEATH_2_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_DEATH_2_ID);
    public static final String JOTARO_FINISHER = "jotaro_finisher";
    public static final ResourceLocation JOTARO_FINISHER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_FINISHER);
    public static SoundEvent JOTARO_FINISHER_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_FINISHER_ID);
    public static final String JOTARO_ATTACK_1 = "jotaro_attack_1";
    public static final ResourceLocation JOTARO_ATTACK_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_ATTACK_1);
    public static SoundEvent JOTARO_ATTACK_1_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_ATTACK_1_ID);
    public static final String JOTARO_ATTACK_2 = "jotaro_attack_2";
    public static final ResourceLocation JOTARO_ATTACK_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_ATTACK_2);
    public static SoundEvent JOTARO_ATTACK_2_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_ATTACK_2_ID);
    public static final String JOTARO_ATTACK_3 = "jotaro_attack_3";
    public static final ResourceLocation JOTARO_ATTACK_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_ATTACK_3);
    public static SoundEvent JOTARO_ATTACK_3_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_ATTACK_3_ID);
    public static final String JOTARO_YARO = "jotaro_yaro";
    public static final ResourceLocation JOTARO_YARO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_YARO);
    public static SoundEvent JOTARO_YARO_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_YARO_ID);
    public static final String JOTARO_YAMERO = "jotaro_yamero";
    public static final ResourceLocation JOTARO_YAMERO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_YAMERO);
    public static SoundEvent JOTARO_YAMERO_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_YAMERO_ID);
    public static final String JOTARO_DIO = "jotaro_dio";
    public static final ResourceLocation JOTARO_DIO_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_DIO);
    public static SoundEvent JOTARO_DIO_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_DIO_ID);
    public static final String JOTARO_GETING_CLOSER = "jotaro_getting_closer";
    public static final ResourceLocation JOTARO_GETING_CLOSER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_GETING_CLOSER);
    public static SoundEvent JOTARO_GETING_CLOSER_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_GETING_CLOSER_ID);
    public static final String JOTARO_RESPONSE_ANASUI_1 = "jotaro_response_anasui_1";
    public static final ResourceLocation JOTARO_RESPONSE_ANASUI_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_RESPONSE_ANASUI_1);
    public static SoundEvent JOTARO_RESPONSE_ANASUI_1_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_RESPONSE_ANASUI_1_ID);
    public static final String JOTARO_RESPONSE_ANASUI_2 = "jotaro_response_anasui_2";
    public static final ResourceLocation JOTARO_RESPONSE_ANASUI_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JOTARO_RESPONSE_ANASUI_2);
    public static SoundEvent JOTARO_RESPONSE_ANASUI_2_EVENT = SoundEvent.createVariableRangeEvent(JOTARO_RESPONSE_ANASUI_2_ID);

    public static final String FEMALE_ZOMBIE_HURT = "female_zombie_hurt";
    public static final ResourceLocation FEMALE_ZOMBIE_HURT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FEMALE_ZOMBIE_HURT);
    public static SoundEvent FEMALE_ZOMBIE_HURT_EVENT = SoundEvent.createVariableRangeEvent(FEMALE_ZOMBIE_HURT_ID);
    public static final String FEMALE_ZOMBIE_AMBIENT = "female_zombie_ambient";
    public static final ResourceLocation FEMALE_ZOMBIE_AMBIENT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FEMALE_ZOMBIE_AMBIENT);
    public static SoundEvent FEMALE_ZOMBIE_AMBIENT_EVENT = SoundEvent.createVariableRangeEvent(FEMALE_ZOMBIE_AMBIENT_ID);
    public static final String FEMALE_ZOMBIE_DEATH = "female_zombie_death";
    public static final ResourceLocation FEMALE_ZOMBIE_DEATH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FEMALE_ZOMBIE_DEATH);
    public static SoundEvent FEMALE_ZOMBIE_DEATH_EVENT = SoundEvent.createVariableRangeEvent(FEMALE_ZOMBIE_DEATH_ID);
    public static final String AESTHETICIAN_EXHALE = "aesthetician_exhale";
    public static final ResourceLocation AESTHETICIAN_EXHALE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+AESTHETICIAN_EXHALE);
    public static SoundEvent AESTHETICIAN_EXHALE_EVENT = SoundEvent.createVariableRangeEvent(AESTHETICIAN_EXHALE_ID);

    public static final String VAMPIRE_DIVE = "vampire_dive";
    public static final ResourceLocation VAMPIRE_DIVE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VAMPIRE_DIVE);
    public static SoundEvent VAMPIRE_DIVE_EVENT = SoundEvent.createVariableRangeEvent(VAMPIRE_DIVE_ID);


    public static final String TORTURE_DANCE = "torture_dance";
    public static final ResourceLocation TORTURE_DANCE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+TORTURE_DANCE);
    public static SoundEvent TORTURE_DANCE_EVENT = SoundEvent.createVariableRangeEvent(TORTURE_DANCE_ID);
    public static final String HALLELUJAH = "hallelujah";
    public static final ResourceLocation HALLELUJAH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HALLELUJAH);
    public static SoundEvent HALLELUJAH_EVENT = SoundEvent.createVariableRangeEvent(HALLELUJAH_ID);
    public static final String CHAKA_HFTF = "chaka_hftf";
    public static final ResourceLocation CHAKA_HFTF_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CHAKA_HFTF);
    public static SoundEvent CHAKA_HFTF_EVENT = SoundEvent.createVariableRangeEvent(CHAKA_HFTF_ID);
    public static final String BUCCIARATI_PS2 = "bucciarati_ps2";
    public static final ResourceLocation BUCCIARATI_PS2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+BUCCIARATI_PS2);
    public static SoundEvent BUCCIARATI_PS2_EVENT = SoundEvent.createVariableRangeEvent(BUCCIARATI_PS2_ID);

    public static final String FLESH_BUD = "flesh_bud_goes";
    public static final ResourceLocation FLESH_BUD_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FLESH_BUD);
    public static SoundEvent FLESH_BUD_EVENT = SoundEvent.createVariableRangeEvent(FLESH_BUD_ID);
    public static final String FLESH_BUD_REMOVAL = "flesh_bud_removal";
    public static final ResourceLocation FLESH_BUD_REMOVAL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FLESH_BUD_REMOVAL);
    public static SoundEvent FLESH_BUD_REMOVAL_EVENT = SoundEvent.createVariableRangeEvent(FLESH_BUD_REMOVAL_ID);
    public static final String HAIR_TOGGLE = "hair_toggle";
    public static final ResourceLocation HAIR_TOGGLE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HAIR_TOGGLE);
    public static SoundEvent HAIR_TOGGLE_EVENT = SoundEvent.createVariableRangeEvent(HAIR_TOGGLE_ID);

    public static final String HAIR_SHARPEN = "hair_sharpen";
    public static final ResourceLocation HAIR_SHARPEN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+HAIR_SHARPEN);
    public static SoundEvent HAIR_SHARPEN_EVENT = SoundEvent.createVariableRangeEvent(HAIR_SHARPEN_ID);


    public static final String SOFT_HIT_1 = "soft_hit_1";
    public static final ResourceLocation SOFT_HIT_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SOFT_HIT_1);
    public static SoundEvent SOFT_HIT_1_EVENT = SoundEvent.createVariableRangeEvent(SOFT_HIT_1_ID);
    public static final String SOFT_HIT_2 = "soft_hit_2";
    public static final ResourceLocation SOFT_HIT_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SOFT_HIT_2);
    public static SoundEvent SOFT_HIT_2_EVENT = SoundEvent.createVariableRangeEvent(SOFT_HIT_2_ID);
    public static final String SOFT_HIT_3 = "soft_hit_3";
    public static final ResourceLocation SOFT_HIT_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SOFT_HIT_3);
    public static SoundEvent SOFT_HIT_3_EVENT = SoundEvent.createVariableRangeEvent(SOFT_HIT_3_ID);
    public static final String SOFT_HIT_4 = "soft_hit_4";
    public static final ResourceLocation SOFT_HIT_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SOFT_HIT_4);
    public static SoundEvent SOFT_HIT_4_EVENT = SoundEvent.createVariableRangeEvent(SOFT_HIT_4_ID);
    public static final String STAND_BARRAGE_HIT_SOFT = "stand_barrage_hit_soft";
    public static final ResourceLocation STAND_BARRAGE_HIT_SOFT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+STAND_BARRAGE_HIT_SOFT);
    public static SoundEvent STAND_BARRAGE_HIT_SOFT_EVENT = SoundEvent.createVariableRangeEvent(STAND_BARRAGE_HIT_SOFT_ID);


    public static final String FULL_FREEZE = "full_freeze";
    public static final ResourceLocation FULL_FREEZE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+FULL_FREEZE);
    public static SoundEvent FULL_FREEZE_EVENT = SoundEvent.createVariableRangeEvent(FULL_FREEZE_ID);

    public static final String ICE_BREAKER = "ice_breaker";
    public static final ResourceLocation ICE_BREAKER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ICE_BREAKER);
    public static SoundEvent ICE_BREAKER_EVENT = SoundEvent.createVariableRangeEvent(ICE_BREAKER_ID);

    public static final String COMBAT_PUNCH_1 = "combat_punch_1";
    public static final ResourceLocation COMBAT_PUNCH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+COMBAT_PUNCH_1);
    public static SoundEvent COMBAT_PUNCH_1_EVENT = SoundEvent.createVariableRangeEvent(COMBAT_PUNCH_1_ID);
    public static final String COMBAT_PUNCH_2 = "combat_punch_2";
    public static final ResourceLocation COMBAT_PUNCH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+COMBAT_PUNCH_2);
    public static SoundEvent COMBAT_PUNCH_2_EVENT = SoundEvent.createVariableRangeEvent(COMBAT_PUNCH_2_ID);
    public static final String COMBAT_PUNCH_3 = "combat_punch_3";
    public static final ResourceLocation COMBAT_PUNCH_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+COMBAT_PUNCH_3);
    public static SoundEvent COMBAT_PUNCH_3_EVENT = SoundEvent.createVariableRangeEvent(COMBAT_PUNCH_3_ID);
    public static final String COMBAT_PUNCH_4 = "combat_punch_4";
    public static final ResourceLocation COMBAT_PUNCH_4_ID = new ResourceLocation(Roundabout.MOD_ID+":"+COMBAT_PUNCH_4);
    public static SoundEvent COMBAT_PUNCH_4_EVENT = SoundEvent.createVariableRangeEvent(COMBAT_PUNCH_4_ID);

    public static final String VSONG_SILENT_REVERIES = "vsong_silent_reveries";
    public static final ResourceLocation VSONG_SILENT_REVERIES_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VSONG_SILENT_REVERIES);
    public static SoundEvent VSONG_SILENT_REVERIES_EVENT = SoundEvent.createVariableRangeEvent(VSONG_SILENT_REVERIES_ID);

    public static final String VSONG_TWISTED = "vsong_twisted";
    public static final ResourceLocation VSONG_TWISTED_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VSONG_TWISTED);
    public static SoundEvent VSONG_TWISTED_EVENT = SoundEvent.createVariableRangeEvent(VSONG_TWISTED_ID);

    public static final String VSONG_GOTHIC_ORGAN = "vsong_gothic_organ";
    public static final ResourceLocation VSONG_GOTHIC_ORGAN_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VSONG_GOTHIC_ORGAN);
    public static SoundEvent VSONG_GOTHIC_ORGAN_EVENT = SoundEvent.createVariableRangeEvent(VSONG_GOTHIC_ORGAN_ID);

    public static final String VSONG_BLOODCURDLING_MOMENTS = "vsong_bloodcurdling_moments";
    public static final ResourceLocation VSONG_BLOODCURDLING_MOMENTS_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VSONG_BLOODCURDLING_MOMENTS);
    public static SoundEvent VSONG_BLOODCURDLING_MOMENTS_EVENT = SoundEvent.createVariableRangeEvent(VSONG_BLOODCURDLING_MOMENTS_ID);

    public static final String VSONG_DAMNABLE_CEREMONY = "vsong_damnable_ceremony";
    public static final ResourceLocation VSONG_DAMNABLE_CEREMONY_ID = new ResourceLocation(Roundabout.MOD_ID+":"+VSONG_DAMNABLE_CEREMONY);
    public static SoundEvent VSONG_DAMNABLE_CEREMONY_EVENT = SoundEvent.createVariableRangeEvent(VSONG_DAMNABLE_CEREMONY_ID);

    public static String JUMPIN_JACK_FLASH_SUMMON = "jumpin_jack_flash_summon";
    public static final ResourceLocation JUMPIN_JACK_FLASH_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+JUMPIN_JACK_FLASH_SUMMON);
    public static SoundEvent JUMPIN_JACK_FLASH_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(JUMPIN_JACK_FLASH_SUMMON_ID);

    public static String SUCTION_LAUNCH = "suction_launch";
    public static final ResourceLocation SUCTION_LAUNCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+SUCTION_LAUNCH);
    public static SoundEvent SUCTION_LAUNCH_EVENT = SoundEvent.createVariableRangeEvent(SUCTION_LAUNCH_ID);

    public static String LAUNCHER_SHOOT = "launcher_shoot";
    public static final ResourceLocation LAUNCHER_SHOOT_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LAUNCHER_SHOOT);
    public static SoundEvent LAUNCHER_SHOOT_EVENT = SoundEvent.createVariableRangeEvent(LAUNCHER_SHOOT_ID);

    public static String LAUNCHER_BURST = "launcher_burst";
    public static final ResourceLocation LAUNCHER_BURST_ID = new ResourceLocation(Roundabout.MOD_ID+":"+LAUNCHER_BURST);
    public static SoundEvent LAUNCHER_BURST_EVENT = SoundEvent.createVariableRangeEvent(LAUNCHER_BURST_ID);

    public static final String WHITESNAKE_SUMMON = "whitesnake_summon";
    public static final ResourceLocation WHITESNAKE_SUMMON_ID = Roundabout.location(WHITESNAKE_SUMMON);
    public static final SoundEvent WHITESNAKE_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_SUMMON_ID);
    public static final String WHITESNAKE_PUNCH_HIT = "whitesnake_punch_hit";
    public static final ResourceLocation WHITESNAKE_PUNCH_HIT_ID = Roundabout.location(WHITESNAKE_PUNCH_HIT);
    public static final SoundEvent WHITESNAKE_PUNCH_HIT_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_PUNCH_HIT_ID);
    public static final String WHITESNAKE_PUNCH_HIT_2 = "whitesnake_punch_hit_2";
    public static final ResourceLocation WHITESNAKE_PUNCH_HIT_2_ID = Roundabout.location(WHITESNAKE_PUNCH_HIT_2);
    public static final SoundEvent WHITESNAKE_PUNCH_HIT_2_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_PUNCH_HIT_2_ID);
    public static final String WHITESNAKE_PUNCH_FINAL_HIT = "whitesnake_punch_final_hit";
    public static final ResourceLocation WHITESNAKE_PUNCH_FINAL_HIT_ID = Roundabout.location(WHITESNAKE_PUNCH_FINAL_HIT);
    public static final SoundEvent WHITESNAKE_PUNCH_FINAL_HIT_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_PUNCH_FINAL_HIT_ID);
    public static final String WHITESNAKE_BARRAGE_HIT = "whitesnake_barrage_hit";
    public static final ResourceLocation WHITESNAKE_BARRAGE_HIT_ID = Roundabout.location(WHITESNAKE_BARRAGE_HIT);
    public static final SoundEvent WHITESNAKE_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_BARRAGE_HIT_ID);
    public static final String WSVOICE_IMPALE = "wsvoice_impale";
    public static final ResourceLocation WSVOICE_IMPALE_ID = Roundabout.location(WSVOICE_IMPALE);
    public static final SoundEvent WSVOICE_IMPALE_EVENT = SoundEvent.createVariableRangeEvent(WSVOICE_IMPALE_ID);
    public static final String WHITESNAKE_DISC_STEAL_CHARGE = "whitesnake_disc_steal_charge";
    public static final ResourceLocation WHITESNAKE_DISC_STEAL_CHARGE_ID = Roundabout.location(WHITESNAKE_DISC_STEAL_CHARGE);
    public static final SoundEvent WHITESNAKE_DISC_STEAL_CHARGE_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_DISC_STEAL_CHARGE_ID);
    public static final String WSVOICE_DISC_STEAL = "wsvoice_disc_steal";
    public static final ResourceLocation WSVOICE_DISC_STEAL_ID = Roundabout.location(WSVOICE_DISC_STEAL);
    public static final SoundEvent WSVOICE_DISC_STEAL_EVENT = SoundEvent.createVariableRangeEvent(WSVOICE_DISC_STEAL_ID);
    public static final String WSVOICE_ACID_TOSS = "wsvoice_acid_toss";
    public static final ResourceLocation WSVOICE_ACID_TOSS_ID = Roundabout.location(WSVOICE_ACID_TOSS);
    public static final SoundEvent WSVOICE_ACID_TOSS_EVENT = SoundEvent.createVariableRangeEvent(WSVOICE_ACID_TOSS_ID);
    public static final String WHITESNAKE_COMMAND_DISC_CREATE = "whitesnake_command_disc_create";
    public static final ResourceLocation WHITESNAKE_COMMAND_DISC_CREATE_ID = Roundabout.location(WHITESNAKE_COMMAND_DISC_CREATE);
    public static final SoundEvent WHITESNAKE_COMMAND_DISC_CREATE_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_COMMAND_DISC_CREATE_ID);
    public static final String WHITESNAKE_DISC_INSERT = "whitesnake_disc_insert";
    public static final ResourceLocation WHITESNAKE_DISC_INSERT_ID = Roundabout.location(WHITESNAKE_DISC_INSERT);
    public static final SoundEvent WHITESNAKE_DISC_INSERT_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_DISC_INSERT_ID);
    public static final String WHITESNAKE_DISC_EJECT = "whitesnake_disc_eject";
    public static final ResourceLocation WHITESNAKE_DISC_EJECT_ID = Roundabout.location(WHITESNAKE_DISC_EJECT);
    public static final SoundEvent WHITESNAKE_DISC_EJECT_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_DISC_EJECT_ID);
    public static final String WHITESNAKE_GOO_DRIP_1 = "whitesnake_goo_drip1";
    public static final ResourceLocation WHITESNAKE_GOO_DRIP_1_ID = Roundabout.location(WHITESNAKE_GOO_DRIP_1);
    public static final SoundEvent WHITESNAKE_GOO_DRIP_1_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_GOO_DRIP_1_ID);
    public static final String WHITESNAKE_GOO_DRIP_2 = "whitesnake_goo_drip2";
    public static final ResourceLocation WHITESNAKE_GOO_DRIP_2_ID = Roundabout.location(WHITESNAKE_GOO_DRIP_2);
    public static final SoundEvent WHITESNAKE_GOO_DRIP_2_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_GOO_DRIP_2_ID);
    public static final String WHITESNAKE_CONTROL_MODE_ENTER = "whitesnake_control_mode_enter";
    public static final ResourceLocation WHITESNAKE_CONTROL_MODE_ENTER_ID = Roundabout.location(WHITESNAKE_CONTROL_MODE_ENTER);
    public static final SoundEvent WHITESNAKE_CONTROL_MODE_ENTER_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_CONTROL_MODE_ENTER_ID);
    public static final String WHITESNAKE_CONTROL_MODE_EXIT = "whitesnake_control_mode_exit";
    public static final ResourceLocation WHITESNAKE_CONTROL_MODE_EXIT_ID = Roundabout.location(WHITESNAKE_CONTROL_MODE_EXIT);
    public static final SoundEvent WHITESNAKE_CONTROL_MODE_EXIT_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_CONTROL_MODE_EXIT_ID);
    public static final String WHITESNAKE_HALLUCINATION_DISGUISE = "whitesnake_hallucination_disguise";
    public static final ResourceLocation WHITESNAKE_HALLUCINATION_DISGUISE_ID = Roundabout.location(WHITESNAKE_HALLUCINATION_DISGUISE);
    public static final SoundEvent WHITESNAKE_HALLUCINATION_DISGUISE_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_HALLUCINATION_DISGUISE_ID);
    public static final String WHITESNAKE_TIME_SPARK = "whitesnake_time_spark";
    public static final ResourceLocation WHITESNAKE_TIME_SPARK_ID = Roundabout.location(WHITESNAKE_TIME_SPARK);
    public static final SoundEvent WHITESNAKE_TIME_SPARK_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_TIME_SPARK_ID);
    public static final String WHITESNAKE_INVENTORY_OPEN = "whitesnake_inventory_open";
    public static final ResourceLocation WHITESNAKE_INVENTORY_OPEN_ID = Roundabout.location(WHITESNAKE_INVENTORY_OPEN);
    public static final SoundEvent WHITESNAKE_INVENTORY_OPEN_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_INVENTORY_OPEN_ID);
    public static final String WHITESNAKE_INVENTORY_CLOSE = "whitesnake_inventory_close";
    public static final ResourceLocation WHITESNAKE_INVENTORY_CLOSE_ID = Roundabout.location(WHITESNAKE_INVENTORY_CLOSE);
    public static final SoundEvent WHITESNAKE_INVENTORY_CLOSE_EVENT = SoundEvent.createVariableRangeEvent(WHITESNAKE_INVENTORY_CLOSE_ID);
    public static final String PUCCI_STAND_SUMMON_1 = "whitesnake_pucci_stand_summon_1";
    public static final ResourceLocation PUCCI_STAND_SUMMON_1_ID = Roundabout.location(PUCCI_STAND_SUMMON_1);
    public static final SoundEvent PUCCI_STAND_SUMMON_1_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_STAND_SUMMON_1_ID);
    public static final String PUCCI_STAND_SUMMON_2 = "whitesnake_pucci_stand_summon_2";
    public static final ResourceLocation PUCCI_STAND_SUMMON_2_ID = Roundabout.location(PUCCI_STAND_SUMMON_2);
    public static final SoundEvent PUCCI_STAND_SUMMON_2_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_STAND_SUMMON_2_ID);
    public static final String PUCCI_VISAGE_WHITESNAKE_DISC_TOSS = "pucci_visage_whitesnake_disc_toss";
    public static final ResourceLocation PUCCI_VISAGE_WHITESNAKE_DISC_TOSS_ID = Roundabout.location(PUCCI_VISAGE_WHITESNAKE_DISC_TOSS);
    public static final SoundEvent PUCCI_VISAGE_WHITESNAKE_DISC_TOSS_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_VISAGE_WHITESNAKE_DISC_TOSS_ID);
    public static final String PUCCI_VISAGE_EQUIP_1 = "pucci_visage_equip_1";
    public static final ResourceLocation PUCCI_VISAGE_EQUIP_1_ID = Roundabout.location(PUCCI_VISAGE_EQUIP_1);
    public static final SoundEvent PUCCI_VISAGE_EQUIP_1_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_VISAGE_EQUIP_1_ID);
    public static final String PUCCI_VISAGE_EQUIP_2 = "pucci_visage_equip_2";
    public static final ResourceLocation PUCCI_VISAGE_EQUIP_2_ID = Roundabout.location(PUCCI_VISAGE_EQUIP_2);
    public static final SoundEvent PUCCI_VISAGE_EQUIP_2_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_VISAGE_EQUIP_2_ID);
    public static final String PUCCI_VISAGE_EQUIP_3 = "pucci_visage_equip_3";
    public static final ResourceLocation PUCCI_VISAGE_EQUIP_3_ID = Roundabout.location(PUCCI_VISAGE_EQUIP_3);
    public static final SoundEvent PUCCI_VISAGE_EQUIP_3_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_VISAGE_EQUIP_3_ID);
    public static final String PUCCI_HURT_1 = "pucci_hurt_1";
    public static final ResourceLocation PUCCI_HURT_1_ID = Roundabout.location(PUCCI_HURT_1);
    public static final SoundEvent PUCCI_HURT_1_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_HURT_1_ID);
    public static final String PUCCI_HURT_2 = "pucci_hurt_2";
    public static final ResourceLocation PUCCI_HURT_2_ID = Roundabout.location(PUCCI_HURT_2);
    public static final SoundEvent PUCCI_HURT_2_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_HURT_2_ID);
    public static final String PUCCI_HURT_3 = "pucci_hurt_3";
    public static final ResourceLocation PUCCI_HURT_3_ID = Roundabout.location(PUCCI_HURT_3);
    public static final SoundEvent PUCCI_HURT_3_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_HURT_3_ID);
    public static final String PUCCI_HURT_4 = "pucci_hurt_4";
    public static final ResourceLocation PUCCI_HURT_4_ID = Roundabout.location(PUCCI_HURT_4);
    public static final SoundEvent PUCCI_HURT_4_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_HURT_4_ID);
    public static final String PUCCI_RESPONSE_ANASUI_1 = "pucci_response_anasui_1";
    public static final ResourceLocation PUCCI_RESPONSE_ANASUI_1_ID = Roundabout.location(PUCCI_RESPONSE_ANASUI_1);
    public static final SoundEvent PUCCI_RESPONSE_ANASUI_1_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_RESPONSE_ANASUI_1_ID);
    public static final String PUCCI_RESPONSE_ANASUI_2 = "pucci_response_anasui_2";
    public static final ResourceLocation PUCCI_RESPONSE_ANASUI_2_ID = Roundabout.location(PUCCI_RESPONSE_ANASUI_2);
    public static final SoundEvent PUCCI_RESPONSE_ANASUI_2_EVENT = SoundEvent.createVariableRangeEvent(PUCCI_RESPONSE_ANASUI_2_ID);

    public static final String CTR_SUMMON = "ctr_summon";
    public static final ResourceLocation CTR_SUMMON_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_SUMMON);
    public static SoundEvent CTR_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(CTR_SUMMON_ID);
    public static final String CTR_HEAL = "ctr_heal";
    public static final ResourceLocation CTR_HEAL_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_HEAL);
    public static SoundEvent CTR_HEAL_EVENT = SoundEvent.createVariableRangeEvent(CTR_HEAL_ID);
    public static final String CTR_LIFE_CLUTCH = "ctr_life_clutch";
    public static final ResourceLocation CTR_LIFE_CLUTCH_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_LIFE_CLUTCH);
    public static SoundEvent CTR_LIFE_CLUTCH_EVENT = SoundEvent.createVariableRangeEvent(CTR_LIFE_CLUTCH_ID);
    public static final String CTR_DETACH_1 = "ctr_detach_1";
    public static final ResourceLocation CTR_DETACH_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_DETACH_1);
    public static SoundEvent CTR_DETACH_1_EVENT = SoundEvent.createVariableRangeEvent(CTR_DETACH_1_ID);
    public static final String CTR_DETACH_2 = "ctr_detach_2";
    public static final ResourceLocation CTR_DETACH_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_DETACH_2);
    public static SoundEvent CTR_DETACH_2_EVENT = SoundEvent.createVariableRangeEvent(CTR_DETACH_2_ID);
    public static final String CTR_RAIN_STABILIZING = "ctr_rain_stabilizing";
    public static final ResourceLocation CTR_RAIN_STABILIZING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_RAIN_STABILIZING);
    public static SoundEvent CTR_RAIN_STABILIZING_EVENT = SoundEvent.createVariableRangeEvent(CTR_RAIN_STABILIZING_ID);
    public static final String CTR_RAIN_STEP_1 = "ctr_rain_step_1";
    public static final ResourceLocation CTR_RAIN_STEP_1_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_RAIN_STEP_1);
    public static SoundEvent CTR_RAIN_STEP_1_EVENT = SoundEvent.createVariableRangeEvent(CTR_RAIN_STEP_1_ID);
    public static final String CTR_RAIN_STEP_2 = "ctr_rain_step_2";
    public static final ResourceLocation CTR_RAIN_STEP_2_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_RAIN_STEP_2);
    public static SoundEvent CTR_RAIN_STEP_2_EVENT = SoundEvent.createVariableRangeEvent(CTR_RAIN_STEP_2_ID);
    public static final String CTR_RAIN_STEP_3 = "ctr_rain_step_3";
    public static final ResourceLocation CTR_RAIN_STEP_3_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_RAIN_STEP_3);
    public static SoundEvent CTR_RAIN_STEP_3_EVENT = SoundEvent.createVariableRangeEvent(CTR_RAIN_STEP_3_ID);
    public static final String CTR_BARRIER = "ctr_barrier";
    public static final ResourceLocation CTR_BARRIER_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_BARRIER);
    public static SoundEvent CTR_BARRIER_EVENT = SoundEvent.createVariableRangeEvent(CTR_BARRIER_ID);
    public static final String CTR_FULL_BODY_DODGE = "ctr_full_body_dodge";
    public static final ResourceLocation CTR_FULL_BODY_DODGE_ID = new ResourceLocation(Roundabout.MOD_ID+":"+CTR_FULL_BODY_DODGE);
    public static SoundEvent CTR_FULL_BODY_DODGE_EVENT = SoundEvent.createVariableRangeEvent(CTR_FULL_BODY_DODGE_ID);

    public static final String ZOMBIEHORSE_STITCHING = "zombiehorse_stitching";
    public static final ResourceLocation ZOMBIEHORSE_STITCHING_ID = new ResourceLocation(Roundabout.MOD_ID+":"+ZOMBIEHORSE_STITCHING);
    public static SoundEvent ZOMBIEHORSE_STITCHING_EVENT = SoundEvent.createVariableRangeEvent(ZOMBIEHORSE_STITCHING_ID);


    public static final String C_MOON_RETURN = "return";
    public static final ResourceLocation C_MOON_RETURN_ID = Roundabout.location(C_MOON_RETURN);
    public static SoundEvent C_MOON_RETURN_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_RETURN_ID);

    public static final String C_MOON_PILOT_MODE = "pilot_mode";
    public static final ResourceLocation C_MOON_PILOT_MODE_ID = Roundabout.location(C_MOON_PILOT_MODE);
    public static SoundEvent C_MOON_PILOT_MODE_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_PILOT_MODE_ID);

    public static final String C_MOON_SUMMON = "summon";
    public static final ResourceLocation C_MOON_SUMMON_ID = Roundabout.location(C_MOON_SUMMON);
    public static SoundEvent C_MOON_SUMMON_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_SUMMON_ID);

    public static final String C_MOON_HIT_1 = "hit_1";
    public static final ResourceLocation C_MOON_HIT_1_ID = Roundabout.location(C_MOON_HIT_1);
    public static SoundEvent C_MOON_HIT_1_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_HIT_1_ID);

    public static final String C_MOON_HIT_2 = "hit_2";
    public static final ResourceLocation C_MOON_HIT_2_ID = Roundabout.location(C_MOON_HIT_2);
    public static SoundEvent C_MOON_HIT_2_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_HIT_2_ID);

    public static final String C_MOON_HIT_3 = "hit_3";
    public static final ResourceLocation C_MOON_HIT_3_ID = Roundabout.location(C_MOON_HIT_3);
    public static SoundEvent C_MOON_HIT_3_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_HIT_3_ID);

    public static final String C_MOON_BARRAGE_HIT = "barrage_hit";
    public static final ResourceLocation C_MOON_BARRAGE_HIT_ID = Roundabout.location(C_MOON_BARRAGE_HIT);
    public static SoundEvent C_MOON_BARRAGE_HIT_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_BARRAGE_HIT_ID);

    public static final String C_MOON_COUNTER = "counter";
    public static final ResourceLocation C_MOON_COUNTER_ID = Roundabout.location(C_MOON_COUNTER);
    public static SoundEvent C_MOON_COUNTER_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_COUNTER_ID);

    public static final String C_MOON_LEAP = "leap";
    public static final ResourceLocation C_MOON_LEAP_ID = Roundabout.location(C_MOON_LEAP);
    public static SoundEvent C_MOON_LEAP_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_LEAP_ID);

    public static final String C_MOON_FLIGHT_LEAP = "flight_leap";
    public static final ResourceLocation C_MOON_FLIGHT_LEAP_ID = Roundabout.location(C_MOON_FLIGHT_LEAP);
    public static SoundEvent C_MOON_FLIGHT_LEAP_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_FLIGHT_LEAP_ID);

    public static final String C_MOON_HEAVY_HIT = "heavy_hit";
    public static final ResourceLocation C_MOON_HEAVY_HIT_ID = Roundabout.location(C_MOON_HEAVY_HIT);
    public static SoundEvent C_MOON_HEAVY_HIT_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_HEAVY_HIT_ID);

    public static final String C_MOON_GRAVITY_IMPALE = "gravity_impale";
    public static final ResourceLocation C_MOON_GRAVITY_IMPALE_ID = Roundabout.location(C_MOON_GRAVITY_IMPALE);
    public static SoundEvent C_MOON_GRAVITY_IMPALE_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_GRAVITY_IMPALE_ID);

    public static final String C_MOON_CHANGE_GRAVITY = "change_gravity";
    public static final ResourceLocation C_MOON_CHANGE_GRAVITY_ID = Roundabout.location(C_MOON_CHANGE_GRAVITY);
    public static SoundEvent C_MOON_CHANGE_GRAVITY_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_CHANGE_GRAVITY_ID);

    public static final String C_MOON_SURFACE_IMPACT = "surface_impact";
    public static final ResourceLocation C_MOON_SURFACE_IMPACT_ID = Roundabout.location(C_MOON_SURFACE_IMPACT);
    public static SoundEvent C_MOON_SURFACE_IMPACT_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_SURFACE_IMPACT_ID);

    public static final String C_MOON_PERSONAL_GRAVITY_FLIP = "personal_gravity_flip";
    public static final ResourceLocation C_MOON_PERSONAL_GRAVITY_FLIP_ID = Roundabout.location(C_MOON_PERSONAL_GRAVITY_FLIP);
    public static SoundEvent C_MOON_PERSONAL_GRAVITY_FLIP_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_PERSONAL_GRAVITY_FLIP_ID);

    public static final String C_MOON_BARRAGE_FINISHER = "barrage_finisher";
    public static final ResourceLocation C_MOON_BARRAGE_FINISHER_ID = Roundabout.location(C_MOON_BARRAGE_FINISHER);
    public static SoundEvent C_MOON_BARRAGE_FINISHER_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_BARRAGE_FINISHER_ID);

    public static final String C_MOON_DASH_1 = "dash_1";
    public static final ResourceLocation C_MOON_DASH_1_ID = Roundabout.location(C_MOON_DASH_1);
    public static SoundEvent C_MOON_DASH_1_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_DASH_1_ID);

    public static final String C_MOON_DASH_2 = "dash_2";
    public static final ResourceLocation C_MOON_DASH_2_ID = Roundabout.location(C_MOON_DASH_2);
    public static SoundEvent C_MOON_DASH_2_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_DASH_2_ID);

    public static final String C_MOON_TARGET_LINE = "target_line";
    public static final ResourceLocation C_MOON_TARGET_LINE_ID = Roundabout.location(C_MOON_TARGET_LINE);
    public static SoundEvent C_MOON_TARGET_LINE_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_TARGET_LINE_ID);

    public static final String C_MOON_GRUNT_1 = "grunt_1";
    public static final ResourceLocation C_MOON_GRUNT_1_ID = Roundabout.location(C_MOON_GRUNT_1);
    public static SoundEvent C_MOON_GRUNT_1_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_GRUNT_1_ID);

    public static final String C_MOON_GRUNT_2 = "grunt_2";
    public static final ResourceLocation C_MOON_GRUNT_2_ID = Roundabout.location(C_MOON_GRUNT_2);
    public static SoundEvent C_MOON_GRUNT_2_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_GRUNT_2_ID);

    public static final String C_MOON_GRUNT_3 = "grunt_3";
    public static final ResourceLocation C_MOON_GRUNT_3_ID = Roundabout.location(C_MOON_GRUNT_3);
    public static SoundEvent C_MOON_GRUNT_3_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_GRUNT_3_ID);

    public static final String C_MOON_BARRAGE_VOICE = "barrage_voice";
    public static final ResourceLocation C_MOON_BARRAGE_VOICE_ID = Roundabout.location(C_MOON_BARRAGE_VOICE);
    public static SoundEvent C_MOON_BARRAGE_VOICE_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_BARRAGE_VOICE_ID);

    public static final String C_MOON_FIELD_LOOP = "gravity_field_loop";
    public static final ResourceLocation C_MOON_FIELD_LOOP_ID = Roundabout.location(C_MOON_FIELD_LOOP);
    public static SoundEvent C_MOON_FIELD_LOOP_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_FIELD_LOOP_ID);

    public static final String SINNER_SOUL_COLLECT = "sinner_soul_collect";
    public static final ResourceLocation SINNER_SOUL_COLLECT_ID = Roundabout.location(SINNER_SOUL_COLLECT);
    public static final SoundEvent SINNER_SOUL_COLLECT_EVENT = SoundEvent.createVariableRangeEvent(SINNER_SOUL_COLLECT_ID);

    public static final String GREEN_BABY_FUSION = "green_baby_fusion";
    public static final ResourceLocation GREEN_BABY_FUSION_ID = Roundabout.location(GREEN_BABY_FUSION);
    public static final SoundEvent GREEN_BABY_FUSION_EVENT = SoundEvent.createVariableRangeEvent(GREEN_BABY_FUSION_ID);

    public static final String GREEN_BABY_FUSION_VOICELESS = "green_baby_fusion_voiceless";
    public static final ResourceLocation GREEN_BABY_FUSION_VOICELESS_ID = Roundabout.location(GREEN_BABY_FUSION_VOICELESS);
    public static final SoundEvent GREEN_BABY_FUSION_VOICELESS_EVENT = SoundEvent.createVariableRangeEvent(GREEN_BABY_FUSION_VOICELESS_ID);

    public static final String GREEN_BABY_FUSION_SHORT = "green_baby_fusion_short";
    public static final ResourceLocation GREEN_BABY_FUSION_SHORT_ID = Roundabout.location(GREEN_BABY_FUSION_SHORT);
    public static final SoundEvent GREEN_BABY_FUSION_SHORT_EVENT = SoundEvent.createVariableRangeEvent(GREEN_BABY_FUSION_SHORT_ID);

    public static final String GREEN_BABY_FUSION_SHORT_PUCCI = "green_baby_fusion_short_pucci";
    public static final ResourceLocation GREEN_BABY_FUSION_SHORT_PUCCI_ID = Roundabout.location(GREEN_BABY_FUSION_SHORT_PUCCI);
    public static final SoundEvent GREEN_BABY_FUSION_SHORT_PUCCI_EVENT = SoundEvent.createVariableRangeEvent(GREEN_BABY_FUSION_SHORT_PUCCI_ID);

    public static final String C_MOON_EVOLUTION = "c_moon_evolution";
    public static final ResourceLocation C_MOON_EVOLUTION_ID = Roundabout.location(C_MOON_EVOLUTION);
    public static final SoundEvent C_MOON_EVOLUTION_EVENT = SoundEvent.createVariableRangeEvent(C_MOON_EVOLUTION_ID);

    public static void registerSoundEvents(){
    }

    private static SoundEvent registerSoundEvent(String name){
        ResourceLocation id = new ResourceLocation(Roundabout.MOD_ID,name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }
}
