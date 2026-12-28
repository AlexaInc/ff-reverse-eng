package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class S extends O implements U {
    S(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final Bundle d(Bundle bundle) {
        Parcel f5 = f();
        Q.d(f5, bundle);
        Parcel g5 = g(1, f5);
        Bundle bundle2 = (Bundle) Q.a(g5, Bundle.CREATOR);
        g5.recycle();
        return bundle2;
    }
}
