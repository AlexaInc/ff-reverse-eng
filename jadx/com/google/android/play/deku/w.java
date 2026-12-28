package com.google.android.play.deku;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w extends c implements IInterface {
    w(IBinder iBinder) {
        super(iBinder, "com.google.android.play.deku.protocol.IGameStateListener");
    }

    public final void k(String str, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        e.b(f5, bundle);
        g(1, f5);
    }
}
