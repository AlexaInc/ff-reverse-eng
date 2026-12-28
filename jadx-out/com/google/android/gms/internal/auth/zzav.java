package com.google.android.gms.internal.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzav extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.auth.zzav> CREATOR = new com.google.android.gms.internal.auth.b();

    /* renamed from: a, reason: collision with root package name */
    final int f16788a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f16789b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16790c;

    zzav(int i9, java.lang.String str, int i10) {
        this.f16789b = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16790c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16788a);
        A3.b.w(parcel, 2, this.f16789b, false);
        A3.b.n(parcel, 3, this.f16790c);
        A3.b.b(parcel, a9);
    }
}
