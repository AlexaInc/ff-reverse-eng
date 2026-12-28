package com.google.android.gms.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzp extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.zzp> CREATOR = new com.google.android.gms.common.J();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16146a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16147b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f16148c;

    /* renamed from: d, reason: collision with root package name */
    private final android.content.Context f16149d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16150e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f16151f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f16152g;

    zzp(java.lang.String str, boolean z9, boolean z10, android.os.IBinder iBinder, boolean z11, boolean z12, boolean z13) {
        this.f16146a = str;
        this.f16147b = z9;
        this.f16148c = z10;
        this.f16149d = (android.content.Context) P3.b.k(P3.a.AbstractBinderC0061a.g(iBinder));
        this.f16150e = z11;
        this.f16151f = z12;
        this.f16152g = z13;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [P3.a, android.os.IBinder] */
    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f16146a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.c(parcel, 2, this.f16147b);
        A3.b.c(parcel, 3, this.f16148c);
        A3.b.m(parcel, 4, P3.b.M1(this.f16149d), false);
        A3.b.c(parcel, 5, this.f16150e);
        A3.b.c(parcel, 6, this.f16151f);
        A3.b.c(parcel, 8, this.f16152g);
        A3.b.b(parcel, a9);
    }
}
