package net.hydra.jojomod.networking.cmoon;

import java.util.*;

public final class VisualTimeline {
    public record Active(VisualCue cue, long began, long until) {
        public float progress(double now) {
            return (float) Math.max(0, Math.min(1, (now - began) / cue.duration()));
        }

        public float envelope(double now) {
            return (float) Math.sin(Math.PI * progress(now));
        }
    }

    private final Map<UUID, Active[]> entries = new LinkedHashMap<>();

    public void accept(VisualCue cue, long now) {
        prune(now);
        if (cue.kind() >= VisualCue.CLEAR_BASE) {
            Active[] existing = entries.get(cue.target());
            if (existing != null) existing[cue.kind() - VisualCue.CLEAR_BASE] = null;
            prune(now);
            return;
        }
        if (!entries.containsKey(cue.target()) && entries.size() >= 512)
            entries.remove(entries.keySet().iterator().next());
        Active[] a = entries.computeIfAbsent(cue.target(), id -> new Active[3]);
        a[cue.kind()] = new Active(cue, now, now + cue.duration());
    }

    public Active get(UUID id, int kind, long now) {
        Active[] a = entries.get(id);
        return a != null && a[kind] != null && a[kind].until() > now ? a[kind] : null;
    }

    public void clear() {
        entries.clear();
    }

    public int size() {
        return entries.size();
    }

    private void prune(long now) {
        entries.entrySet().removeIf(e -> Arrays.stream(e.getValue()).noneMatch(v -> v != null && v.until() > now));
    }
}
