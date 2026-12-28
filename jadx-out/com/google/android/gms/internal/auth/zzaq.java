package com.google.android.gms.internal.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzaq extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.auth.zzaq> CREATOR = new com.google.android.gms.internal.auth.a();

    /* renamed from: a, reason: collision with root package name */
    final int f16786a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f16787b;

    zzaq(int i9, java.lang.String str) {
        this.f16787b = (java.lang.String) z3.AbstractC3519k.l(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16786a);
        A3.b.w(parcel, 2, this.f16787b, false);
        A3.b.b(parcel, a9);
    }
}
