package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class H0 extends P implements I0 {
    public H0() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i5, Parcel parcel, Parcel parcel2, int i6) {
        if (i5 == 1) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            Bundle bundle = (Bundle) Q.a(parcel, Bundle.CREATOR);
            long readLong = parcel.readLong();
            Q.c(parcel);
            w1(readString, readString2, bundle, readLong);
            parcel2.writeNoException();
        } else {
            if (i5 != 2) {
                return false;
            }
            int b5 = b();
            parcel2.writeNoException();
            parcel2.writeInt(b5);
        }
        return true;
    }
}
