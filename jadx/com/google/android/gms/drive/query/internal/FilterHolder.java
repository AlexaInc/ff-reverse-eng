package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.drive.query.Filter;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FilterHolder extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FilterHolder> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private final zzb f13151a;

    /* renamed from: b, reason: collision with root package name */
    private final zzd f13152b;

    /* renamed from: c, reason: collision with root package name */
    private final zzr f13153c;

    /* renamed from: d, reason: collision with root package name */
    private final zzv f13154d;

    /* renamed from: e, reason: collision with root package name */
    private final zzp f13155e;

    /* renamed from: f, reason: collision with root package name */
    private final zzt f13156f;

    /* renamed from: g, reason: collision with root package name */
    private final zzn f13157g;

    /* renamed from: h, reason: collision with root package name */
    private final zzl f13158h;

    /* renamed from: i, reason: collision with root package name */
    private final zzz f13159i;

    /* renamed from: j, reason: collision with root package name */
    private final Filter f13160j;

    FilterHolder(zzb zzbVar, zzd zzdVar, zzr zzrVar, zzv zzvVar, zzp zzpVar, zzt zztVar, zzn zznVar, zzl zzlVar, zzz zzzVar) {
        this.f13151a = zzbVar;
        this.f13152b = zzdVar;
        this.f13153c = zzrVar;
        this.f13154d = zzvVar;
        this.f13155e = zzpVar;
        this.f13156f = zztVar;
        this.f13157g = zznVar;
        this.f13158h = zzlVar;
        this.f13159i = zzzVar;
        if (zzbVar != null) {
            this.f13160j = zzbVar;
            return;
        }
        if (zzdVar != null) {
            this.f13160j = zzdVar;
            return;
        }
        if (zzrVar != null) {
            this.f13160j = zzrVar;
            return;
        }
        if (zzvVar != null) {
            this.f13160j = zzvVar;
            return;
        }
        if (zzpVar != null) {
            this.f13160j = zzpVar;
            return;
        }
        if (zztVar != null) {
            this.f13160j = zztVar;
            return;
        }
        if (zznVar != null) {
            this.f13160j = zznVar;
        } else if (zzlVar != null) {
            this.f13160j = zzlVar;
        } else {
            if (zzzVar == null) {
                throw new IllegalArgumentException("At least one filter must be set.");
            }
            this.f13160j = zzzVar;
        }
    }

    public final Filter I2() {
        return this.f13160j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13151a, i5, false);
        A3.b.u(parcel, 2, this.f13152b, i5, false);
        A3.b.u(parcel, 3, this.f13153c, i5, false);
        A3.b.u(parcel, 4, this.f13154d, i5, false);
        A3.b.u(parcel, 5, this.f13155e, i5, false);
        A3.b.u(parcel, 6, this.f13156f, i5, false);
        A3.b.u(parcel, 7, this.f13157g, i5, false);
        A3.b.u(parcel, 8, this.f13158h, i5, false);
        A3.b.u(parcel, 9, this.f13159i, i5, false);
        A3.b.b(parcel, a5);
    }
}
