package com.google.android.gms.common.moduleinstall;

import A3.b;
import D3.e;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f12952a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12953b;

    public ModuleAvailabilityResponse(boolean z5, int i5) {
        this.f12952a = z5;
        this.f12953b = i5;
    }

    public boolean I2() {
        return this.f12952a;
    }

    public int J2() {
        return this.f12953b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.c(parcel, 1, I2());
        b.n(parcel, 2, J2());
        b.b(parcel, a5);
    }
}
