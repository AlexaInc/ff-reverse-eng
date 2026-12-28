package com.google.android.gms.location.places;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PlaceReport extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<PlaceReport> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final int f15671a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15672b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15673c;

    /* renamed from: d, reason: collision with root package name */
    private final String f15674d;

    PlaceReport(int i5, String str, String str2, String str3) {
        this.f15671a = i5;
        this.f15672b = str;
        this.f15673c = str2;
        this.f15674d = str3;
    }

    public String I2() {
        return this.f15672b;
    }

    public String J2() {
        return this.f15673c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PlaceReport)) {
            return false;
        }
        PlaceReport placeReport = (PlaceReport) obj;
        return AbstractC2544i.a(this.f15672b, placeReport.f15672b) && AbstractC2544i.a(this.f15673c, placeReport.f15673c) && AbstractC2544i.a(this.f15674d, placeReport.f15674d);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f15672b, this.f15673c, this.f15674d);
    }

    public String toString() {
        AbstractC2544i.a c5 = AbstractC2544i.c(this);
        c5.a("placeId", this.f15672b);
        c5.a("tag", this.f15673c);
        if (!"unknown".equals(this.f15674d)) {
            c5.a("source", this.f15674d);
        }
        return c5.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, this.f15671a);
        b.w(parcel, 2, I2(), false);
        b.w(parcel, 3, J2(), false);
        b.w(parcel, 4, this.f15674d, false);
        b.b(parcel, a5);
    }
}
