package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p4.m;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SleepSegmentEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new m();

    /* renamed from: a, reason: collision with root package name */
    private final long f15664a;

    /* renamed from: b, reason: collision with root package name */
    private final long f15665b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15666c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15667d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15668e;

    public SleepSegmentEvent(long j5, long j6, int i5, int i6, int i7) {
        AbstractC2546k.b(j5 <= j6, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.f15664a = j5;
        this.f15665b = j6;
        this.f15666c = i5;
        this.f15667d = i6;
        this.f15668e = i7;
    }

    public long I2() {
        return this.f15665b;
    }

    public long J2() {
        return this.f15664a;
    }

    public int K2() {
        return this.f15666c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.f15664a == sleepSegmentEvent.J2() && this.f15665b == sleepSegmentEvent.I2() && this.f15666c == sleepSegmentEvent.K2() && this.f15667d == sleepSegmentEvent.f15667d && this.f15668e == sleepSegmentEvent.f15668e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(Long.valueOf(this.f15664a), Long.valueOf(this.f15665b), Integer.valueOf(this.f15666c));
    }

    public String toString() {
        long j5 = this.f15664a;
        long j6 = this.f15665b;
        int i5 = this.f15666c;
        StringBuilder sb = new StringBuilder(84);
        sb.append("startMillis=");
        sb.append(j5);
        sb.append(", endMillis=");
        sb.append(j6);
        sb.append(", status=");
        sb.append(i5);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.r(parcel, 1, J2());
        A3.b.r(parcel, 2, I2());
        A3.b.n(parcel, 3, K2());
        A3.b.n(parcel, 4, this.f15667d);
        A3.b.n(parcel, 5, this.f15668e);
        A3.b.b(parcel, a5);
    }
}
