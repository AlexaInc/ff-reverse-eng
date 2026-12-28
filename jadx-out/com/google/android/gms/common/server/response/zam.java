package com.google.android.gms.common.server.response;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zam extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.response.zam> CREATOR = new com.google.android.gms.common.server.response.b();

    /* renamed from: a, reason: collision with root package name */
    final int f16097a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.String f16098b;

    /* renamed from: c, reason: collision with root package name */
    final com.google.android.gms.common.server.response.FastJsonResponse.Field f16099c;

    zam(int i9, java.lang.String str, com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        this.f16097a = i9;
        this.f16098b = str;
        this.f16099c = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16097a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, this.f16098b, false);
        A3.b.u(parcel, 3, this.f16099c, i9, false);
        A3.b.b(parcel, a9);
    }

    zam(java.lang.String str, com.google.android.gms.common.server.response.FastJsonResponse.Field field) {
        this.f16097a = 1;
        this.f16098b = str;
        this.f16099c = field;
    }
}
