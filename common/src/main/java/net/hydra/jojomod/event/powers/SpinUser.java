package net.hydra.jojomod.event.powers;

public interface SpinUser {
    boolean roundabout$hasSpin();
    void roundabout$setHasSpin(boolean hasSpin);

    int roundabout$getNerveStrikeTicks();
    void roundabout$setNerveStrikeTicks(int ticks);
    int roundabout$getNerveStrikeCooldownTicks();
    void roundabout$setNerveStrikeCooldownTicks(int ticks);
    boolean roundabout$isNerveStruck();
}
