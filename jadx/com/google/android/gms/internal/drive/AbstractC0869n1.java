package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.n1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0869n1 {

    /* renamed from: a, reason: collision with root package name */
    private static final InterfaceC0863l1 f14016a = c();

    /* renamed from: b, reason: collision with root package name */
    private static final InterfaceC0863l1 f14017b = new C0866m1();

    static InterfaceC0863l1 a() {
        return f14016a;
    }

    static InterfaceC0863l1 b() {
        return f14017b;
    }

    private static InterfaceC0863l1 c() {
        try {
            return (InterfaceC0863l1) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
