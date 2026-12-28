package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzs extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzs> CREATOR = new R3.r();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16463a;

    public zzs(java.util.List list) {
        this.f16463a = (java.util.List) z3.AbstractC3519k.l(list);
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.zzs)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.zzs zzsVar = (com.google.android.gms.fido.fido2.api.common.zzs) obj;
        return this.f16463a.containsAll(zzsVar.f16463a) && zzsVar.f16463a.containsAll(this.f16463a);
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(new java.util.HashSet(this.f16463a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f16463a, false);
        A3.b.b(parcel, a9);
    }
}
