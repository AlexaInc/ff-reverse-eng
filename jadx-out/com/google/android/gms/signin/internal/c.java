package com.google.android.gms.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c extends d4.AbstractC1900a implements android.os.IInterface {
    c(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void M1(com.google.android.gms.signin.internal.zai zaiVar, t4.InterfaceC3289c interfaceC3289c) {
        android.os.Parcel f9 = f();
        d4.c.c(f9, zaiVar);
        d4.c.d(f9, interfaceC3289c);
        g(12, f9);
    }
}
