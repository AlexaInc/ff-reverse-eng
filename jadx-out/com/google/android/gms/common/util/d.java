package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {
    public static int a(android.content.Context context, java.lang.String str) {
        android.content.pm.ApplicationInfo applicationInfo;
        android.os.Bundle bundle;
        android.content.pm.PackageInfo b9 = b(context, str);
        if (b9 == null || (applicationInfo = b9.applicationInfo) == null || (bundle = applicationInfo.metaData) == null) {
            return -1;
        }
        return bundle.getInt("com.google.android.gms.version", -1);
    }

    public static android.content.pm.PackageInfo b(android.content.Context context, java.lang.String str) {
        try {
            return I3.e.a(context).e(str, 128);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
