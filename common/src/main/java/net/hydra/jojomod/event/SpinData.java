package net.hydra.jojomod.event;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.HashSet;
import java.util.Set;

public class SpinData {

    public static final byte PATH_NONE = 0;
    public static final byte PATH_DOCTOR = 1;
    public static final byte PATH_TECHNICIAN = 2;
    public static final byte PATH_KNIGHT = 3;

    public int spinLearningStage = -1;
    public byte activePath = PATH_NONE;
    public int uniqueItemsThrown = 0;
    public int uniqueItemsNeeded = 10;
    public final Set<ResourceLocation> thrownUniqueItems = new HashSet<>();

    public int doctorExp = 0;
    public byte doctorLevel = 0;
    public static byte doctorMaxLevel = 6;
    public int technicianEXP = 0;
    public byte technicianLevel = 0;
    public static byte technicianMaxLevel = 6;
    public int knightExp = 0;
    public byte knightLevel = 0;
    public static byte knightMaxLevel = 6;

    public void setDoctorLevel(int level){
        doctorLevel = (byte) Mth.clamp(level,0,doctorMaxLevel);
    }
    public void setTechnicianLevel(int level){
        technicianLevel = (byte) Mth.clamp(level,0,technicianMaxLevel);
    }
    public void setKnightLevel(int level){
        knightLevel = (byte) Mth.clamp(level,0, knightMaxLevel);
    }

    public SpinData(Level lv){
        if (!lv.isClientSide()){
            spinLearningStage = 0;
        }
    }

    public SpinData(byte doctorLevel, byte technicianLevel, byte knightLevel){
        this.doctorLevel = doctorLevel;
        this.technicianLevel = technicianLevel;
        this.knightLevel = knightLevel;
    }

    public boolean isItemTrialStage() {
        return spinLearningStage == 0;
    }

    public boolean canLearnPaths() {
        return spinLearningStage >= 1;
    }

    public boolean selectPath(byte path) {
        if (!canLearnPaths()) {
            return false;
        }
        if (path != PATH_DOCTOR && path != PATH_TECHNICIAN && path != PATH_KNIGHT) {
            return false;
        }
        if (this.activePath == path) {
            return false;
        }
        this.activePath = path;
        return true;
    }

    public byte getActivePathLevel() {
        return switch (activePath) {
            case PATH_DOCTOR -> doctorLevel;
            case PATH_TECHNICIAN -> technicianLevel;
            case PATH_KNIGHT -> knightLevel;
            default -> 0;
        };
    }

    public byte getActivePathMaxLevel() {
        return switch (activePath) {
            case PATH_DOCTOR -> doctorMaxLevel;
            case PATH_TECHNICIAN -> technicianMaxLevel;
            case PATH_KNIGHT -> knightMaxLevel;
            default -> 6;
        };
    }

    public int getActivePathExp() {
        return switch (activePath) {
            case PATH_DOCTOR -> doctorExp;
            case PATH_TECHNICIAN -> technicianEXP;
            case PATH_KNIGHT -> knightExp;
            default -> 0;
        };
    }

    public boolean addActivePathExp(int amount, int expPerLevel) {
        if (!canLearnPaths() || activePath == PATH_NONE || amount <= 0) {
            return false;
        }
        boolean leveledUp = false;
        switch (activePath) {
            case PATH_DOCTOR -> {
                if (doctorLevel < doctorMaxLevel) {
                    doctorExp += amount;
                    if (doctorExp >= expPerLevel) {
                        doctorExp -= expPerLevel;
                        setDoctorLevel(doctorLevel + 1);
                        if (doctorLevel >= doctorMaxLevel) {
                            doctorExp = 0;
                        }
                        leveledUp = true;
                    }
                }
            }
            case PATH_TECHNICIAN -> {
                if (technicianLevel < technicianMaxLevel) {
                    technicianEXP += amount;
                    if (technicianEXP >= expPerLevel) {
                        technicianEXP -= expPerLevel;
                        setTechnicianLevel(technicianLevel + 1);
                        if (technicianLevel >= technicianMaxLevel) {
                            technicianEXP = 0;
                        }
                        leveledUp = true;
                    }
                }
            }
            case PATH_KNIGHT -> {
                if (knightLevel < knightMaxLevel) {
                    knightExp += amount;
                    if (knightExp >= expPerLevel) {
                        knightExp -= expPerLevel;
                        setKnightLevel(knightLevel + 1);
                        if (knightLevel >= knightMaxLevel) {
                            knightExp = 0;
                        }
                        leveledUp = true;
                    }
                }
            }
        }
        return leveledUp;
    }

    public boolean recordThrownItem(Item item) {
        if (!isItemTrialStage() || item == null || item == Items.AIR) {
            return false;
        }
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(item);
        if (!thrownUniqueItems.add(id)) {
            return false;
        }
        addUniqueItemThrown();
        return true;
    }

    public boolean addUniqueItemThrown() {
        if (spinLearningStage != 0) {
            return false;
        }
        uniqueItemsThrown = Mth.clamp(uniqueItemsThrown + 1, 0, uniqueItemsNeeded);
        if (uniqueItemsThrown >= uniqueItemsNeeded) {
            spinLearningStage = 1;
            return true;
        }
        return false;
    }
}