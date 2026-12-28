package com.google.android.gms.internal.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzaz extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.auth.zzaz> CREATOR = new com.google.android.gms.internal.auth.d();

    /* renamed from: a, reason: collision with root package name */
    final int f16793a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f16794b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f16795c;

    zzaz(int i9, java.lang.String str, byte[] bArr) {
        this.f16794b = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16795c = (byte[]) z3.AbstractC3519k.l(bArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16793a);
        A3.b.w(parcel, 2, this.f16794b, false);
        A3.b.g(parcel, 3, this.f16795c, false);
        A3.b.b(parcel, a9);
    }
}
