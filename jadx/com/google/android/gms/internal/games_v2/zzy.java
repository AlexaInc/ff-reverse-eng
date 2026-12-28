package com.google.android.gms.internal.games_v2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzy extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzy> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final int f14172a;

    /* renamed from: b, reason: collision with root package name */
    private final zzaf f14173b;

    zzy(int i5, zzaf zzafVar) {
        this.f14172a = i5;
        this.f14173b = zzafVar;
    }

    public static zzy I2(int i5) {
        return new zzy(i5, null);
    }

    public static zzy J2(int i5, zzaf zzafVar) {
        return new zzy(i5, zzafVar);
    }

    public final boolean c() {
        return this.f14173b == null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzy)) {
            return false;
        }
        zzy zzyVar = (zzy) obj;
        return this.f14172a == zzyVar.f14172a && AbstractC2544i.a(this.f14173b, zzyVar.f14173b);
    }

    public final int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f14172a), this.f14173b);
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("signInType", Integer.valueOf(this.f14172a)).a("previousStepResolutionResult", this.f14173b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f14172a);
        A3.b.u(parcel, 2, this.f14173b, i5, false);
        A3.b.b(parcel, a5);
    }

    public final int zza() {
        return this.f14172a;
    }
}
