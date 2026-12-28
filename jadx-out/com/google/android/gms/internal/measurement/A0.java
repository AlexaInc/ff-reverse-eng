package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class A0 extends com.google.android.gms.internal.measurement.P implements com.google.android.gms.internal.measurement.B0 {
    public A0() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 1) {
            return false;
        }
        android.os.Bundle bundle = (android.os.Bundle) com.google.android.gms.internal.measurement.Q.a(parcel, android.os.Bundle.CREATOR);
        com.google.android.gms.internal.measurement.Q.c(parcel);
        d(bundle);
        parcel2.writeNoException();
        return true;
    }
}
