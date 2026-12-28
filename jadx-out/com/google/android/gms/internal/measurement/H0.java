package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class H0 extends com.google.android.gms.internal.measurement.P implements com.google.android.gms.internal.measurement.I0 {
    public H0() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 == 1) {
            java.lang.String readString = parcel.readString();
            java.lang.String readString2 = parcel.readString();
            android.os.Bundle bundle = (android.os.Bundle) com.google.android.gms.internal.measurement.Q.a(parcel, android.os.Bundle.CREATOR);
            long readLong = parcel.readLong();
            com.google.android.gms.internal.measurement.Q.c(parcel);
            w1(readString, readString2, bundle, readLong);
            parcel2.writeNoException();
        } else {
            if (i9 != 2) {
                return false;
            }
            int b9 = b();
            parcel2.writeNoException();
            parcel2.writeInt(b9);
        }
        return true;
    }
}
