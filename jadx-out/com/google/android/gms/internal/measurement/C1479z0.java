package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.z0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1479z0 extends com.google.android.gms.internal.measurement.O implements com.google.android.gms.internal.measurement.B0 {
    C1479z0(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.B0
    public final void d(android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        k(1, f9);
    }
}
