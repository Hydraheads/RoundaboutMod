package net.hydra.jojomod.event.powers.visagedata;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.event.powers.visagedata.voicedata.GiornoVoice;
import net.hydra.jojomod.event.powers.visagedata.voicedata.JotaroVoice;
import net.hydra.jojomod.event.powers.visagedata.voicedata.VoiceData;
import net.hydra.jojomod.item.ModItems;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class GiornoVisage extends VisageData {
    public GiornoVisage(LivingEntity self) {
        super(self);
    }
    public VisageData generateVisageData(LivingEntity entity){
        return new GiornoVisage(entity);
    }
    @Override
    public JojoNPC getModelNPC(LivingEntity pl){
        JojoNPC jojoNPC = ModEntities.JOTARO.create(pl.level());
        if (jojoNPC !=null){
            jojoNPC.setTrueBasis(ModItems.GIORNO_MASK.getDefaultInstance());
        }
        return jojoNPC;
    }
    @Override
    public Vec3i getHairColor(){
        return new Vec3i(248, 211, 138);
    }

    public String getSkinPath(){
        return "giorno";
    }

    @Override
    public Vector3f scale(){
        return new Vector3f(0.85F, 0.85F, 0.85F);
    }
    @Override
    public Vec3 sizeModifier(){
        return new Vec3(0.9,0.9,0.9);
    }

    @Override
    public boolean rendersGiornoHair() {
        return true;
    }

    @Override
    public boolean hasVoices(){
        return true;
    }
    @Override
    public VoiceData voiceData(LivingEntity self){
        return new GiornoVoice(self);
    }
}
