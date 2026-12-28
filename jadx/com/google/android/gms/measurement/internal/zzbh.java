package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzbh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbh> CREATOR = new D();

    /* renamed from: a, reason: collision with root package name */
    public final String f16719a;

    /* renamed from: b, reason: collision with root package name */
    public final zzbf f16720b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16721c;

    /* renamed from: d, reason: collision with root package name */
    public final long f16722d;

    zzbh(zzbh zzbhVar, long j5) {
        AbstractC2546k.l(zzbhVar);
        this.f16719a = zzbhVar.f16719a;
        this.f16720b = zzbhVar.f16720b;
        this.f16721c = zzbhVar.f16721c;
        this.f16722d = j5;
    }

    public final String toString() {
        return "origin=" + this.f16721c + ",name=" + this.f16719a + ",params=" + String.valueOf(this.f16720b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        D.a(this, parcel, i5);
    }

    public zzbh(String str, zzbf zzbfVar, String str2, long j5) {
        this.f16719a = str;
        this.f16720b = zzbfVar;
        this.f16721c = str2;
        this.f16722d = j5;
    }
}
