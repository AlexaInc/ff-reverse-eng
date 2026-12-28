package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    int f15632a;

    /* renamed from: b, reason: collision with root package name */
    long f15633b;

    /* renamed from: c, reason: collision with root package name */
    long f15634c;

    /* renamed from: d, reason: collision with root package name */
    boolean f15635d;

    /* renamed from: e, reason: collision with root package name */
    long f15636e;

    /* renamed from: f, reason: collision with root package name */
    int f15637f;

    /* renamed from: g, reason: collision with root package name */
    float f15638g;

    /* renamed from: h, reason: collision with root package name */
    long f15639h;

    /* renamed from: i, reason: collision with root package name */
    boolean f15640i;

    LocationRequest(int i5, long j5, long j6, boolean z5, long j7, int i6, float f5, long j8, boolean z6) {
        this.f15632a = i5;
        this.f15633b = j5;
        this.f15634c = j6;
        this.f15635d = z5;
        this.f15636e = j7;
        this.f15637f = i6;
        this.f15638g = f5;
        this.f15639h = j8;
        this.f15640i = z6;
    }

    public long I2() {
        long j5 = this.f15639h;
        long j6 = this.f15633b;
        return j5 < j6 ? j6 : j5;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f15632a == locationRequest.f15632a && this.f15633b == locationRequest.f15633b && this.f15634c == locationRequest.f15634c && this.f15635d == locationRequest.f15635d && this.f15636e == locationRequest.f15636e && this.f15637f == locationRequest.f15637f && this.f15638g == locationRequest.f15638g && I2() == locationRequest.I2() && this.f15640i == locationRequest.f15640i) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15632a), Long.valueOf(this.f15633b), Float.valueOf(this.f15638g), Long.valueOf(this.f15639h));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        int i5 = this.f15632a;
        sb.append(i5 != 100 ? i5 != 102 ? i5 != 104 ? i5 != 105 ? "???" : "PRIORITY_NO_POWER" : "PRIORITY_LOW_POWER" : "PRIORITY_BALANCED_POWER_ACCURACY" : "PRIORITY_HIGH_ACCURACY");
        if (this.f15632a != 105) {
            sb.append(" requested=");
            sb.append(this.f15633b);
            sb.append("ms");
        }
        sb.append(" fastest=");
        sb.append(this.f15634c);
        sb.append("ms");
        if (this.f15639h > this.f15633b) {
            sb.append(" maxWait=");
            sb.append(this.f15639h);
            sb.append("ms");
        }
        if (this.f15638g > 0.0f) {
            sb.append(" smallestDisplacement=");
            sb.append(this.f15638g);
            sb.append("m");
        }
        long j5 = this.f15636e;
        if (j5 != Long.MAX_VALUE) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            sb.append(" expireIn=");
            sb.append(j5 - elapsedRealtime);
            sb.append("ms");
        }
        if (this.f15637f != Integer.MAX_VALUE) {
            sb.append(" num=");
            sb.append(this.f15637f);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15632a);
        A3.b.r(parcel, 2, this.f15633b);
        A3.b.r(parcel, 3, this.f15634c);
        A3.b.c(parcel, 4, this.f15635d);
        A3.b.r(parcel, 5, this.f15636e);
        A3.b.n(parcel, 6, this.f15637f);
        A3.b.k(parcel, 7, this.f15638g);
        A3.b.r(parcel, 8, this.f15639h);
        A3.b.c(parcel, 9, this.f15640i);
        A3.b.b(parcel, a5);
    }
}
