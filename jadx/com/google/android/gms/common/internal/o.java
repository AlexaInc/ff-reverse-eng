package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import z3.InterfaceC2541f;
import z3.InterfaceC2542g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class o implements InterfaceC2542g {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f12913g;

    o(IBinder iBinder) {
        this.f12913g = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f12913g;
    }

    @Override // z3.InterfaceC2542g
    public final void o1(InterfaceC2541f interfaceC2541f, GetServiceRequest getServiceRequest) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(interfaceC2541f != null ? interfaceC2541f.asBinder() : null);
            if (getServiceRequest != null) {
                obtain.writeInt(1);
                z.a(getServiceRequest, obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f12913g.transact(46, obtain, obtain2, 0);
            obtain2.readException();
            obtain2.recycle();
            obtain.recycle();
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }
}
