package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.n1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC1229n1 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.InterfaceC1223l1 f17099a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.InterfaceC1223l1 f17100b = new com.google.android.gms.internal.drive.C1226m1();

    static com.google.android.gms.internal.drive.InterfaceC1223l1 a() {
        return f17099a;
    }

    static com.google.android.gms.internal.drive.InterfaceC1223l1 b() {
        return f17100b;
    }

    private static com.google.android.gms.internal.drive.InterfaceC1223l1 c() {
        try {
            return (com.google.android.gms.internal.drive.InterfaceC1223l1) java.lang.Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }
}
