package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzt extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.zzt> CREATOR = new com.google.android.gms.common.L();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16158a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.D f16159b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16160c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f16161d;

    zzt(java.lang.String str, com.google.android.gms.common.D d9, boolean z9, boolean z10) {
        this.f16158a = str;
        this.f16159b = d9;
        this.f16160c = z9;
        this.f16161d = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f16158a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        com.google.android.gms.common.D d9 = this.f16159b;
        if (d9 == null) {
            android.util.Log.w("GoogleCertificatesQuery", "certificate binder is null");
            d9 = null;
        }
        A3.b.m(parcel, 2, d9, false);
        A3.b.c(parcel, 3, this.f16160c);
        A3.b.c(parcel, 4, this.f16161d);
        A3.b.b(parcel, a9);
    }

    zzt(java.lang.String str, android.os.IBinder iBinder, boolean z9, boolean z10) {
        this.f16158a = str;
        com.google.android.gms.common.E e9 = null;
        if (iBinder != null) {
            try {
                P3.a c9 = z3.K.g(iBinder).c();
                byte[] bArr = c9 == null ? null : (byte[]) P3.b.k(c9);
                if (bArr != null) {
                    e9 = new com.google.android.gms.common.E(bArr);
                } else {
                    android.util.Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (android.os.RemoteException e10) {
                android.util.Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e10);
            }
        }
        this.f16159b = e9;
        this.f16160c = z9;
        this.f16161d = z10;
    }
}
