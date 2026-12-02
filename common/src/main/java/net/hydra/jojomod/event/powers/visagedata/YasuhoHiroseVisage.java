package net.hydra.jojomod.event.powers.visagedata;

import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.item.ModItems;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3f;

public class YasuhoHiroseVisage extends VisageData {
    public YasuhoHiroseVisage(LivingEntity self) {
        super(self);
    }
    public VisageData generateVisageData(LivingEntity entity){
        return new YasuhoHiroseVisage(entity);
    }
    @Override
    public JojoNPC getModelNPC(LivingEntity pl){
        JojoNPC jojoNPC = ModEntities.JOTARO.create(pl.level());
        if (jojoNPC !=null){
            jojoNPC.setTrueBasis(ModItems.YASUHO_HIROSE_MASK.getDefaultInstance());
        }
        return jojoNPC;
    }
    @Override
    public Vec3i getHairColor(){
        return new Vec3i(251,152,199);
    }
    @Override
    public boolean isSlim(){
        return true;
    }
    @Override
    public Vector3f scale(){
        return new Vector3f(0.951F, 0.951F, 0.951F);
    }

    public String getSkinPath(){
        return "yasuho_hirose";
    }

    public boolean rendersBreast(){
        return true;
    }
    public boolean rendersSkirt() {return true;}
    public boolean rendersYasuhoHair() {return true;}
}
