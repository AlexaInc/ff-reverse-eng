package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MultiWindowSupport {
    private static boolean s_LastMultiWindowMode = false;

    public static boolean isInMultiWindowMode(android.app.Activity activity) {
        boolean isInMultiWindowMode;
        if (activity == null || !com.unity3d.player.PlatformSupport.NOUGAT_SUPPORT) {
            return false;
        }
        isInMultiWindowMode = activity.isInMultiWindowMode();
        return isInMultiWindowMode;
    }

    public static boolean isMultiWindowModeChangedToTrue(android.app.Activity activity) {
        return !s_LastMultiWindowMode && isInMultiWindowMode(activity);
    }

    public static void saveMultiWindowMode(android.app.Activity activity) {
        s_LastMultiWindowMode = isInMultiWindowMode(activity);
    }
}
