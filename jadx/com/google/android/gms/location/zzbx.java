package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import p4.o;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbx> CREATOR = new o();

    /* renamed from: a, reason: collision with root package name */
    private final int f15685a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15686b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15687c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15688d;

    public zzbx(int i5, int i6, int i7, int i8) {
        AbstractC2546k.q(i5 >= 0 && i5 <= 23, "Start hour must be in range [0, 23].");
        AbstractC2546k.q(i6 >= 0 && i6 <= 59, "Start minute must be in range [0, 59].");
        AbstractC2546k.q(i7 >= 0 && i7 <= 23, "End hour must be in range [0, 23].");
        AbstractC2546k.q(i8 >= 0 && i8 <= 59, "End minute must be in range [0, 59].");
        AbstractC2546k.q(((i5 + i6) + i7) + i8 > 0, "Parameters can't be all 0.");
        this.f15685a = i5;
        this.f15686b = i6;
        this.f15687c = i7;
        this.f15688d = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbx)) {
            return false;
        }
        zzbx zzbxVar = (zzbx) obj;
        return this.f15685a == zzbxVar.f15685a && this.f15686b == zzbxVar.f15686b && this.f15687c == zzbxVar.f15687c && this.f15688d == zzbxVar.f15688d;
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f15685a), Integer.valueOf(this.f15686b), Integer.valueOf(this.f15687c), Integer.valueOf(this.f15688d));
    }

    public final String toString() {
        int i5 = this.f15685a;
        int i6 = this.f15686b;
        int i7 = this.f15687c;
        int i8 = this.f15688d;
        StringBuilder sb = new StringBuilder(117);
        sb.append("UserPreferredSleepWindow [startHour=");
        sb.append(i5);
        sb.append(", startMinute=");
        sb.append(i6);
        sb.append(", endHour=");
        sb.append(i7);
        sb.append(", endMinute=");
        sb.append(i8);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        AbstractC2546k.l(parcel);
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15685a);
        A3.b.n(parcel, 2, this.f15686b);
        A3.b.n(parcel, 3, this.f15687c);
        A3.b.n(parcel, 4, this.f15688d);
        A3.b.b(parcel, a5);
    }
}
