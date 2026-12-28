package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Comparator;
import p4.t;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DetectedActivity extends AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    int f15621a;

    /* renamed from: b, reason: collision with root package name */
    int f15622b;

    /* renamed from: c, reason: collision with root package name */
    public static final Comparator f15620c = new k();

    @NonNull
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new t();

    public DetectedActivity(int i5, int i6) {
        this.f15621a = i5;
        this.f15622b = i6;
    }

    public int I2() {
        return this.f15622b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f15621a == detectedActivity.f15621a && this.f15622b == detectedActivity.f15622b) {
                return true;
            }
        }
        return false;
    }

    public int getType() {
        int i5 = this.f15621a;
        if (i5 > 22 || i5 < 0) {
            return 4;
        }
        return i5;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15621a), Integer.valueOf(this.f15622b));
    }

    public String toString() {
        int type = getType();
        String num = type != 0 ? type != 1 ? type != 2 ? type != 3 ? type != 4 ? type != 5 ? type != 7 ? type != 8 ? type != 16 ? type != 17 ? Integer.toString(type) : "IN_RAIL_VEHICLE" : "IN_ROAD_VEHICLE" : "RUNNING" : "WALKING" : "TILTING" : "UNKNOWN" : "STILL" : "ON_FOOT" : "ON_BICYCLE" : "IN_VEHICLE";
        int i5 = this.f15622b;
        StringBuilder sb = new StringBuilder(String.valueOf(num).length() + 48);
        sb.append("DetectedActivity [type=");
        sb.append(num);
        sb.append(", confidence=");
        sb.append(i5);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15621a);
        A3.b.n(parcel, 2, this.f15622b);
        A3.b.b(parcel, a5);
    }
}
