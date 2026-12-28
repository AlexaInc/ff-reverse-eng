package com.google.android.gms.internal.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzax extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.auth.zzax> CREATOR = new com.google.android.gms.internal.auth.c();

    /* renamed from: a, reason: collision with root package name */
    final int f16791a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f16792b;

    zzax(int i9, java.lang.String str) {
        this.f16792b = (java.lang.String) z3.AbstractC3519k.l(str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16791a);
        A3.b.w(parcel, 2, this.f16792b, false);
        A3.b.b(parcel, a9);
    }
}
