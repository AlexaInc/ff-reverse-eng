package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzag extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.zzag> CREATOR = new R3.g();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16448a;

    public zzag(java.lang.String str) {
        this.f16448a = (java.lang.String) z3.AbstractC3519k.l(str);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof com.google.android.gms.fido.fido2.api.common.zzag) {
            return this.f16448a.equals(((com.google.android.gms.fido.fido2.api.common.zzag) obj).f16448a);
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16448a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f16448a, false);
        A3.b.b(parcel, a9);
    }
}
