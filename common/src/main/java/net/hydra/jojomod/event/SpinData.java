package net.hydra.jojomod.event;


import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.HashSet;
import java.util.Set;

public class SpinData {

    public int spinLearningStage = -1;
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
