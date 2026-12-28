package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.GoogleApiAvailabilityLight;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J2 {

    /* renamed from: a, reason: collision with root package name */
    final X2 f15841a;

    J2(W5 w5) {
        this.f15841a = w5.M0();
    }

    final boolean a() {
        try {
            X2 x22 = this.f15841a;
            I3.d a5 = I3.e.a(x22.c());
            if (a5 != null) {
                return a5.e(GoogleApiAvailabilityLight.GOOGLE_PLAY_STORE_PACKAGE, 128).versionCode >= 80837300;
            }
            x22.b().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e5) {
            this.f15841a.b().v().b("Failed to retrieve Play Store version for Install Referrer", e5);
            return false;
        }
    }
}
