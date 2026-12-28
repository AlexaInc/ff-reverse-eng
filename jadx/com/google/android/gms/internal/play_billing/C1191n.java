package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.play_billing.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1191n extends B {
    C1191n() {
    }

    @Override // com.google.android.gms.internal.play_billing.B
    public final long a() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
