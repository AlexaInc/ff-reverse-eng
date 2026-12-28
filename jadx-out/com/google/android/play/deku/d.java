package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d extends android.os.Binder implements android.os.IInterface {
    protected d(java.lang.String str) {
        attachInterface(this, "com.google.android.play.deku.protocol.IDekuSdkController");
    }

    @Override // android.os.IInterface
    public final android.os.IBinder asBinder() {
        return this;
    }

    protected abstract boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10);

    @Override // android.os.Binder
    public final boolean onTransact(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i9, parcel, parcel2, i10)) {
            return true;
        }
        return f(i9, parcel, parcel2, i10);
    }
}
