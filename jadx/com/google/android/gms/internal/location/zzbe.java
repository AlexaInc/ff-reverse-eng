package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.FF.voiceengine.FFVoiceConst;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Locale;

@VisibleForTesting
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbe extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbe> CREATOR = new i4.e();

    /* renamed from: a, reason: collision with root package name */
    private final String f14194a;

    /* renamed from: b, reason: collision with root package name */
    private final long f14195b;

    /* renamed from: c, reason: collision with root package name */
    private final short f14196c;

    /* renamed from: d, reason: collision with root package name */
    private final double f14197d;

    /* renamed from: e, reason: collision with root package name */
    private final double f14198e;

    /* renamed from: f, reason: collision with root package name */
    private final float f14199f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14200g;

    /* renamed from: h, reason: collision with root package name */
    private final int f14201h;

    /* renamed from: i, reason: collision with root package name */
    private final int f14202i;

    public zzbe(String str, int i5, short s5, double d5, double d6, float f5, long j5, int i6, int i7) {
        if (str == null || str.length() > 100) {
            String valueOf = String.valueOf(str);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "requestId is null or too long: ".concat(valueOf) : new String("requestId is null or too long: "));
        }
        if (f5 <= 0.0f) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("invalid radius: ");
            sb.append(f5);
            throw new IllegalArgumentException(sb.toString());
        }
        if (d5 > 90.0d || d5 < -90.0d) {
            StringBuilder sb2 = new StringBuilder(42);
            sb2.append("invalid latitude: ");
            sb2.append(d5);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d6 > 180.0d || d6 < -180.0d) {
            StringBuilder sb3 = new StringBuilder(43);
            sb3.append("invalid longitude: ");
            sb3.append(d6);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i8 = i5 & 7;
        if (i8 == 0) {
            StringBuilder sb4 = new StringBuilder(46);
            sb4.append("No supported transition specified: ");
            sb4.append(i5);
            throw new IllegalArgumentException(sb4.toString());
        }
        this.f14196c = s5;
        this.f14194a = str;
        this.f14197d = d5;
        this.f14198e = d6;
        this.f14199f = f5;
        this.f14195b = j5;
        this.f14200g = i8;
        this.f14201h = i6;
        this.f14202i = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbe) {
            zzbe zzbeVar = (zzbe) obj;
            if (this.f14199f == zzbeVar.f14199f && this.f14197d == zzbeVar.f14197d && this.f14198e == zzbeVar.f14198e && this.f14196c == zzbeVar.f14196c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f14197d);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f14198e);
        return ((((((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.f14199f)) * 31) + this.f14196c) * 31) + this.f14200g;
    }

    public final String toString() {
        Locale locale = Locale.US;
        short s5 = this.f14196c;
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", s5 != -1 ? s5 != 1 ? "UNKNOWN" : "CIRCLE" : "INVALID", this.f14194a.replaceAll("\\p{C}", "?"), Integer.valueOf(this.f14200g), Double.valueOf(this.f14197d), Double.valueOf(this.f14198e), Float.valueOf(this.f14199f), Integer.valueOf(this.f14201h / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF), Integer.valueOf(this.f14202i), Long.valueOf(this.f14195b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f14194a, false);
        A3.b.r(parcel, 2, this.f14195b);
        A3.b.v(parcel, 3, this.f14196c);
        A3.b.i(parcel, 4, this.f14197d);
        A3.b.i(parcel, 5, this.f14198e);
        A3.b.k(parcel, 6, this.f14199f);
        A3.b.n(parcel, 7, this.f14200g);
        A3.b.n(parcel, 8, this.f14201h);
        A3.b.n(parcel, 9, this.f14202i);
        A3.b.b(parcel, a5);
    }
}
