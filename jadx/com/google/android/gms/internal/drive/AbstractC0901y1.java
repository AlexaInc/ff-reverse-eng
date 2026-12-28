package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.y1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0901y1 {

    /* renamed from: a, reason: collision with root package name */
    private static final InterfaceC0895w1 f14062a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC0895w1 f14063b = new C0898x1();

    static InterfaceC0895w1 a() {
        return f14062a;
    }

    static InterfaceC0895w1 b() {
        return f14063b;
    }

    private static InterfaceC0895w1 c() {
        try {
            return (InterfaceC0895w1) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
