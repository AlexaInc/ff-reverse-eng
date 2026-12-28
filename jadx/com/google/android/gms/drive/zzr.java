package com.google.android.gms.drive;

import A3.b;
import J3.e;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private String f13192a;

    /* renamed from: b, reason: collision with root package name */
    private int f13193b;

    /* renamed from: c, reason: collision with root package name */
    private String f13194c;

    /* renamed from: d, reason: collision with root package name */
    private String f13195d;

    /* renamed from: e, reason: collision with root package name */
    private int f13196e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f13197f;

    public zzr(String str, int i5, String str2, String str3, int i6, boolean z5) {
        this.f13192a = str;
        this.f13193b = i5;
        this.f13194c = str2;
        this.f13195d = str3;
        this.f13196e = i6;
        this.f13197f = z5;
    }

    private static boolean I2(int i5) {
        switch (i5) {
            case 256:
            case 257:
            case 258:
                return true;
            default:
                return false;
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == zzr.class) {
            if (obj == this) {
                return true;
            }
            zzr zzrVar = (zzr) obj;
            if (AbstractC2544i.a(this.f13192a, zzrVar.f13192a) && this.f13193b == zzrVar.f13193b && this.f13196e == zzrVar.f13196e && this.f13197f == zzrVar.f13197f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13192a, Integer.valueOf(this.f13193b), Integer.valueOf(this.f13196e), Boolean.valueOf(this.f13197f));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 2, !I2(this.f13193b) ? null : this.f13192a, false);
        b.n(parcel, 3, !I2(this.f13193b) ? -1 : this.f13193b);
        b.w(parcel, 4, this.f13194c, false);
        b.w(parcel, 5, this.f13195d, false);
        int i6 = this.f13196e;
        b.n(parcel, 6, (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3) ? i6 : -1);
        b.c(parcel, 7, this.f13197f);
        b.b(parcel, a5);
    }
}
