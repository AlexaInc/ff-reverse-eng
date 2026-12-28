package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.y1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1261y1 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.InterfaceC1255w1 f17145a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.InterfaceC1255w1 f17146b = new com.google.android.gms.internal.drive.C1258x1();

    static com.google.android.gms.internal.drive.InterfaceC1255w1 a() {
        return f17145a;
    }

    static com.google.android.gms.internal.drive.InterfaceC1255w1 b() {
        return f17146b;
    }

    private static com.google.android.gms.internal.drive.InterfaceC1255w1 c() {
        try {
            return (com.google.android.gms.internal.drive.InterfaceC1255w1) java.lang.Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
