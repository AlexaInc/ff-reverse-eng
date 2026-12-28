package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class P extends android.os.Binder implements android.os.IInterface {
    protected P(java.lang.String str) {
        attachInterface(this, str);
    }

    @Override // android.os.IInterface
    public android.os.IBinder asBinder() {
        return this;
    }

    protected abstract boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10);

    @Override // android.os.Binder
    public boolean onTransact(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) throws android.os.RemoteException {
        if (i9 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i9, parcel, parcel2, i10)) {
            return true;
        }
        return f(i9, parcel, parcel2, i10);
    }
}
