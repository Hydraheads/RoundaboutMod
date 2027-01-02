package net.hydra.jojomod.event.cmoon;

import net.minecraft.world.InteractionResult;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public final class ForgeWorldEvents {
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void interact(PlayerInteractEvent event) {
        if (!event.isCancelable() || !WorldHooks.blocked(event.getEntity(), event.getItemStack())) return;
        event.setCancellationResult(InteractionResult.FAIL);
        event.setCanceled(true);
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void attack(AttackEntityEvent event) {
        if (WorldHooks.vanillaAttack(event.getEntity(), event.getTarget())) event.setCanceled(true);
    }

    // Forge resolves arrow collisions before the vanilla projectile hit
    @SubscribeEvent
    public void impact(ProjectileImpactEvent event) {
        if (WorldHooks.impact(event.getRayTraceResult())) {
            event.setImpactResult(ProjectileImpactEvent.ImpactResult.SKIP_ENTITY);
        }
    }
}
