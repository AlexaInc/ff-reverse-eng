package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class s {
    public static boolean a(android.content.Context context, int i9) {
        if (!b(context, i9, "com.google.android.gms")) {
            return false;
        }
        try {
            return com.google.android.gms.common.C1183m.a(context).b(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            if (!android.util.Log.isLoggable("UidVerifier", 3)) {
                return false;
            }
            android.util.Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            return false;
        }
    }

    public static boolean b(android.content.Context context, int i9, java.lang.String str) {
        return I3.e.a(context).g(i9, str);
    }
}
