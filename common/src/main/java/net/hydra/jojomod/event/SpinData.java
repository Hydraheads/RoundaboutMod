package net.hydra.jojomod.event;


import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

public class SpinData {

    public int spinLearningStage = -1;
    public int uniqueItemsThrown = 0;
    public int uniqueItemsNeeded = 10;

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
