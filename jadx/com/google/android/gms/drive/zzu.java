package com.google.android.gms.drive;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class zzu extends AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    private volatile transient boolean f13198a = false;

    protected abstract void I2(Parcel parcel, int i5);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.p(!this.f13198a);
        this.f13198a = true;
        I2(parcel, i5);
    }
}
