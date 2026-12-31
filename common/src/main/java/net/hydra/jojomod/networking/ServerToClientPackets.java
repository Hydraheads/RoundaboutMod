package net.hydra.jojomod.networking;

import net.hydra.jojomod.client.ClientUtil;
import net.hydra.jojomod.util.MainUtil;
import net.minecraft.server.level.ServerPlayer;
import net.zetalasis.networking.message.impl.IMessageEvent;
import net.zetalasis.networking.packet.api.args.s2c.PacketArgsS2C;
import org.jetbrains.annotations.Nullable;

public class ServerToClientPackets {

    public static class S2CPackets implements IMessageEvent {
        public enum MESSAGES {
            Rewind("rewind"),
            FullBlip("full_blip"),
            Interpolate("unskip_interpolation"),
            Chrono("chrono_vision_player"),
            MANDOM_PENALTY("mandom_penalty"),
            TRUE_INVISIBILITY("invis"),
            MANHATTAN_INVISIBILITY("manhattan_invis"),
            SyncDaze("sync_daze"),
            SyncGuard("sync_guard"),
            SyncWhitesnakeDisc("sync_whitesnake_disc"),
            MusicDisc("music_disc"),
            UpdateBarrageClash("update_barrage_clash_s2c"),
            SendConfig("send_config"),
            PlaySound("play_sound"),
            StopSound("stop_sound"),
            Blip("blip"),
            Blip2("blip2"),
            SyncCooldown("sync_cooldown"),
            SyncCooldownMax("sync_cooldown_max"),
            SyncActivePower("sync_active_power"),
            SyncActivePowerFate("sync_active_power_fate"),
            SyncActivePowerPowers("sync_active_power_powers"),
            SyncPowerInventory("sync_power_inventory"),
            IntPowerData("int_power_data"),
            IntToClient("generic_int_to_client"),
            DoubleIntToClient("generic_double_int_to_client"),
            SimpleByteToClient("simple_byte_to_client"),
            ByteBundleToClient("byte_bundle_to_client"),
            AddTSEntity("add_ts_entity"),
            RemoveTSEntity("remove_ts_entity"),
            AddTAEntity("add_ta_entity"),
            RemoveTAEntity("remove_ta_entity"),
            AddPCEntity("add_pc_entity"),
            RemovePCEntity("remove_pc_entity"),
            ResumeTileEntityTS("resume_tile_ent_ts"),
            EjectPRunning("eject_p_running"),
            HeelExtend("heel_extend"),
            RefreshAllCooldowns("refresh_cooldowns"),
            AffirmAllCooldowns("affirm_cooldown_sync"),
            CreamUpdateTimer("cream_update_timer"),
            CreamUpdateTransformTimer("cream_update_transform_timer"),
            CreamUpdateTransformDirection("cream_update_transform_direction"),
            VampireMessage("vampire_message"),
            UpdateVampireData("update_vampire_data"),
            UpdateVampireData2("update_vampire_data_2"),
            UpdateVampireData3("update_vampire_data_3"),
            ZombieFish("zombie_fish"),
            GunRecoil("gun_recoil"),
            BulletLandingSound("bullet_landing_sound"),
            SyncPossessor("sync_possessor"),
            ShatterIce("shatter_ice"),
            SyncPalmRead("sync_palm_read"),
            SyncAllies("sync_allies"),
            SyncMoldRange("sync_mold_range"),
            SyncMoldDuration("sync_mold_duration"),
            SyncGdArms("SyncGdArms"),
            SyncPurpleHazePods("sync_purple_haze_pods"),
            AddEpitaph("add_epitaph"),
            ClearEpitaph("clear_epitaph"),
            SendSafeSound("send_safe_sound"),
            SendSafeSound2("send_safe_sound_2"),
            SendSafeParticle("send_safe_particle"),
            SyncGamblingState( "sync_gambling_state "),
            SyncKqInflaton("sync_kq_inflation"),
            KnAddItemContainer("kn_add_item_container"),
            KnRemoveItemContainer("kn_remove_item_container"),
            StartRTZ("start_rtz"),
            UpdateSpinData("update_spin_data"),
            OzonBabyPhantom("ozon_baby_phantom"),
            UpdateHallowedData("update_hallowed_data"),
            CreateDynamicWorld("create_dynamic_world"),
            DeleteDynamicWorld("delete_dynamic_world");



            public final String value;

            MESSAGES(String value)
            {
                this.value = value;
            }
        }

        @Override
        public void INVOKE(String message, @Nullable ServerPlayer sender, Object... vargs) {
            if (MainUtil.isClient()) {
                /**Try Power Packet*/
                ClientUtil.handleGeneralPackets(message,vargs);
            }
        }
        public void INVOKE_2(String message, @Nullable ServerPlayer sender, PacketArgsS2C args, Object... vargs) {
            if (MainUtil.isClient()) {
                /**Try Power Packet*/
                ClientUtil.handleGeneralPackets2(message,args,vargs);
            }
        }
    }
}
