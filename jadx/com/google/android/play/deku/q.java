package com.google.android.play.deku;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class q extends d implements r {
    public static r g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.deku.protocol.IDekuBrokerService");
        return queryLocalInterface instanceof r ? (r) queryLocalInterface : new p(iBinder);
    }
}
