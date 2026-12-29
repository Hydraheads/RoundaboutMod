package net.hydra.jojomod.networking;

import net.hydra.jojomod.access.IFatePlayer;
import net.hydra.jojomod.access.IPlayerEntity;
import net.hydra.jojomod.access.IPowersPlayer;
import net.hydra.jojomod.block.GamblingTableBlockEntity;
import net.hydra.jojomod.entity.ModEntities;
import net.hydra.jojomod.entity.corpses.FallenMob;
import net.hydra.jojomod.entity.zombie_minion.BaseMinion;
import net.hydra.jojomod.event.index.Corpses;
import net.hydra.jojomod.event.index.PowerIndex;
import net.hydra.jojomod.event.index.PowerTypes;
import net.hydra.jojomod.event.index.Tactics;
import net.hydra.jojomod.event.powers.StandUser;
import net.hydra.jojomod.event.powers.heaven.HeavenPlan;
import net.hydra.jojomod.fates.powers.VampiricFate;
import net.hydra.jojomod.item.*;
import net.hydra.jojomod.menu.GamblingGame;
import net.hydra.jojomod.menu.GamblingTableMenu;
import net.hydra.jojomod.powers.power_types.PunchingGeneralPowers;
import net.hydra.jojomod.sound.ModSounds;
import net.hydra.jojomod.stand.powers.PowersBadCompany;
import net.hydra.jojomod.stand.powers.PowersD4C;
import net.hydra.jojomod.stand.powers.PowersKingCrimson;
import net.hydra.jojomod.util.MainUtil;
import net.hydra.jojomod.util.S2CPacketUtil;
import net.hydra.jojomod.event.powers.DiverDownDisguiseService;
import net.hydra.jojomod.event.powers.whitesnake.disc.MemoryDiscConversionService;
import net.hydra.jojomod.event.powers.whitesnake.WhitesnakeControlInventory;
import net.hydra.jojomod.event.powers.whitesnake.WhitesnakeDisguiseService;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.zetalasis.networking.message.impl.IMessageEvent;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class ClientToServerPackets {
    public static class StandPowerPackets implements IMessageEvent {
        public enum MESSAGES {
            TryPower("try_power"),
            TryPosPower("try_pos_power"),
            TryBlockPosPower("try_block_pos_power"),
            TryHitResultPosPower("try_hit_result_pos_power"),
            TryIntPower("try_int_power"),
            TryTripleIntPower("try_triple_int_power"),
            TryPowerF("try_power_f"),
            TryPosPowerF("try_pos_power_f"),
            TryBlockPosPowerF("try_block_pos_power_f"),
            TryHitResultPosPowerF("try_hit_result_pos_power_f"),
            TryIntPowerF("try_int_power_f"),
            TryTripleIntPowerF("try_triple_int_power_f"),
            TryPowerP("try_power_p"),
            TryPosPowerP("try_pos_power_p"),
            TryBlockPosPowerP("try_block_pos_power_p"),
            TryHitResultPosPowerP("try_hit_result_pos_power_p"),
            TryIntPowerP("try_int_power_p"),
            TryTripleIntPowerP("try_triple_int_power_p"),
            IntToServer("int_to_server"),
            FloatToServer("float_to_server"),
            ByteToServer("byte_to_server"),
            SingleByteToServer("single_byte_to_server"),
            BodyBag("body_bag"),
            ModVisageConfigure("mod_visage"),
            TimeStopHovering("thread_hop_time_stop_hovering"),
            GlaiveHit("glaive_hit"),
            StandSummon("stand_summon"),
            RequestZombieFish("request_zombie_fish"),
            UpdatePilot("thread_hop_update_pilot"),
            MoveSync("thread_hop_moving_sync"),
            StandPunch("stand_punch"),
            StandBarrageHit("stand_barrage_hit"),
            PowersBarrageHit("general_powers_barrage_hit"),
            BarrageClashUpdate("barrage_clash_update"),
            Handshake("thread_hop_handshake"),
            Inventory("inventory"),
            ItemContext("item_context"),
            GuardCancel("guard_cancel"),
            ControlDataKC("control_data_kc"),
            HairColor("hair_color"),
            NailColor("nail_color"),
            WarHammer("war_hammer"),
            D4CTaskDefine("d4c_task_define"),
            D4CTaskDefine2("d4c_task_define_2"),
            FinishSucking("finish_sucking"),
            CancelSucking("cancel_sucking"),
            HandshakeCooldowns("handshake_cooldowns"),
            UpdateConfig("update_config"),
            ResetConfig("reset_config"),
            GunShot("gun_shot"),
            GunShotBalloon("gun_shot_balloon"),
            WhitesnakeDisguise("whitesnake_disguise"),
            WhitesnakeGunReload("whitesnake_gun_reload"),
            WhitesnakeMemoryDiscConversion("whitesnake_memory_disc_conversion"),
            DiverDownDisguise("diver_down_disguise"),
            GunRecoil("gun_recoil"),
            ZombieMinionTactic("zombie_minion_tactics"),
            DimensionHopD4C("thread_hop_d4c_request_dimension_hop"),
            BadCompanyFormation("bad_company_formation"),
            GamblingAction( "gambling_action ");

            public final String value;

            MESSAGES(String value)
            {
                this.value = value;
            }
        }

        public StandUser basicChecks(ServerPlayer sender){
            if (sender == null)
                throw new RuntimeException("\"sender\" was null on a C2S packet!");
            return ((StandUser)sender);
        }
        @Override
        public void INVOKE(String message, @Nullable ServerPlayer sender, Object... vargs) {
            /**Try Power Packet*/
            if (sender != null) {
                if (message.equals(MESSAGES.HandshakeCooldowns.value)) {
                    MainUtil.handShakeCooldowns(sender);
                    return;
                }
                if (HeavenPlan.locksInput(sender)) return;
                MinecraftServer server = sender.server;

                if (message.equals(MESSAGES.TryPower.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        powers.roundabout$tryPower(b, true);
                    });
                }
                /**Try Power Packet*/
                if (message.equals(MESSAGES.TryPosPower.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        Vector3f c = (Vector3f) vargs[1];
                        powers.roundabout$tryPosPower(b, true, new Vec3(c.x, c.y, c.z));
                    });
                }
                /**Try Block Pos Power Packet*/
                if (message.equals(MESSAGES.TryBlockPosPower.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        BlockPos c = (BlockPos) vargs[1];
                        powers.roundabout$tryBlockPosPower(b, true, c);
                    });
                }
                /**Try Block Pos Power Packet*/
                if (message.equals(MESSAGES.TryHitResultPosPower.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        BlockPos c = (BlockPos) vargs[1];
                        BlockHitResult d = (BlockHitResult) vargs[2];
                        powers.roundabout$tryBlockPosPower(b, true, c, d);
                    });
                }
                /**Try Power Packet*/
                if (message.equals(MESSAGES.TryIntPower.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        int c = (int) vargs[1];
                        powers.roundabout$tryIntPower(b, true, c);
                    });
                }
                /**Try Triple Int Power Packet*/
                if (message.equals(MESSAGES.TryTripleIntPower.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        int c = (int) vargs[1];
                        int d = (int) vargs[2];
                        int e = (int) vargs[3];
                        powers.roundabout$tryIntPower(b, true, c, d, e);
                    });
                }


                if (message.equals(MESSAGES.TryPowerF.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        powers.roundabout$tryPowerF(b, true);
                    });
                }
                /**Try Power Packet*/
                if (message.equals(MESSAGES.TryPosPowerF.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        Vector3f c = (Vector3f) vargs[1];
                        powers.roundabout$tryPosPowerF(b, true, new Vec3(c.x, c.y, c.z));
                    });
                }
                /**Try Block Pos Power Packet*/
                if (message.equals(MESSAGES.TryBlockPosPowerF.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        BlockPos c = (BlockPos) vargs[1];
                        powers.roundabout$tryBlockPosPowerF(b, true, c);
                    });
                }
                /**Try Block Pos Power Packet*/
                if (message.equals(MESSAGES.TryHitResultPosPowerF.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        BlockPos c = (BlockPos) vargs[1];
                        BlockHitResult d = (BlockHitResult) vargs[2];
                        powers.roundabout$tryBlockPosPowerF(b, true, c, d);
                    });
                }
                /**Try Power Packet*/
                if (message.equals(MESSAGES.TryIntPowerF.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        int c = (int) vargs[1];
                        powers.roundabout$tryIntPowerF(b, true, c);
                    });
                }
                /**Try Triple Int Power Packet*/
                if (message.equals(MESSAGES.TryTripleIntPowerF.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        int c = (int) vargs[1];
                        int d = (int) vargs[2];
                        int e = (int) vargs[3];
                        powers.roundabout$tryIntPowerF(b, true, c, d, e);
                    });
                }


                if (message.equals(MESSAGES.TryPowerP.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        powers.roundabout$tryPowerP(b, true);
                    });
                }
                /**Try Power Packet*/
                if (message.equals(MESSAGES.TryPosPowerP.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        Vector3f c = (Vector3f) vargs[1];
                        powers.roundabout$tryPosPowerP(b, true, new Vec3(c.x, c.y, c.z));
                    });
                }
                /**Try Block Pos Power Packet*/
                if (message.equals(MESSAGES.TryBlockPosPowerP.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        BlockPos c = (BlockPos) vargs[1];
                        powers.roundabout$tryBlockPosPowerP(b, true, c);
                    });
                }
                /**Try Block Pos Power Packet*/
                if (message.equals(MESSAGES.TryHitResultPosPowerP.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        BlockPos c = (BlockPos) vargs[1];
                        BlockHitResult d = (BlockHitResult) vargs[2];
                        powers.roundabout$tryBlockPosPowerP(b, true, c, d);
                    });
                }
                /**Try Power Packet*/
                if (message.equals(MESSAGES.TryIntPowerP.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        int c = (int) vargs[1];
                        powers.roundabout$tryIntPowerP(b, true, c);
                    });
                }
                /**Try Triple Int Power Packet*/
                if (message.equals(MESSAGES.TryTripleIntPowerP.value)) {
                    server.execute(() -> {
                        StandUser powers = basicChecks(sender);
                        byte b = (byte) vargs[0];
                        int c = (int) vargs[1];
                        int d = (int) vargs[2];
                        int e = (int) vargs[3];
                        powers.roundabout$tryIntPowerP(b, true, c, d, e);
                    });
                }
                /**D4C Task Recieve Packet**/
                if (message.equals(MESSAGES.D4CTaskDefine.value)) {
                    server.execute(() -> {
                        BlockPos a = (BlockPos) vargs[0];
                        BlockPos b = (BlockPos) vargs[1];
                        byte c = (byte) vargs[2];
                        if (((StandUser) sender).roundabout$getStandPowers() instanceof
                                PowersD4C pd4) {
                            pd4.receiveTaskFromServer(a,b,c);
                        }
                    });
                }
                if (message.equals(MESSAGES.D4CTaskDefine2.value)) {
                    server.execute(() -> {
                        byte c = (byte) vargs[0];
                        if (((StandUser) sender).roundabout$getStandPowers() instanceof
                                PowersD4C pd4) {
                            pd4.receiveTaskFromServer2(c);
                        }
                    });
                }

                /**War Hammer Packet*/
                if (message.equals(MESSAGES.WarHammer.value)) {
                    server.execute(() -> {
                        Vector3f a = (Vector3f) vargs[0];
                        BlockPos b = (BlockPos) vargs[1];
                        int c = (int) vargs[2];
                        ItemStack stack = sender.getMainHandItem();
                        if (stack != null && stack.getItem() instanceof WarhammerItem wi){
                            if (!sender.isCreative()) {
                                stack.hurtAndBreak(1, sender, ($$1x) ->
                                        $$1x.broadcastBreakEvent(InteractionHand.MAIN_HAND));
                            }
                            sender.level().playSound(null, b, ModSounds.HAMMER_CLINK_EVENT, SoundSource.PLAYERS,
                                    1F, (float) (0.99F+Math.random()*0.02F));
                            sender.fallDistance = 0;
                            if (c < 0) {
                                MainUtil.blockBreakParticles(sender.level(),
                                        sender.level().getBlockState(b).getBlock(),
                                        new Vec3(a.x, a.y, a.z), 100);
                            }
                        }
                    });
                }

                /**Generic int to server packet*/
                if (message.equals(MESSAGES.IntToServer.value)) {
                    server.execute(() -> {
                        basicChecks(sender);
                        byte b = (byte) vargs[0];
                        int c = (int) vargs[1];
                        MainUtil.handleIntPacketC2S(sender,c,b);
                    });
                }
                /**Generic float to server packet*/
                if (message.equals(MESSAGES.FloatToServer.value)) {
                    server.execute(() -> {
                        basicChecks(sender);
                        byte b = (byte) vargs[0];
                        float c = (float) vargs[1];
                        MainUtil.handleFloatPacketC2S(sender,c,b);
                    });
                }
                /**Generic byte to server packet*/
                if (message.equals(MESSAGES.ByteToServer.value)) {
                    server.execute(() -> {
                        basicChecks(sender);
                        byte b = (byte) vargs[0];
                        byte c = (byte) vargs[1];
                        MainUtil.handleBytePacketC2S(sender, c, b);
                    });
                }
                /**Justice Body Bag Usage Packet*/
                if (message.equals(MESSAGES.BodyBag.value)) {
                    server.execute(() -> {
                        ServerLevel world = (ServerLevel) sender.level();
                        byte context = (byte) vargs[0];
                        ItemStack stack = (ItemStack) vargs[1];
                        Vector3f vec = (Vector3f) vargs[2];
                        boolean offh = ItemStack.isSameItemSameTags(sender.getOffhandItem(),stack);
                        if (sender.getInventory().contains(stack) || offh || stack.is(ModItems.CREATIVE_BODY_BAG)) {
                            ItemStack item;
                            int zombies = 1;
                            int skeletons = 1;
                            int spiders = 1;
                            int villagers = 1;
                            int creepers = 1;
                            int phantoms = 1;
                            if (!stack.is(ModItems.CREATIVE_BODY_BAG)){
                                if (offh) {
                                    item = sender.getOffhandItem();
                                } else {
                                    item = sender.getInventory().getItem((sender.getInventory().findSlotMatchingItem(stack)));
                                }
                                CompoundTag $$1 = item.getOrCreateTagElement("bodies");
                                zombies = $$1.getInt("zombie");
                                skeletons = $$1.getInt("skeleton");
                                spiders = $$1.getInt("spider");
                                villagers = $$1.getInt("villager");
                                creepers = $$1.getInt("creeper");
                                phantoms = $$1.getInt("phantom");
                            }
                            FallenMob fm = null;
                            int yElevation = 0;
                            if (context == Corpses.ZOMBIE.id) {
                                zombies--;
                                if (zombies >= 0) {
                                    fm = ModEntities.FALLEN_ZOMBIE.create(sender.level());
                                }
                            } else if (context == Corpses.SKELETON.id) {
                                skeletons--;
                                if (skeletons >= 0) {
                                    fm = ModEntities.FALLEN_SKELETON.create(sender.level());
                                }
                            } else if (context == Corpses.SPIDER.id) {
                                spiders--;
                                if (spiders >= 0) {
                                    fm = ModEntities.FALLEN_SPIDER.create(sender.level());
                                }
                            } else if (context == Corpses.VILLAGER.id) {
                                villagers--;
                                if (villagers >= 0) {
                                    fm = ModEntities.FALLEN_VILLAGER.create(sender.level());
                                }
                            } else if (context == Corpses.CREEPER.id) {
                                creepers--;
                                if (creepers >= 0) {
                                    fm = ModEntities.FALLEN_CREEPER.create(sender.level());
                                }
                            } else if (context == Corpses.PHANTOM.id) {
                                phantoms--;
                                if (phantoms >= 0) {
                                    fm = ModEntities.FALLEN_PHANTOM.create(sender.level());
                                }
                            }

                            if (fm != null) {
                                fm.setPos(vec.x, vec.y + yElevation, vec.z);
                                fm.placer = sender;
                                fm.setPhasesFull(true);
                                PowerTypes.copyPlaneOfExisting(sender,fm);
                                fm.tickThroughPlacerStart();
                                fm.setForcedRotation(sender.getYRot() % 360);
                                fm.setYRot(sender.getYRot() % 360);
                                fm.setYBodyRot(sender.yBodyRot % 360);
                                sender.level().addFreshEntity(fm);
                                if (!stack.is(ModItems.CREATIVE_BODY_BAG)) {
                                    if (offh){
                                        item =sender.getOffhandItem();
                                    } else {
                                        item = sender.getInventory().getItem((sender.getInventory().findSlotMatchingItem(stack)));
                                    }
                                    if (!sender.isCreative()) {
                                        if (context == Corpses.ZOMBIE.id) {
                                            item.getOrCreateTagElement("bodies").putInt("zombie", zombies);
                                        } else if (context == Corpses.SKELETON.id) {
                                            item.getOrCreateTagElement("bodies").putInt("skeleton", skeletons);
                                        } else if (context == Corpses.SPIDER.id) {
                                            item.getOrCreateTagElement("bodies").putInt("spider", spiders);
                                        } else if (context == Corpses.VILLAGER.id) {
                                            item.getOrCreateTagElement("bodies").putInt("villager", villagers);
                                        } else if (context == Corpses.CREEPER.id) {
                                            item.getOrCreateTagElement("bodies").putInt("creeper", creepers);
                                        } else if (context == Corpses.PHANTOM.id) {
                                            item.getOrCreateTagElement("bodies").putInt("phantom", phantoms);
                                        }
                                    }
                                }
                            }
                        }
                    });
                }

                /**Modification visage saving after client configuration*/
                if (message.equals(MESSAGES.ModVisageConfigure.value)) {
                    server.execute(() -> {
                        byte chest = (byte) vargs[0];
                        Vector3f vec = (Vector3f) vargs[1];
                        ItemStack stack = sender.getMainHandItem();

                        if (stack.getItem() instanceof ModificationMaskItem) {
                            stack.getOrCreateTagElement("modifications").putInt("height", (int) vec.x);
                            stack.getOrCreateTagElement("modifications").putInt("width", (int) vec.y);
                            stack.getOrCreateTagElement("modifications").putInt("head", (int) vec.z);
                            stack.getOrCreateTagElement("modifications").putInt("chest", chest);
                        }
                    });
                }


                /**A single byte message to the server*/
                if (message.equals(MESSAGES.SingleByteToServer.value)) {
                    server.execute(() -> {
                        byte context = (byte) vargs[0];
                        MainUtil.handleSingleBytePacketC2S(sender, context);
                    });
                }

                /**Allows you to hover ins topped time*/
                if (message.equals(MESSAGES.TimeStopHovering.value)) {
                    server.execute(() -> {
                        boolean tsJump = (boolean) vargs[0];
                        ServerLevel level = (ServerLevel) sender.level();
                        ((StandUser) sender).roundabout$setTSJump(tsJump);
                    });
                }
                /**The glaive you use and the entity you hit with it*/
                if (message.equals(MESSAGES.GlaiveHit.value)) {
                    server.execute(() -> {
                        int target = (int) vargs[0];
                        ItemStack glaive = (ItemStack) vargs[1];
                        ServerLevel world = (ServerLevel) sender.level();

                        Entity entity = world.getEntity(target);
                        if (glaive.getItem() instanceof GlaiveItem) {
                            ((GlaiveItem)glaive.getItem()).glaiveAttack(glaive,world,sender,entity);
                        }
                    });
                }
                /**Summoning stands*/
                if (message.equals(MESSAGES.StandSummon.value)) {
                    ServerLevel world = (ServerLevel) sender.level();
                    ((StandUser) sender).roundabout$summonStand(world, false, true);
                }
                /**Updating Zombie Fish*/
                if (message.equals(MESSAGES.RequestZombieFish.value)) {
                    S2CPacketUtil.updateZombieFish(sender,((IPlayerEntity)sender).rdbt$getZombieFish());
                }
                /**Change Hair Color*/
                if (message.equals(MESSAGES.HairColor.value)) {
                    float red = (float)vargs[0];
                    float green = (float)vargs[1];
                    float blue = (float)vargs[2];
                    MainUtil.updateHairColor(sender,red,green,blue);
                }
                /**Change Nail Color*/
                if (message.equals(MESSAGES.NailColor.value)) {
                    float red = (float)vargs[0];
                    float green = (float)vargs[1];
                    float blue = (float)vargs[2];
                    MainUtil.updateNailColor(sender,red,green,blue);
                }
                /**Update Piloting Stand*/
                if (message.equals(MESSAGES.UpdatePilot.value)) {
                    float x = (float)vargs[0];
                    float y = (float)vargs[1];
                    float z = (float)vargs[2];
                    float xrot = (float)vargs[3];
                    float zrot = (float)vargs[4];
                    int ent = (int)vargs[5];
                    float velocityX = (float)vargs[6];
                    float velocityY = (float)vargs[7];
                    float velocityZ = (float)vargs[8];
                    MainUtil.handleMovePilot(x, y, z, xrot, zrot, sender, ent,
                            velocityX, velocityY, velocityZ);
                }
                /**Sync movement for stand leaning animation as you walk*/
                if (message.equals(MESSAGES.MoveSync.value)) {
                    byte forward = (byte)vargs[0];
                    byte strafe = (byte)vargs[1];
                    ((StandUser) sender).roundabout$setDI(forward, strafe);
                }
                /**Zombie Minion Tactic Switching*/
                if (message.equals(MESSAGES.ZombieMinionTactic.value)) {
                    int targetID = (int)vargs[0];
                    byte context = (byte)vargs[1];
                    Entity TE = sender.level().getEntity(targetID);
                    if (TE instanceof BaseMinion fm){
                            if (fm.controller != null && fm.controller.is(sender)) {
                                if (context == Tactics.SETHOME.id) {
                                    fm.homeSet = true;
                                    fm.setHomePosition(fm.getPosition(1f));
                                } else if (context == Tactics.SENDHOME.id){
                                    fm.goHome();
                                } else if (context == Tactics.EQUIP.id){
                                    if (fm.getBodyItem() == null || fm.getBodyItem().isEmpty()) {
                                        ItemStack plrItem = sender.getItemBySlot(EquipmentSlot.MAINHAND);
                                        ItemStack corpseItem = fm.getMainHandItem();
                                        fm.setItemSlotAndDropWhenKilled2(EquipmentSlot.MAINHAND, plrItem);
                                        sender.setItemInHand(InteractionHand.MAIN_HAND, corpseItem);
                                    }
                                } else if (context == Tactics.ROAM.id || context == Tactics.FOLLOW.id ||
                                        context == Tactics.STAY_PUT.id || context == Tactics.HOLD.id) {
                                        fm.setMovementTactic(context);
                                } else {
                                    fm.setTargetTactic(context);
                                    if (context == Tactics.PEACEFUL.id) {
                                        fm.setAggressive(false);
                                        fm.setLastHurtByPlayer(null);
                                        fm.setLastHurtByMob(null);
                                        fm.setTarget(null);
                                    }
                                }
                            }
                    }
                }
                /**Basic stand punch packet*/
                if (message.equals(MESSAGES.StandPunch.value)) {
                    int targetID = (int)vargs[0];
                    byte APP = (byte)vargs[1];
                    Entity TE = sender.level().getEntity(targetID);
                    ((StandUser) sender).roundabout$getStandPowers().setActivePowerPhase(APP);
                    ((StandUser) sender).roundabout$getStandPowers().punchImpact(TE);
                }
                /**Basic stand barrage hit packet*/
                if (message.equals(MESSAGES.StandBarrageHit.value)) {
                    int targetID = (int)vargs[0];
                    int hitNumber = (int)vargs[1];
                    Entity TE = sender.level().getEntity(targetID);
                    ((StandUser) sender).roundabout$getStandPowers().barrageImpact(TE, hitNumber);
                }
                /**Basic powers barrage hit packet*/
                if (message.equals(MESSAGES.PowersBarrageHit.value)) {
                    int targetID = (int)vargs[0];
                    int hitNumber = (int)vargs[1];
                    Entity TE = sender.level().getEntity(targetID);
                    if (((IPowersPlayer) sender).rdbt$getPowers() instanceof PunchingGeneralPowers pgp){
                        pgp.barrageImpact(TE, hitNumber);
                    }
                }
                /**Barrage Clash packet*/
                if (message.equals(MESSAGES.BarrageClashUpdate.value)) {
                    float clashProg = (float)vargs[0];
                    boolean clashDone = (boolean)vargs[1];

                    if (((StandUser) sender).roundabout$isClashing()){
                        ((StandUser) sender).roundabout$getStandPowers().setClashProgress(clashProg);
                        ((StandUser) sender).roundabout$getStandPowers().setClashDone(clashDone);
                    }
                }
                /**Handshake packet*/
                if (message.equals(MESSAGES.Handshake.value)) {
                    MainUtil.handShake(sender);
                }
                /**Update common config on the server*/
                if (message.equals(MESSAGES.UpdateConfig.value)) {
                    String path = (String)vargs[0];
                    String value = (String)vargs[1];
                    MainUtil.handleConfigUpdate(sender, path, value);
                }
                /**Reset common config on the server*/
                if (message.equals(MESSAGES.ResetConfig.value)) {
                    MainUtil.handleConfigReset(sender);
                }
                /**Sending anything in the inventory to the server*/
                if (message.equals(MESSAGES.Inventory.value)) {
                    int slotNo = (int)vargs[0];
                    ItemStack stack = (ItemStack)vargs[1];
                    byte cont = (byte)vargs[2];
                    MainUtil.handleSetCreativeModeSlot(sender, slotNo, stack, cont);
                }
                /**Generic Item packet management for the server*/
                if (message.equals(MESSAGES.ItemContext.value)) {
                    byte cont = (byte)vargs[0];
                    ItemStack stack = (ItemStack)vargs[1];
                    MainUtil.handleChangeItem(sender, cont, stack);
                }

                if (message.equals(MESSAGES.ControlDataKC.value)) {
                    boolean isBackingUp = (boolean)vargs[0];
                    boolean isMovingForward = (boolean)vargs[1];
                    boolean isSneaking = (boolean)vargs[2];
                    boolean isJumping = (boolean)vargs[3];
                    Vector3f delta = (Vector3f) vargs[4];
                    boolean isSprinting = (boolean)vargs[5];
                    boolean runaway = (boolean)vargs[6];
                    if (((StandUser)sender).roundabout$getStandPowers() instanceof PowersKingCrimson pkc){
                        pkc.isBackingUp = isBackingUp;
                        pkc.isMovingForward = isMovingForward;
                        pkc.isSneaking = isSneaking;
                        pkc.isJumping = isJumping;
                        pkc.isSprinting = isSprinting;
                        pkc.runaway = runaway;
                        pkc.delta = new Vec3(delta.x,delta.y,delta.z);
                    }
                }

                /**Release right click to stop guarding*/
                if (message.equals(MESSAGES.GuardCancel.value)) {
                    if (((StandUser) sender).roundabout$isGuardInput() || ((StandUser) sender).roundabout$isBarraging()
                            || (((IPowersPlayer)sender).rdbt$getPowers() instanceof PunchingGeneralPowers pgp &&
                            pgp.isBarraging())
                            || ((StandUser) sender).roundabout$getStandPowers().clickRelease()) {
                        if (PowerTypes.hasPowerActivelyEquipped(sender)) {
                            ((StandUser) sender).roundabout$tryPowerP(PowerIndex.NONE, true);
                        } else {
                            ((StandUser) sender).roundabout$tryPower(PowerIndex.NONE, true);
                        }
                    }
                }
                /**Release right click to stop guarding*/
                if (message.equals(MESSAGES.FinishSucking.value)) {
                    if (((IFatePlayer) sender).rdbt$getFatePowers() instanceof VampiricFate VP) {
                        VP.packetFinish();
                    }
                }
                /**Release right click to stop guarding*/
                if (message.equals(MESSAGES.CancelSucking.value)) {
                    if (((IFatePlayer) sender).rdbt$getFatePowers() instanceof VampiricFate VP) {
                        VP.packetCancel();
                    }
                }


                /**Fire the gun when left-clicking*/
                if (message.equals(MESSAGES.GunShot.value)) {
                    ItemStack itemStack = sender.getUseItem();
                    Level level = sender.level();
                    InteractionHand hand = sender.getUsedItemHand();
                    if (itemStack.getItem() instanceof FirearmItem) {
                        ((FirearmItem) itemStack.getItem()).fireBullet(level, sender, hand, false);
                    } else if (itemStack.getItem() instanceof SteelBallItem steelBall) {
                        steelBall.throwSteelBall(level, sender, hand);
                    }
                }
                if (message.equals(MESSAGES.GunShotBalloon.value)) {
                    ItemStack itemStack = sender.getUseItem();
                    Level level = sender.level();
                    InteractionHand hand = sender.getUsedItemHand();
                    if (itemStack.getItem() instanceof FirearmItem) {
                        ((FirearmItem) itemStack.getItem()).fireBullet(level, sender, hand, true);
                    }
                }
                if (message.equals(MESSAGES.WhitesnakeDisguise.value)) {
                    WhitesnakeDisguiseService.request(sender, (String) vargs[0]);
                }
                if (message.equals(MESSAGES.BadCompanyFormation.value)) {
                    if (((StandUser)sender).roundabout$getStandPowers() instanceof PowersBadCompany PBC) {
                        PBC.formationActivateServer((String) vargs[0]);
                    }
                }
                if (message.equals(MESSAGES.WhitesnakeGunReload.value)) {
                    WhitesnakeControlInventory.reload(sender);
                } else if (message.equals(MESSAGES.DiverDownDisguise.value)) {
                    DiverDownDisguiseService.request(sender, (String) vargs[0]);
                }
                if (message.equals(MESSAGES.WhitesnakeMemoryDiscConversion.value)) {
                    InteractionHand hand = (boolean) vargs[0]
                            ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                    MemoryDiscConversionService.convert(sender, hand);
                }
                /**Gambling Table Action Packet*/
                if (message.equals(MESSAGES.GamblingAction.value)) {
                    server.execute(() -> {
                        int actionId = (int) vargs[0];
                        int extraData = (int) vargs[1];
                        // find the gambling table the user is interacting with, and run handleAction
                        if (sender.containerMenu instanceof GamblingTableMenu menu) {
                            GamblingTableBlockEntity table = menu.getTable();
                            if (table != null) {
                                GamblingGame game = table.getActiveGame();
                                if (game != null) {
                                    game.handleAction(sender, actionId, extraData);
                                }
                            }
                        }
                    });
                }
            }
        }
    }
}
