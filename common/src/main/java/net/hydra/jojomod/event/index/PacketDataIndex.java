package net.hydra.jojomod.event.index;

public class PacketDataIndex {
    /**Contexts for packets to interpret*/
    public static final byte NONE = 0;
    public static final byte PLAY_SOUND_C2S_CONTEXT = 0;



    public static final byte FLOAT_VELOCITY_BARBED_WIRE = 1;
    public static final byte FLOAT_STAR_FINGER_SIZE = 2;
    public static final byte FLOAT_DISTANCE_OUT = 3;
    public static final byte FLOAT_SIZE_PERCENT = 4;
    public static final byte FLOAT_IDLE_ROTATION = 5;
    public static final byte FLOAT_IDLE_Y_OFFSET = 6;
    public static final byte FLOAT_UPDATE_STAND_MOVE = 7;
    public static final byte FLOAT_BIG_JUMP = 8;
    public static final byte FLOAT_BIG_JUMP_CANCEL = 9;
    public static final byte FLOAT_MOLD_STARTING_Y_POS = 10;


    /**C2S Inventory*/
    public static final byte ADD_FOG_ITEM = 1;
    public static final byte DROP_FOG_ITEM = 2;
    public static final byte ITEM_SWITCH_MAIN = 4;
    public static final byte ITEM_SWITCH_SECONDARY = 5;
    public static final byte FOG_CHECK = 6;


    /**Int packets*/
    public static final byte INT_GLAIVE_TARGET = 1;
    public static final byte INT_TS_TIME = 2;
    public static final byte INT_RIDE_TICKS = 3;
    public static final byte INT_STAND_ATTACK = 4;
    public static final byte INT_STAND_ATTACK_2 = 5;
    public static final byte INT_ANCHOR_PLACE = 6;
    public static final byte INT_UPDATE_MOVE = 7;
    public static final byte INT_UPDATE_PILOT = 8;
    public static final byte INT_ANCHOR_PLACE_ATTACK = 9;
    public static final byte INT_INDEX_OF_VISAGE_LEVEL = 10;
    public static final byte INT_INDEX_OF_VISAGE_EMERALDS = 11;
    public static final byte INT_RELLA_START = 12;
    public static final byte INT_RELLA_CANCEL = 13;
    public static final byte INT_CURRENT_ITEM = 14;
    public static final byte INT_GRAVITY_FLIP = 15;
    public static final byte INT_GRAVITY_FLIP_2 = 16;
    public static final byte INT_GRAVITY_FLIP_3 = 17;
    public static final byte INT_GRAVITY_FLIP_4 = 18;
    public static final byte INT_VAMPIRE_SKILL_BUY = 19;
    public static final byte INT_WHITE_ALBUM_ACCELERATION = 20;
    public static final byte INT_MOLD_JUMP_TICKS = 21;
    public static final byte INT_MOLD_GOING_DOWN = 22;
    public static final byte D4C_ORDER_MINION = 23;
    public static final byte MELEE_SWAP = 24;
    public static final byte DIVE_DOWN = 25;

    /**Single Byte packets*/
    public static final byte SINGLE_BYTE_GLAIVE_START_SOUND = 1;
    public static final byte SINGLE_BYTE_ITEM_STOP_SOUND = 2;
    public static final byte SINGLE_BYTE_STAND_ARROW_START_SOUND = 3;
    public static final byte SINGLE_BYTE_SCOPE = 4;
    public static final byte SINGLE_BYTE_SCOPE_OFF = 5;
    public static final byte SINGLE_BYTE_FORWARD_BARRAGE = 6;
    public static final byte SINGLE_BYTE_SILENT_SUMMON = 7;
    public static final byte SINGLE_BYTE_OPEN_POWER_INVENTORY = 9;
    public static final byte SINGLE_BYTE_SKIN_LEFT = 10;
    public static final byte SINGLE_BYTE_SKIN_RIGHT = 11;
    public static final byte SINGLE_BYTE_IDLE_LEFT = 12;
    public static final byte SINGLE_BYTE_IDLE_RIGHT = 13;
    public static final byte SINGLE_BYTE_OPEN_FOG_INVENTORY = 14;
    public static final byte SINGLE_BYTE_SMELT = 15;
    public static final byte SINGLE_BYTE_DESUMMON = 16;
    public static final byte SINGLE_BYTE_SKIN_LEFT_SEALED = 30;
    public static final byte SINGLE_BYTE_SKIN_RIGHT_SEALED = 31;
    public static final byte END_BLOOD_SPEED = 32;
    public static final byte QUERY_STAND_UPDATE = 33;
    public static final byte QUERY_STAND_UPDATE_2 = 34;
    public static final byte QUERY_VAMPIRE_UPDATE = 35;
    public static final byte SINGLE_BYTE_LEFT_POWERS = 36;
    public static final byte SINGLE_BYTE_RIGHT_POWERS = 37;
    public static final byte RELOAD_GUN = 39;
    public static final byte CALIFORNIA_CHESS_HURT = 40;
    public static final byte CALIFORNIA_BISHOP_USE = 41;
    public static final byte FIX_COOLDOWN_FOR_SERVER = 50;
    public static final byte SINGLE_STAND_TRIGGER = 52;
    public static final byte SINGLE_STAND_TRIGGER_2 = 53;
    public static final byte EXIT_GER_CUTSCENE = 55;
    public static final byte QUERY_SPIN_UPDATE = 56;
    public static final byte QUERY_POWER_UPDATE = 57;
    public static final byte CANCEL_SUMMON_PUNCH = 58;
    public static final byte ARE_WE_CLASHIIIING_ARE_WE_THERE_YET = 59;

    /**Byte packets*/
    public static final byte BYTE_CHANGE_MORPH = 6;
    public static final byte BYTE_STRIKE_POSE = 7;
    public static final byte BYTE_SUMMON_CORPSE = 9;
    public static final byte BYTE_CORPSE_TACTICS = 10;
    public static final byte BYTE_RESPAWN_STRATEGY = 11;
    public static final byte BYTE_SWITCH_POWERS = 12;
    public static final byte BYTE_UPDATE_COOLDOWN = 51;
    public static final byte BYTE_MOUNT_HOVER_INPUT = 54;

    /**S2C Simple packets*/
    public static final byte S2C_SIMPLE_GENERATE_POWERS = 1;
    public static final byte S2C_SIMPLE_FREEZE_STAND = 2;
    public static final byte S2C_SIMPLE_SUSPEND_RIGHT_CLICK = 3;
    public static final byte S2C_SIMPLE_CLOSE_THE_RELLA = 4;
    public static final byte S2C_RESPAWN = 5;
    public static final byte S2C_SOFT = 6;
    public static final byte CLEAR_LEADED = 7;
    public static final byte STALL = 8;
    public static final byte TIME_SKIP = 9;
    public static final byte BITES_THE_DUST = 10;
    public static final byte STAND_HIT = 11;
    public static final byte BITES_THE_DUST_COMBAT = 12;
    public static final byte DONT_SPAM_TIME_STOP = 13;
    public static final byte KN_SWITCH_POWERS = 14;


    /**S2C Int packets*/
    public static final byte S2C_INT_OXYGEN_TANK = 3;
    public static final byte S2C_INT_GRAB_ITEM = 4;
    public static final byte S2C_INT_ATD = 5;
    public static final byte S2C_POWER_INVENTORY = 6;
    public static final byte S2C_INT_SEAL = 7;
    public static final byte S2C_INT_BUBBLE_FINISH = 8;
    public static final byte S2C_INT_VAMPIRE_SPEED = 9;
    public static final byte S2C_INT_STAND_MODE = 10;
    public static final byte S2C_INT_FLESH_BUD = 11;
    public static final byte S2C_INT_CORNER_CUT = 12;
    public static final byte S2C_INT_COMBO_AMT = 13;
    public static final byte S2C_INT_COMBO_SEC_LEFT = 14;
    public static final byte S2C_INT_FADE = 15;
    public static final byte S2C_INT_FADE_UPDATE = 16;
    public static final byte AESTHETICIAN_OPEN = 17;
    public static final byte S2C_SNYC_ACTIVE_POWER = 18;
    public static final byte S2C_INT_RIPPER_EYES = 19;
    public static final byte S2C_INT_RESET_ACCELERATION = 20;
    public static final byte S2C_INT_MAX_SEAL = 21;
    public static final byte S2C_INT_CKB_ADD = 22;
    public static final byte S2C_INT_CKB_REMOVE = 23;
    public static final byte S2C_INT_LEADED = 24;
    public static final byte S2C_INT_LVL_DECREASE = 25;
    public static final byte S2C_STAND_SPECIAL_INT = 26;
    public static final byte S2C_DISC_ADD_INT = 27;
    public static final byte S2C_DISC_REMOVE_INT = 28;
    public static final byte S2C_MERGE_TIME_INT = 29;
    public static final byte S2C_HALLUCINATION_INDICATOR = 30;
    public static final byte S2C_IN_PURPLE_HAZE_TICKS = 31;
    public static final byte S2C_IN_DISTORTION_HAZE_TICKS = 32;
    public static final byte S2C_PURPLE_HAZE_SKIN = 33;
    public static final byte S2C_KN_ADD_HIGHLIGHT_ENTITY = 34;
    public static final byte S2C_KN_REMOVE_HIGHLIGHT_ENTITY = 35;
    public static final byte S2C_KN_SYNC_FORM_PREDICT_BLOCK = 36;
    public static final byte S2C_KN_SYNC_FORM_PREDICT_ENTITY = 37;
    public static final byte S2C_ZIPPER_MARK = 38;
    public static final byte S2C_ZIPPER_DISMEMBERMENT = 39;
    public static final byte S2C_ZIPPER_LIMB_CONSUMED = 40;
    public static final byte S2C_ZIPPER_LIMB_ANIMATION = 41;
    public static final byte S2C_ZIPPER_GRAFT_ATTACH = 42;
    public static final byte S2C_ZIPPER_GRAFT_CLEAR = 43;
    public static final byte S2C_STICKY_COLOR_SHIFT = 44;
    public static final byte S2C_TUSK_DEATH_TARGET_SYNC = 38;
    public static final byte S2C_BAD_COMPANY_RELOAD = 39;
    public static final byte S2C_KN_SYNC_SMELL_ENTITY = 40;
    public static final byte S2C_SPIN_ADD_SENSED_ENTITY = 41;


    /**S2C BUNDLE packets*/
    public static final byte S2C_BUNDLE_POWER_INV = 1;
}
