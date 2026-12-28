package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class V4 implements InterfaceC1092v5 {

    /* renamed from: a, reason: collision with root package name */
    private static final V4 f14520a = new V4();

    private V4() {
    }

    public static V4 c() {
        return f14520a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1092v5
    public final InterfaceC1084u5 a(Class cls) {
        if (!Z4.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC1084u5) Z4.m(cls.asSubclass(Z4.class)).E(3, null, null);
        } catch (Exception e5) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1092v5
    public final boolean b(Class cls) {
        return Z4.class.isAssignableFrom(cls);
    }
}
