package com.google.android.gms.internal.games_v2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzau extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.games_v2.zzau> CREATOR = new com.google.android.gms.internal.games_v2.d();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f17253a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f17254b;

    zzau(java.lang.String str, java.lang.String str2) {
        this.f17253a = str;
        this.f17254b = str2;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.games_v2.zzau)) {
            return false;
        }
        com.google.android.gms.internal.games_v2.zzau zzauVar = (com.google.android.gms.internal.games_v2.zzau) obj;
        return z3.AbstractC3517i.a(this.f17253a, zzauVar.f17253a) && z3.AbstractC3517i.a(this.f17254b, zzauVar.f17254b);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f17253a, this.f17254b);
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("serverAuthCode", this.f17253a).a("sessionId", this.f17254b).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f17253a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.w(parcel, 2, this.f17254b, false);
        A3.b.b(parcel, a9);
    }

    public final java.lang.String zza() {
        return this.f17254b;
    }
}
