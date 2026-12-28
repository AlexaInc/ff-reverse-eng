package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class G0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Class f13754a = a();

    private static Class a() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static H0 b() {
        if (f13754a != null) {
            try {
                return c("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return H0.f13756c;
    }

    private static final H0 c(String str) {
        return (H0) f13754a.getDeclaredMethod(str, null).invoke(null, null);
    }
}
