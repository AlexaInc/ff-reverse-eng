package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    int f15627a;

    /* renamed from: b, reason: collision with root package name */
    int f15628b;

    /* renamed from: c, reason: collision with root package name */
    long f15629c;

    /* renamed from: d, reason: collision with root package name */
    int f15630d;

    /* renamed from: e, reason: collision with root package name */
    zzbo[] f15631e;

    LocationAvailability(int i5, int i6, int i7, long j5, zzbo[] zzboVarArr) {
        this.f15630d = i5;
        this.f15627a = i6;
        this.f15628b = i7;
        this.f15629c = j5;
        this.f15631e = zzboVarArr;
    }

    public boolean I2() {
        return this.f15630d < 1000;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f15627a == locationAvailability.f15627a && this.f15628b == locationAvailability.f15628b && this.f15629c == locationAvailability.f15629c && this.f15630d == locationAvailability.f15630d && Arrays.equals(this.f15631e, locationAvailability.f15631e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15630d), Integer.valueOf(this.f15627a), Integer.valueOf(this.f15628b), Long.valueOf(this.f15629c), this.f15631e);
    }

    public String toString() {
        boolean I22 = I2();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(I22);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15627a);
        A3.b.n(parcel, 2, this.f15628b);
        A3.b.r(parcel, 3, this.f15629c);
        A3.b.n(parcel, 4, this.f15630d);
        A3.b.z(parcel, 5, this.f15631e, i5, false);
        A3.b.b(parcel, a5);
    }
}
