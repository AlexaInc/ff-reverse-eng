package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzdj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdj> CREATOR = new M0();

    /* renamed from: a, reason: collision with root package name */
    public final int f14959a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14960b;

    /* renamed from: c, reason: collision with root package name */
    public final Intent f14961c;

    public zzdj(int i5, String str, Intent intent) {
        this.f14959a = i5;
        this.f14960b = str;
        this.f14961c = intent;
    }

    public static zzdj I2(Activity activity) {
        return new zzdj(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdj)) {
            return false;
        }
        zzdj zzdjVar = (zzdj) obj;
        return this.f14959a == zzdjVar.f14959a && Objects.equals(this.f14960b, zzdjVar.f14960b) && Objects.equals(this.f14961c, zzdjVar.f14961c);
    }

    public final int hashCode() {
        return this.f14959a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f14959a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.w(parcel, 2, this.f14960b, false);
        A3.b.u(parcel, 3, this.f14961c, i5, false);
        A3.b.b(parcel, a5);
    }
}
