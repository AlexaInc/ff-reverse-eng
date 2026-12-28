package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class i {
    public static boolean a(android.app.Activity activity) {
        try {
            android.content.pm.ApplicationInfo applicationInfo = activity.getPackageManager().getApplicationInfo(activity.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData.getBoolean("unity.render-outside-safearea");
            }
            return false;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(android.app.Activity activity) {
        int i9;
        if (activity == null || activity.getWindow() == null || !com.unity3d.player.PlatformSupport.PIE_SUPPORT) {
            return;
        }
        if (!com.unity3d.player.PlatformSupport.VANILLA_ICE_CREAM_SUPPORT) {
            if (!com.unity3d.player.PlatformSupport.RED_VELVET_CAKE_SUPPORT) {
                i9 = a(activity);
            } else if (!a(activity)) {
                i9 = 0;
            }
            activity.getWindow().getAttributes().layoutInDisplayCutoutMode = i9;
        }
        i9 = 3;
        activity.getWindow().getAttributes().layoutInDisplayCutoutMode = i9;
    }
}
