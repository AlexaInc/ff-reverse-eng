package com.google.android.gms.internal.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbb extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.auth.zzbb> CREATOR = new com.google.android.gms.internal.auth.e();

    /* renamed from: a, reason: collision with root package name */
    final int f16796a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f16797b;

    /* renamed from: c, reason: collision with root package name */
    public final android.app.PendingIntent f16798c;

    zzbb(int i9, java.lang.String str, android.app.PendingIntent pendingIntent) {
        this.f16797b = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f16798c = (android.app.PendingIntent) z3.AbstractC3519k.l(pendingIntent);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16796a);
        A3.b.w(parcel, 2, this.f16797b, false);
        A3.b.u(parcel, 3, this.f16798c, i9, false);
        A3.b.b(parcel, a9);
    }
}
