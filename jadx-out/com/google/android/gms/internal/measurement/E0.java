package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class E0 extends com.google.android.gms.internal.measurement.P implements com.google.android.gms.internal.measurement.F0 {
    public E0() {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean f(int i9, android.os.Parcel parcel, android.os.Parcel parcel2, int i10) {
        if (i9 != 2) {
            return false;
        }
        b();
        return true;
    }
}
