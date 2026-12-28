package com.google.android.play.deku;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class d extends Binder implements IInterface {
    protected d(String str) {
        attachInterface(this, "com.google.android.play.deku.protocol.IDekuSdkController");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    protected abstract boolean f(int i5, Parcel parcel, Parcel parcel2, int i6);

    @Override // android.os.Binder
    public final boolean onTransact(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i5, parcel, parcel2, i6)) {
            return true;
        }
        return f(i5, parcel, parcel2, i6);
    }
}
