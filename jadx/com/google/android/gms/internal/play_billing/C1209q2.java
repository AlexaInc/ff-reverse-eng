package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.q2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1209q2 extends RuntimeException {
    public C1209q2(InterfaceC1134b2 interfaceC1134b2) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final N1 a() {
        return new N1(getMessage());
    }
}
