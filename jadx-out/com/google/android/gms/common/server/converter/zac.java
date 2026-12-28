package com.google.android.gms.common.server.converter;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zac extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.converter.zac> CREATOR = new com.google.android.gms.common.server.converter.c();

    /* renamed from: a, reason: collision with root package name */
    final int f16073a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f16074b;

    /* renamed from: c, reason: collision with root package name */
    final int f16075c;

    zac(int i9, java.lang.String str, int i10) {
        this.f16073a = i9;
        this.f16074b = str;
        this.f16075c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16073a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, this.f16074b, false);
        A3.b.n(parcel, 3, this.f16075c);
        A3.b.b(parcel, a9);
    }

    zac(java.lang.String str, int i9) {
        this.f16073a = 1;
        this.f16074b = str;
        this.f16075c = i9;
    }
}
