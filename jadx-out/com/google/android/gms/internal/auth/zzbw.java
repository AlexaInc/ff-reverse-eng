package com.google.android.gms.internal.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbw extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.auth.zzbw> CREATOR = new com.google.android.gms.internal.auth.f();

    /* renamed from: a, reason: collision with root package name */
    final int f16799a;

    /* renamed from: b, reason: collision with root package name */
    java.lang.String f16800b;

    zzbw(int i9, java.lang.String str) {
        this.f16799a = i9;
        this.f16800b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f16799a);
        A3.b.w(parcel, 2, this.f16800b, false);
        A3.b.b(parcel, a9);
    }
}
