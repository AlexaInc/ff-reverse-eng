package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p4.q;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new q();

    /* renamed from: a, reason: collision with root package name */
    private final int f15610a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15611b;

    /* renamed from: c, reason: collision with root package name */
    private final long f15612c;

    public ActivityTransitionEvent(int i5, int i6, long j5) {
        ActivityTransition.K2(i6);
        this.f15610a = i5;
        this.f15611b = i6;
        this.f15612c = j5;
    }

    public int I2() {
        return this.f15610a;
    }

    public long J2() {
        return this.f15612c;
    }

    public int K2() {
        return this.f15611b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.f15610a == activityTransitionEvent.f15610a && this.f15611b == activityTransitionEvent.f15611b && this.f15612c == activityTransitionEvent.f15612c;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15610a), Integer.valueOf(this.f15611b), Long.valueOf(this.f15612c));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i5 = this.f15610a;
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append("ActivityType ");
        sb2.append(i5);
        sb.append(sb2.toString());
        sb.append(" ");
        int i6 = this.f15611b;
        StringBuilder sb3 = new StringBuilder(26);
        sb3.append("TransitionType ");
        sb3.append(i6);
        sb.append(sb3.toString());
        sb.append(" ");
        long j5 = this.f15612c;
        StringBuilder sb4 = new StringBuilder(41);
        sb4.append("ElapsedRealTimeNanos ");
        sb4.append(j5);
        sb.append(sb4.toString());
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, I2());
        A3.b.n(parcel, 2, K2());
        A3.b.r(parcel, 3, J2());
        A3.b.b(parcel, a5);
    }
}
