package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class L0 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.I0 f16890a = new com.google.android.gms.internal.drive.J0();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.I0 f16891b = a();

    private static com.google.android.gms.internal.drive.I0 a() {
        try {
            return (com.google.android.gms.internal.drive.I0) java.lang.Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    static com.google.android.gms.internal.drive.I0 b() {
        return f16890a;
    }

    static com.google.android.gms.internal.drive.I0 c() {
        com.google.android.gms.internal.drive.I0 i02 = f16891b;
        if (i02 != null) {
            return i02;
        }
        throw new java.lang.IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
