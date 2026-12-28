package com.google.android.gms.common.moduleinstall;

import A3.b;
import D3.h;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new h();

    /* renamed from: a, reason: collision with root package name */
    private final int f12955a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12956b;

    public ModuleInstallResponse(int i5) {
        this(i5, false);
    }

    public int I2() {
        return this.f12955a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, I2());
        b.c(parcel, 2, this.f12956b);
        b.b(parcel, a5);
    }

    public ModuleInstallResponse(int i5, boolean z5) {
        this.f12955a = i5;
        this.f12956b = z5;
    }
}
