package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class C1 implements com.google.android.gms.internal.play_billing.Z1 {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.C1 f18283a = new com.google.android.gms.internal.play_billing.C1();

    private C1() {
    }

    public static com.google.android.gms.internal.play_billing.C1 c() {
        return f18283a;
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final com.google.android.gms.internal.play_billing.Y1 a(java.lang.Class cls) {
        if (!com.google.android.gms.internal.play_billing.F1.class.isAssignableFrom(cls)) {
            throw new java.lang.IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (com.google.android.gms.internal.play_billing.Y1) com.google.android.gms.internal.play_billing.F1.q(cls.asSubclass(com.google.android.gms.internal.play_billing.F1.class)).i(3, null, null);
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.Z1
    public final boolean b(java.lang.Class cls) {
        return com.google.android.gms.internal.play_billing.F1.class.isAssignableFrom(cls);
    }
}
