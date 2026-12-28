package com.google.android.gms.internal.mlkit_vision_barcode;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import k4.C1777i;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new C1777i();

    /* renamed from: a, reason: collision with root package name */
    public int f14972a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f14973b;

    public zzah() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzah)) {
            return false;
        }
        zzah zzahVar = (zzah) obj;
        return this.f14972a == zzahVar.f14972a && AbstractC2544i.a(Boolean.valueOf(this.f14973b), Boolean.valueOf(zzahVar.f14973b));
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f14972a), Boolean.valueOf(this.f14973b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 2, this.f14972a);
        b.c(parcel, 3, this.f14973b);
        b.b(parcel, a5);
    }

    public zzah(int i5, boolean z5) {
        this.f14972a = i5;
        this.f14973b = z5;
    }
}
