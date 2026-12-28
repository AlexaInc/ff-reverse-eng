package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new v();

    /* renamed from: a, reason: collision with root package name */
    private final String f12649a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12650b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12651c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12652d;

    public Feature(String str, int i5, long j5, boolean z5) {
        this.f12649a = str;
        this.f12650b = i5;
        this.f12651c = j5;
        this.f12652d = z5;
    }

    public boolean I2() {
        return this.f12652d;
    }

    public long J2() {
        long j5 = this.f12651c;
        return j5 == -1 ? this.f12650b : j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (AbstractC2544i.a(getName(), feature.getName()) && J2() == feature.J2() && I2() == feature.I2()) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.f12649a;
    }

    public final int hashCode() {
        return AbstractC2544i.b(getName(), Long.valueOf(J2()), Boolean.valueOf(I2()));
    }

    public final String toString() {
        AbstractC2544i.a c5 = AbstractC2544i.c(this);
        c5.a("name", getName());
        c5.a("version", Long.valueOf(J2()));
        c5.a("is_fully_rolled_out", Boolean.valueOf(I2()));
        return c5.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, getName(), false);
        A3.b.n(parcel, 2, this.f12650b);
        A3.b.r(parcel, 3, J2());
        A3.b.c(parcel, 4, I2());
        A3.b.b(parcel, a5);
    }

    public Feature(String str, long j5) {
        this(str, -1, j5, false);
    }
}
