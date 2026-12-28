package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzqb extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzqb> CREATOR = new com.google.android.gms.measurement.internal.c6();

    /* renamed from: a, reason: collision with root package name */
    public final int f19818a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f19819b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19820c;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.Long f19821d;

    /* renamed from: e, reason: collision with root package name */
    public final java.lang.String f19822e;

    /* renamed from: f, reason: collision with root package name */
    public final java.lang.String f19823f;

    /* renamed from: g, reason: collision with root package name */
    public final java.lang.Double f19824g;

    zzqb(int i9, java.lang.String str, long j9, java.lang.Long l9, java.lang.Float f9, java.lang.String str2, java.lang.String str3, java.lang.Double d9) {
        this.f19818a = i9;
        this.f19819b = str;
        this.f19820c = j9;
        this.f19821d = l9;
        this.f19824g = i9 == 1 ? f9 != null ? java.lang.Double.valueOf(f9.doubleValue()) : null : d9;
        this.f19822e = str2;
        this.f19823f = str3;
    }

    public final java.lang.Object I2() {
        java.lang.Long l9 = this.f19821d;
        if (l9 != null) {
            return l9;
        }
        java.lang.Double d9 = this.f19824g;
        if (d9 != null) {
            return d9;
        }
        java.lang.String str = this.f19822e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        com.google.android.gms.measurement.internal.c6.a(this, parcel, i9);
    }

    zzqb(com.google.android.gms.measurement.internal.d6 d6Var) {
        this(d6Var.f19237c, d6Var.f19238d, d6Var.f19239e, d6Var.f19236b);
    }

    zzqb(java.lang.String str, long j9, java.lang.Object obj, java.lang.String str2) {
        z3.AbstractC3519k.f(str);
        this.f19818a = 2;
        this.f19819b = str;
        this.f19820c = j9;
        this.f19823f = str2;
        if (obj == null) {
            this.f19821d = null;
            this.f19824g = null;
            this.f19822e = null;
            return;
        }
        if (obj instanceof java.lang.Long) {
            this.f19821d = (java.lang.Long) obj;
            this.f19824g = null;
            this.f19822e = null;
        } else if (obj instanceof java.lang.String) {
            this.f19821d = null;
            this.f19824g = null;
            this.f19822e = (java.lang.String) obj;
        } else {
            if (obj instanceof java.lang.Double) {
                this.f19821d = null;
                this.f19824g = (java.lang.Double) obj;
                this.f19822e = null;
                return;
            }
            throw new java.lang.IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
