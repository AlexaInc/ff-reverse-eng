package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzba extends AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final LocationRequest f14177a;

    /* renamed from: b, reason: collision with root package name */
    final List f14178b;

    /* renamed from: c, reason: collision with root package name */
    final String f14179c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f14180d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f14181e;

    /* renamed from: f, reason: collision with root package name */
    final boolean f14182f;

    /* renamed from: g, reason: collision with root package name */
    final String f14183g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f14184h;

    /* renamed from: i, reason: collision with root package name */
    boolean f14185i;

    /* renamed from: j, reason: collision with root package name */
    String f14186j;

    /* renamed from: k, reason: collision with root package name */
    long f14187k;

    /* renamed from: l, reason: collision with root package name */
    static final List f14176l = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<zzba> CREATOR = new b();

    zzba(LocationRequest locationRequest, List list, String str, boolean z5, boolean z6, boolean z7, String str2, boolean z8, boolean z9, String str3, long j5) {
        this.f14177a = locationRequest;
        this.f14178b = list;
        this.f14179c = str;
        this.f14180d = z5;
        this.f14181e = z6;
        this.f14182f = z7;
        this.f14183g = str2;
        this.f14184h = z8;
        this.f14185i = z9;
        this.f14186j = str3;
        this.f14187k = j5;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzba) {
            zzba zzbaVar = (zzba) obj;
            if (AbstractC2544i.a(this.f14177a, zzbaVar.f14177a) && AbstractC2544i.a(this.f14178b, zzbaVar.f14178b) && AbstractC2544i.a(this.f14179c, zzbaVar.f14179c) && this.f14180d == zzbaVar.f14180d && this.f14181e == zzbaVar.f14181e && this.f14182f == zzbaVar.f14182f && AbstractC2544i.a(this.f14183g, zzbaVar.f14183g) && this.f14184h == zzbaVar.f14184h && this.f14185i == zzbaVar.f14185i && AbstractC2544i.a(this.f14186j, zzbaVar.f14186j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f14177a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f14177a);
        if (this.f14179c != null) {
            sb.append(" tag=");
            sb.append(this.f14179c);
        }
        if (this.f14183g != null) {
            sb.append(" moduleId=");
            sb.append(this.f14183g);
        }
        if (this.f14186j != null) {
            sb.append(" contextAttributionTag=");
            sb.append(this.f14186j);
        }
        sb.append(" hideAppOps=");
        sb.append(this.f14180d);
        sb.append(" clients=");
        sb.append(this.f14178b);
        sb.append(" forceCoarseLocation=");
        sb.append(this.f14181e);
        if (this.f14182f) {
            sb.append(" exemptFromBackgroundThrottle");
        }
        if (this.f14184h) {
            sb.append(" locationSettingsIgnored");
        }
        if (this.f14185i) {
            sb.append(" inaccurateLocationsDelayed");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f14177a, i5, false);
        A3.b.A(parcel, 5, this.f14178b, false);
        A3.b.w(parcel, 6, this.f14179c, false);
        A3.b.c(parcel, 7, this.f14180d);
        A3.b.c(parcel, 8, this.f14181e);
        A3.b.c(parcel, 9, this.f14182f);
        A3.b.w(parcel, 10, this.f14183g, false);
        A3.b.c(parcel, 11, this.f14184h);
        A3.b.c(parcel, 12, this.f14185i);
        A3.b.w(parcel, 13, this.f14186j, false);
        A3.b.r(parcel, 14, this.f14187k);
        A3.b.b(parcel, a5);
    }
}
