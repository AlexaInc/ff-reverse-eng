package com.google.android.gms.internal.location;

@com.google.android.gms.common.util.VisibleForTesting
/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbe extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.location.zzbe> CREATOR = new i4.e();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f17277a;

    /* renamed from: b, reason: collision with root package name */
    private final long f17278b;

    /* renamed from: c, reason: collision with root package name */
    private final short f17279c;

    /* renamed from: d, reason: collision with root package name */
    private final double f17280d;

    /* renamed from: e, reason: collision with root package name */
    private final double f17281e;

    /* renamed from: f, reason: collision with root package name */
    private final float f17282f;

    /* renamed from: g, reason: collision with root package name */
    private final int f17283g;

    /* renamed from: h, reason: collision with root package name */
    private final int f17284h;

    /* renamed from: i, reason: collision with root package name */
    private final int f17285i;

    public zzbe(java.lang.String str, int i9, short s9, double d9, double d10, float f9, long j9, int i10, int i11) {
        if (str == null || str.length() > 100) {
            java.lang.String valueOf = java.lang.String.valueOf(str);
            throw new java.lang.IllegalArgumentException(valueOf.length() != 0 ? "requestId is null or too long: ".concat(valueOf) : new java.lang.String("requestId is null or too long: "));
        }
        if (f9 <= 0.0f) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(31);
            sb.append("invalid radius: ");
            sb.append(f9);
            throw new java.lang.IllegalArgumentException(sb.toString());
        }
        if (d9 > 90.0d || d9 < -90.0d) {
            java.lang.StringBuilder sb2 = new java.lang.StringBuilder(42);
            sb2.append("invalid latitude: ");
            sb2.append(d9);
            throw new java.lang.IllegalArgumentException(sb2.toString());
        }
        if (d10 > 180.0d || d10 < -180.0d) {
            java.lang.StringBuilder sb3 = new java.lang.StringBuilder(43);
            sb3.append("invalid longitude: ");
            sb3.append(d10);
            throw new java.lang.IllegalArgumentException(sb3.toString());
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            java.lang.StringBuilder sb4 = new java.lang.StringBuilder(46);
            sb4.append("No supported transition specified: ");
            sb4.append(i9);
            throw new java.lang.IllegalArgumentException(sb4.toString());
        }
        this.f17279c = s9;
        this.f17277a = str;
        this.f17280d = d9;
        this.f17281e = d10;
        this.f17282f = f9;
        this.f17278b = j9;
        this.f17283g = i12;
        this.f17284h = i10;
        this.f17285i = i11;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.android.gms.internal.location.zzbe) {
            com.google.android.gms.internal.location.zzbe zzbeVar = (com.google.android.gms.internal.location.zzbe) obj;
            if (this.f17282f == zzbeVar.f17282f && this.f17280d == zzbeVar.f17280d && this.f17281e == zzbeVar.f17281e && this.f17279c == zzbeVar.f17279c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = java.lang.Double.doubleToLongBits(this.f17280d);
        long doubleToLongBits2 = java.lang.Double.doubleToLongBits(this.f17281e);
        return ((((((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + java.lang.Float.floatToIntBits(this.f17282f)) * 31) + this.f17279c) * 31) + this.f17283g;
    }

    public final java.lang.String toString() {
        java.util.Locale locale = java.util.Locale.US;
        short s9 = this.f17279c;
        return java.lang.String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", s9 != -1 ? s9 != 1 ? "UNKNOWN" : "CIRCLE" : "INVALID", this.f17277a.replaceAll("\\p{C}", "?"), java.lang.Integer.valueOf(this.f17283g), java.lang.Double.valueOf(this.f17280d), java.lang.Double.valueOf(this.f17281e), java.lang.Float.valueOf(this.f17282f), java.lang.Integer.valueOf(this.f17284h / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF), java.lang.Integer.valueOf(this.f17285i), java.lang.Long.valueOf(this.f17278b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f17277a, false);
        A3.b.r(parcel, 2, this.f17278b);
        A3.b.v(parcel, 3, this.f17279c);
        A3.b.i(parcel, 4, this.f17280d);
        A3.b.i(parcel, 5, this.f17281e);
        A3.b.k(parcel, 6, this.f17282f);
        A3.b.n(parcel, 7, this.f17283g);
        A3.b.n(parcel, 8, this.f17284h);
        A3.b.n(parcel, 9, this.f17285i);
        A3.b.b(parcel, a9);
    }
}
