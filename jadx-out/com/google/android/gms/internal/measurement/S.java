package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class S extends com.google.android.gms.internal.measurement.O implements com.google.android.gms.internal.measurement.U {
    S(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final android.os.Bundle d(android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        com.google.android.gms.internal.measurement.Q.d(f9, bundle);
        android.os.Parcel g9 = g(1, f9);
        android.os.Bundle bundle2 = (android.os.Bundle) com.google.android.gms.internal.measurement.Q.a(g9, android.os.Bundle.CREATOR);
        g9.recycle();
        return bundle2;
    }
}
