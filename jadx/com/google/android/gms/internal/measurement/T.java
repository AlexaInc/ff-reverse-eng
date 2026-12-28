package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class T extends P implements U {
    public static U g(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return queryLocalInterface instanceof U ? (U) queryLocalInterface : new S(iBinder);
    }
}
