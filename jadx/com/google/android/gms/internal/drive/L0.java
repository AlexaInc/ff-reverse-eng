package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class L0 {

    /* renamed from: a, reason: collision with root package name */
    private static final I0 f13807a = new J0();

    /* renamed from: b, reason: collision with root package name */
    private static final I0 f13808b = a();

    private static I0 a() {
        try {
            return (I0) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    static I0 b() {
        return f13807a;
    }

    static I0 c() {
        I0 i02 = f13808b;
        if (i02 != null) {
            return i02;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
