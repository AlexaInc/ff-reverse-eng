package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzqb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzqb> CREATOR = new c6();

    /* renamed from: a, reason: collision with root package name */
    public final int f16735a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16736b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16737c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f16738d;

    /* renamed from: e, reason: collision with root package name */
    public final String f16739e;

    /* renamed from: f, reason: collision with root package name */
    public final String f16740f;

    /* renamed from: g, reason: collision with root package name */
    public final Double f16741g;

    zzqb(int i5, String str, long j5, Long l5, Float f5, String str2, String str3, Double d5) {
        this.f16735a = i5;
        this.f16736b = str;
        this.f16737c = j5;
        this.f16738d = l5;
        this.f16741g = i5 == 1 ? f5 != null ? Double.valueOf(f5.doubleValue()) : null : d5;
        this.f16739e = str2;
        this.f16740f = str3;
    }

    public final Object I2() {
        Long l5 = this.f16738d;
        if (l5 != null) {
            return l5;
        }
        Double d5 = this.f16741g;
        if (d5 != null) {
            return d5;
        }
        String str = this.f16739e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        c6.a(this, parcel, i5);
    }

    zzqb(d6 d6Var) {
        this(d6Var.f16154c, d6Var.f16155d, d6Var.f16156e, d6Var.f16153b);
    }

    zzqb(String str, long j5, Object obj, String str2) {
        AbstractC2546k.f(str);
        this.f16735a = 2;
        this.f16736b = str;
        this.f16737c = j5;
        this.f16740f = str2;
        if (obj == null) {
            this.f16738d = null;
            this.f16741g = null;
            this.f16739e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f16738d = (Long) obj;
            this.f16741g = null;
            this.f16739e = null;
        } else if (obj instanceof String) {
            this.f16738d = null;
            this.f16741g = null;
            this.f16739e = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f16738d = null;
                this.f16741g = (Double) obj;
                this.f16739e = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
