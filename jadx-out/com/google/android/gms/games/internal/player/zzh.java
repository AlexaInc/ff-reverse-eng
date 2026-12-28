package com.google.android.gms.games.internal.player;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzh extends com.google.android.gms.games.internal.zzh {
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.player.zzh> CREATOR = new W3.d();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16669a;

    public zzh(java.lang.String str) {
        this.f16669a = str;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.internal.player.zzh)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return z3.AbstractC3517i.a(this.f16669a, ((com.google.android.gms.games.internal.player.zzh) obj).f16669a);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16669a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f16669a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.b(parcel, a9);
    }
}
