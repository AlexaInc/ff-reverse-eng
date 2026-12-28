package com.google.android.gms.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class zzu extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    private volatile transient boolean f16281a = false;

    protected abstract void I2(android.os.Parcel parcel, int i9);

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.p(!this.f16281a);
        this.f16281a = true;
        I2(parcel, i9);
    }
}
