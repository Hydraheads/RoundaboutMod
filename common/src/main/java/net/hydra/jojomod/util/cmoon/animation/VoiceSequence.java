package net.hydra.jojomod.util.cmoon.animation;

public final class VoiceSequence {
    private int observed = Integer.MIN_VALUE, pending, played;
    public boolean update(int sequence, boolean remote, boolean active) {
        if (sequence != observed) {
            pending = sequence != 0 && remote && (observed != Integer.MIN_VALUE || active) ? sequence : 0;
            observed = sequence;
        }
        if (!remote || !active || pending == 0 || pending != sequence || played == sequence) return false;
        played = sequence;
        return true;
    }
}
