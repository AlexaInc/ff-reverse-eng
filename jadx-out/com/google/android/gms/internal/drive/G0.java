package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class G0 {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Class f16837a = a();

    private static java.lang.Class a() {
        try {
            return java.lang.Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (java.lang.ClassNotFoundException unused) {
            return null;
        }
    }

    public static com.google.android.gms.internal.drive.H0 b() {
        if (f16837a != null) {
            try {
                return c("getEmptyRegistry");
            } catch (java.lang.Exception unused) {
            }
        }
        return com.google.android.gms.internal.drive.H0.f16839c;
    }

    private static final com.google.android.gms.internal.drive.H0 c(java.lang.String str) {
        return (com.google.android.gms.internal.drive.H0) f16837a.getDeclaredMethod(str, null).invoke(null, null);
    }
}
