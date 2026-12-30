package net.hydra.jojomod.event.cmoon;

import net.minecraftforge.event.entity.*;
import net.minecraftforge.event.entity.living.*;
import net.minecraftforge.event.entity.player.*;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class ForgeWorldEvents {
    private final WorldHooks hooks = new WorldHooks();

    @SubscribeEvent
    public void logout(PlayerEvent.PlayerLoggedOutEvent event) { hooks.logout(event.getEntity()); }

    @SubscribeEvent
    public void dimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        hooks.dimension(event.getEntity());
    }

    @SubscribeEvent
    public void death(LivingDeathEvent event) { hooks.death(event.getEntity()); }

    @SubscribeEvent
    public void stop(ServerStoppingEvent event) { hooks.stop(event.getServer()); }

    @SubscribeEvent
    public void join(EntityJoinLevelEvent event) {
        hooks.join(event.getEntity(), event.getLevel().isClientSide);
    }

    @SubscribeEvent
    public void leave(EntityLeaveLevelEvent event) {
        hooks.leave(event.getEntity(), event.getLevel().isClientSide);
    }

    @SubscribeEvent
    public void removed(MobEffectEvent.Remove event) {
        hooks.removed(event.getEntity(), event.getEffect(), event.getEffectInstance());
    }

    @SubscribeEvent
    public void knockback(LivingKnockBackEvent event) {
        if (hooks.knockback(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent
    public void interact(PlayerInteractEvent event) {
        if (event.isCancelable() && hooks.interact(event.getEntity())) event.setCanceled(true);
    }

    @SubscribeEvent
    public void vanillaAttack(AttackEntityEvent event) {
        if (hooks.vanillaAttack(event.getEntity(), event.getTarget())) event.setCanceled(true);
    }

    @SubscribeEvent
    public void startItem(LivingEntityUseItemEvent.Start event) {
        if (hooks.startItem(event.getEntity(), event.getItem())) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void markTarget(LivingAttackEvent event) {
        if (hooks.markTarget(event.getEntity(), event.getSource())) event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public void attacked(LivingAttackEvent event) {
        if (hooks.attacked(event.getEntity(), event.getSource())) event.setCanceled(true);
    }

    @SubscribeEvent
    public void impact(ProjectileImpactEvent event) {
        if (hooks.impact(event.getRayTraceResult())) event.setCanceled(true);
    }

    @SubscribeEvent
    public void fall(LivingFallEvent event) {
        if (hooks.preventFallDamage(event.getEntity())) event.setDamageMultiplier(0);
    }

    @SubscribeEvent
    public void tick(LivingEvent.LivingTickEvent event) { hooks.tick(event.getEntity()); }
}
