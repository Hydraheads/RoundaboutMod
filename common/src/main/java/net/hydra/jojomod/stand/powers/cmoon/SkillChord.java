package net.hydra.jojomod.stand.powers.cmoon;

public final class SkillChord {
    private boolean held, crouched, sneakUsed;
    private long pressedAt;

    public boolean update(boolean down, boolean sneak, long tick) {
        boolean first = down && !held;
        if (first) {
            pressedAt = tick;
            sneakUsed = sneak;
        }
        boolean joined = down && held && sneak && !crouched && !sneakUsed && tick >= pressedAt && tick - pressedAt <= 2;
        if (joined) sneakUsed = true;
        held = down;
        crouched = sneak;
        return first || joined;
    }

    public void reset() {
        held = crouched = sneakUsed = false;
    }
}
