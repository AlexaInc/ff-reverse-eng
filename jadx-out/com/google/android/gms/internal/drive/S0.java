package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class S0 implements com.google.android.gms.internal.drive.InterfaceC1235p1 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.drive.S0 f16974a = new com.google.android.gms.internal.drive.S0();

    private S0() {
    }

    public static com.google.android.gms.internal.drive.S0 c() {
        return f16974a;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1235p1
    public final boolean a(java.lang.Class cls) {
        return com.google.android.gms.internal.drive.T0.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1235p1
    public final com.google.android.gms.internal.drive.InterfaceC1232o1 b(java.lang.Class cls) {
        if (!com.google.android.gms.internal.drive.T0.class.isAssignableFrom(cls)) {
            java.lang.String name = cls.getName();
            throw new java.lang.IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new java.lang.String("Unsupported message type: "));
        }
        try {
            return (com.google.android.gms.internal.drive.InterfaceC1232o1) com.google.android.gms.internal.drive.T0.r(cls.asSubclass(com.google.android.gms.internal.drive.T0.class)).i(com.google.android.gms.internal.drive.T0.c.f16982c, null, null);
        } catch (java.lang.Exception e9) {
            java.lang.String name2 = cls.getName();
            throw new java.lang.RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new java.lang.String("Unable to get message info for "), e9);
        }
    }
}
