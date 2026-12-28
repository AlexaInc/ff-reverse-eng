package com.google.android.gms.internal.games_v2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaa> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f14166a;

    zzaa(String str) {
        this.f14166a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzaa) {
            return AbstractC2544i.a(this.f14166a, ((zzaa) obj).f14166a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f14166a);
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("gameRunToken", this.f14166a).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        String str = this.f14166a;
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.b(parcel, a5);
    }

    public final String zza() {
        return this.f14166a;
    }
}
