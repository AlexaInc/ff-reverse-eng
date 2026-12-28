package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ActivityTransition extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransition> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    private final int f15608a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15609b;

    ActivityTransition(int i5, int i6) {
        this.f15608a = i5;
        this.f15609b = i6;
    }

    public static void K2(int i5) {
        boolean z5 = false;
        if (i5 >= 0 && i5 <= 1) {
            z5 = true;
        }
        StringBuilder sb = new StringBuilder(41);
        sb.append("Transition type ");
        sb.append(i5);
        sb.append(" is not valid.");
        AbstractC2546k.b(z5, sb.toString());
    }

    public int I2() {
        return this.f15608a;
    }

    public int J2() {
        return this.f15609b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransition)) {
            return false;
        }
        ActivityTransition activityTransition = (ActivityTransition) obj;
        return this.f15608a == activityTransition.f15608a && this.f15609b == activityTransition.f15609b;
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15608a), Integer.valueOf(this.f15609b));
    }

    public String toString() {
        int i5 = this.f15608a;
        int i6 = this.f15609b;
        StringBuilder sb = new StringBuilder(75);
        sb.append("ActivityTransition [mActivityType=");
        sb.append(i5);
        sb.append(", mTransitionType=");
        sb.append(i6);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, I2());
        A3.b.n(parcel, 2, J2());
        A3.b.b(parcel, a5);
    }
}
