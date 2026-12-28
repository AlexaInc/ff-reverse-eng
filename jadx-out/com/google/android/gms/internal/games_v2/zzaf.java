package com.google.android.gms.internal.games_v2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzaf extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.games_v2.zzaf> CREATOR = new com.google.android.gms.internal.games_v2.b();

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Intent f17250a;

    zzaf(android.content.Intent intent) {
        this.f17250a = intent;
    }

    public static com.google.android.gms.internal.games_v2.zzaf I2(android.content.Intent intent) {
        return new com.google.android.gms.internal.games_v2.zzaf(intent);
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof com.google.android.gms.internal.games_v2.zzaf) {
            return z3.AbstractC3517i.a(this.f17250a, ((com.google.android.gms.internal.games_v2.zzaf) obj).f17250a);
        }
        return false;
    }

    public final int hashCode() {
        android.content.Intent intent = this.f17250a;
        if (intent != null) {
            return intent.hashCode();
        }
        return 0;
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("resultData", this.f17250a).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        android.content.Intent intent = this.f17250a;
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, intent, i9, false);
        A3.b.b(parcel, a9);
    }
}
