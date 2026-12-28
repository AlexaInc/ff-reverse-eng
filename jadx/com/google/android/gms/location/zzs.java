package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new l();

    /* renamed from: a, reason: collision with root package name */
    boolean f15689a;

    /* renamed from: b, reason: collision with root package name */
    long f15690b;

    /* renamed from: c, reason: collision with root package name */
    float f15691c;

    /* renamed from: d, reason: collision with root package name */
    long f15692d;

    /* renamed from: e, reason: collision with root package name */
    int f15693e;

    public zzs() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.f15689a == zzsVar.f15689a && this.f15690b == zzsVar.f15690b && Float.compare(this.f15691c, zzsVar.f15691c) == 0 && this.f15692d == zzsVar.f15692d && this.f15693e == zzsVar.f15693e;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Boolean.valueOf(this.f15689a), Long.valueOf(this.f15690b), Float.valueOf(this.f15691c), Long.valueOf(this.f15692d), Integer.valueOf(this.f15693e));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DeviceOrientationRequest[mShouldUseMag=");
        sb.append(this.f15689a);
        sb.append(" mMinimumSamplingPeriodMs=");
        sb.append(this.f15690b);
        sb.append(" mSmallestAngleChangeRadians=");
        sb.append(this.f15691c);
        long j5 = this.f15692d;
        if (j5 != Long.MAX_VALUE) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j5 - elapsedRealtime);
            sb.append("ms");
        }
        if (this.f15693e != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f15693e);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.c(parcel, 1, this.f15689a);
        A3.b.r(parcel, 2, this.f15690b);
        A3.b.k(parcel, 3, this.f15691c);
        A3.b.r(parcel, 4, this.f15692d);
        A3.b.n(parcel, 5, this.f15693e);
        A3.b.b(parcel, a5);
    }

    zzs(boolean z5, long j5, float f5, long j6, int i5) {
        this.f15689a = z5;
        this.f15690b = j5;
        this.f15691c = f5;
        this.f15692d = j6;
        this.f15693e = i5;
    }
}
