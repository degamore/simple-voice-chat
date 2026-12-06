package de.maxhenkel.voicechat.voice.client;

/**
 * Client-side only toggle that silences incoming group audio.
 * Not persisted and not networked: defaults to OFF (vanilla behavior).
 */
public class GroupMute {

    private static volatile boolean muted = false;

    public static boolean isMuted() {
        return muted;
    }

    public static void setMuted(boolean value) {
        muted = value;
    }

    public static boolean toggle() {
        muted = !muted;
        return muted;
    }

}
