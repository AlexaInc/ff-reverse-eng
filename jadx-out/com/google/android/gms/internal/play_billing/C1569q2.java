package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.q2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1569q2 extends java.lang.RuntimeException {
    public C1569q2(com.google.android.gms.internal.play_billing.InterfaceC1494b2 interfaceC1494b2) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final com.google.android.gms.internal.play_billing.N1 a() {
        return new com.google.android.gms.internal.play_billing.N1(getMessage());
    }
}
