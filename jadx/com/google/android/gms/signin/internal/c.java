package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import d4.AbstractC1459a;
import t4.InterfaceC2400c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c extends AbstractC1459a implements IInterface {
    c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void M1(zai zaiVar, InterfaceC2400c interfaceC2400c) {
        Parcel f5 = f();
        d4.c.c(f5, zaiVar);
        d4.c.d(f5, interfaceC2400c);
        g(12, f5);
    }
}
