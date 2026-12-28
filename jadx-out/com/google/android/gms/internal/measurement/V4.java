package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class V4 implements com.google.android.gms.internal.measurement.InterfaceC1452v5 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.measurement.V4 f17603a = new com.google.android.gms.internal.measurement.V4();

    private V4() {
    }

    public static com.google.android.gms.internal.measurement.V4 c() {
        return f17603a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1452v5
    public final com.google.android.gms.internal.measurement.InterfaceC1444u5 a(java.lang.Class cls) {
        if (!com.google.android.gms.internal.measurement.Z4.class.isAssignableFrom(cls)) {
            throw new java.lang.IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (com.google.android.gms.internal.measurement.InterfaceC1444u5) com.google.android.gms.internal.measurement.Z4.m(cls.asSubclass(com.google.android.gms.internal.measurement.Z4.class)).E(3, null, null);
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1452v5
    public final boolean b(java.lang.Class cls) {
        return com.google.android.gms.internal.measurement.Z4.class.isAssignableFrom(cls);
    }
}
