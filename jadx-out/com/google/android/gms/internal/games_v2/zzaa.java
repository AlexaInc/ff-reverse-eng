package com.google.android.gms.internal.games_v2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzaa extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.games_v2.zzaa> CREATOR = new com.google.android.gms.internal.games_v2.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f17249a;

    zzaa(java.lang.String str) {
        this.f17249a = str;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.android.gms.internal.games_v2.zzaa) {
            return z3.AbstractC3517i.a(this.f17249a, ((com.google.android.gms.internal.games_v2.zzaa) obj).f17249a);
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f17249a);
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("gameRunToken", this.f17249a).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f17249a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.b(parcel, a9);
    }

    public final java.lang.String zza() {
        return this.f17249a;
    }
}
