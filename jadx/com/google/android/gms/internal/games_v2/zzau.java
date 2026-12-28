package com.google.android.gms.internal.games_v2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzau extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzau> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final String f14170a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14171b;

    zzau(String str, String str2) {
        this.f14170a = str;
        this.f14171b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzau)) {
            return false;
        }
        zzau zzauVar = (zzau) obj;
        return AbstractC2544i.a(this.f14170a, zzauVar.f14170a) && AbstractC2544i.a(this.f14171b, zzauVar.f14171b);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f14170a, this.f14171b);
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("serverAuthCode", this.f14170a).a("sessionId", this.f14171b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f14170a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.w(parcel, 2, this.f14171b, false);
        A3.b.b(parcel, a5);
    }

    public final String zza() {
        return this.f14171b;
    }
}
