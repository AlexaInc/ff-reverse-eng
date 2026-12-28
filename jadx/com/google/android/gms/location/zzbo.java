package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbo> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    public final int f15678a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15679b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15680c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15681d;

    zzbo(int i5, int i6, long j5, long j6) {
        this.f15678a = i5;
        this.f15679b = i6;
        this.f15680c = j5;
        this.f15681d = j6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbo) {
            zzbo zzboVar = (zzbo) obj;
            if (this.f15678a == zzboVar.f15678a && this.f15679b == zzboVar.f15679b && this.f15680c == zzboVar.f15680c && this.f15681d == zzboVar.f15681d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15679b), Integer.valueOf(this.f15678a), Long.valueOf(this.f15681d), Long.valueOf(this.f15680c));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f15678a + " Cell status: " + this.f15679b + " elapsed time NS: " + this.f15681d + " system time ms: " + this.f15680c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15678a);
        A3.b.n(parcel, 2, this.f15679b);
        A3.b.r(parcel, 3, this.f15680c);
        A3.b.r(parcel, 4, this.f15681d);
        A3.b.b(parcel, a5);
    }
}
