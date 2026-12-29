package net.hydra.jojomod.event.powers.heaven;

import net.minecraft.world.item.ItemStack;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.UUID;

public final class HeavenPassword {
    public static final int MAX_LENGTH = 50;
    private static final int LYRIC_LENGTH = 20;
    public static final String LOCK_TAG = "HeavenPasswordLock";
    public static final String LYRIC_TAG = "HeavenPasswordLyric";

    private HeavenPassword() {}

    public static String lock(String password) {
        if (password.isEmpty()) {
            return "";
        }
        String salt = UUID.randomUUID().toString();
        return salt + ":" + DigestUtils.sha256Hex(salt + ":" + password);
    }

    public static boolean matches(String lock, String password) {
        if (password.isEmpty() || password.length() > MAX_LENGTH) {
            return false;
        }
        int separator = lock.indexOf(':');
        if (separator <= 0) {
            return false;
        }
        String salt = lock.substring(0, separator);
        String expected = lock.substring(separator + 1);
        return expected.equals(DigestUtils.sha256Hex(salt + ":" + password));
    }

    public static String lyric(ItemStack baby) {
        return baby.getTag() == null ? "" : baby.getTag().getString(LYRIC_TAG);
    }

    public static void setLyric(ItemStack baby, String password) {
        if (!password.isEmpty()) {
            String lyric = password.codePointCount(0, password.length()) <= LYRIC_LENGTH ? password
                    : password.substring(0, password.offsetByCodePoints(0, LYRIC_LENGTH)) + "…";
            baby.getOrCreateTag().putString(LYRIC_TAG, lyric);
        }
    }
}
