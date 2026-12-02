package net.hydra.jojomod.event.powers.visagedata;

import net.hydra.jojomod.entity.visages.JojoNPC;
import net.hydra.jojomod.event.powers.visagedata.voicedata.VoiceData;
import net.minecraft.core.Vec3i;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class VisageData {

    public final LivingEntity self;
    public VisageData(LivingEntity self) {
        this.self = self;
    }
    public VisageData generateVisageData(LivingEntity entity){
        return new VisageData(entity);
    }
    public JojoNPC getModelNPC(LivingEntity pl){
        return null;
    }
    public Vec3 sizeModifier(){
        return new Vec3(1.0F,1.0F,1.0F);
    }
    public Vector3f scale(){
        return new Vector3f(0.9375F, 0.9375F, 0.9375F);
    }
    public Vector3f scaleHead(){
        return new Vector3f(1F, 1F, 1F);
    }
    public float getNametagHeight(){
        return 0.5f;
    }
    public boolean isCharacterVisage(){
        return true;
    }
    public boolean hasVoices(){
        return false;
    }
    public boolean isJojovein(){
        return false;
    }

    public VoiceData voiceData(LivingEntity realSelf){
        return new VoiceData(realSelf);
    }
    public Vec3i getHairColor(){
        return new Vec3i(1,1,1);
    }

    public String skinPathName;

    public String getSkinPath(){
        return null;
    }
    public boolean swapName(){
        return false;
    }
    public boolean isSlim(){
        return false;
    }

    /* I not really sure if this is really a good idea, to get a better glance look at KosakuVisage
    public void render(VisageRenderContext renderContext, HumanoidModel<LivingEntity> model, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, String path, LivingEntity entity, float xx, float yy, float zz, float partialTicks,
                       float r, float g, float b) {

    } */

    public boolean rendersBackpack() {
        return false;
    }
    public boolean rendersSpikeyHair(){
        return false;
    }
    public boolean rendersBreast(){
        return false;
    }
    public boolean rendersPonytail(){
        return false;
    }
    public boolean rendersBigHair(){
        return false;
    }
    public boolean rendersLucyHair(){
        return false;
    }
    public boolean rendersDoppioHair(){
        return false;
    }
    public boolean rendersDotHanHair(){
        return false;
    }
    public boolean rendersKakyoinHair(){
        return false;
    }
    public boolean rendersJosukeDecals(){
        return false;
    }
    public boolean rendersPolnareffDecals(){
        return false;
    }
    public boolean rendersTasselHat(){
        return false;
    }
    public boolean rendersTimHat(){
        return false;
    }
    public boolean rendersLegCloakPart(){
        return false;
    }
    public boolean rendersAvdolHairPart(){
        return false;
    }
    public boolean rendersPlayerBreastPart(){
        return false;
    }
    public boolean rendersPlayerSmallBreastPart(){
        return false;
    }
    public boolean rendersDiegoHat(){
        return false;
    }
    public boolean rendersKosakuHair(){
        return false;
    }
    public boolean rendersCioccolataHair(){
        return false;
    }
    public boolean rendersDiego2Hat(){
        return false;
    }
    public boolean rendersDiegoLegs(){
        return false;
    }
    public boolean rendersDaiyaEars(){
        return false;
    }
    public boolean rendersSandmanHair(){
        return false;
    }
    public boolean rendersGyroHat(){
        return false;
    }
    public boolean rendersAnakissHat(){return false;}
    public boolean rendersBlackmorePonytail(){
        return false;
    }
    public boolean rendersSchoolHat(){
        return false;
    }
    public boolean rendersSteelBalls(){
        return false;
    }
    public boolean rendersDaiyaFluff(){
        return false;
    }
    public boolean rendersLaemBreasts(){return false;}
    public boolean rendersLaemHolsters(){return false;}
    public boolean rendersJohnnyHat(){
        return false;
    }
    public boolean rendersSpeedwagonFoundationHat(){
        return false;
    }
    public boolean rendersBasicHat(){
        return false;
    }
    public boolean rendersSheriffHat(){
        return false;
    }
    public boolean rendersSmallBreast(){
        return false;
    }
    public boolean rendersPlayerBreast(){
        return false;
    }
    public boolean renderPolpoNose(){return false;}
    public boolean renderJohngalliaHair(){return false;}
    public boolean renderJohngalliaTie(){return false;}
    public boolean rendersArmor(){
        return false;
    }
    public boolean rendersCape(){
        return false;
    }
    public boolean rendersNorisukeHair() { return false; }
    public boolean rendersGiornoHair(){return false;}
    public boolean rendersExtraHair() {return false;}
    public boolean rendersExtraHairDetails() {return false;}
    public boolean rendersOyecomovaHat() {return false;}
    public boolean rendersMagentaCloth() {return false;}
    public boolean rendersMagentaHat() {return false;}

    public boolean rendersSkirt() {return false;}
    public boolean rendersYasuhoBreastPart(){
        return false;
    }
}
