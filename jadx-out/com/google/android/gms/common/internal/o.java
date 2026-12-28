package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class o implements z3.InterfaceC3515g {

    /* renamed from: g, reason: collision with root package name */
    private final android.os.IBinder f15996g;

    o(android.os.IBinder iBinder) {
        this.f15996g = iBinder;
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this.f15996g;
    }

    @Override // z3.InterfaceC3515g
    public final void o1(z3.InterfaceC3514f interfaceC3514f, com.google.android.gms.common.internal.GetServiceRequest getServiceRequest) {
        android.os.Parcel obtain = android.os.Parcel.obtain();
        android.os.Parcel obtain2 = android.os.Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(interfaceC3514f != null ? interfaceC3514f.asBinder() : null);
            if (getServiceRequest != null) {
                obtain.writeInt(1);
                com.google.android.gms.common.internal.z.a(getServiceRequest, obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f15996g.transact(46, obtain, obtain2, 0);
            obtain2.readException();
            obtain2.recycle();
            obtain.recycle();
        } catch (java.lang.Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }
}
