package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class MethodInvocation extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.MethodInvocation> CREATOR = new z3.v();

    /* renamed from: a, reason: collision with root package name */
    private final int f15924a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15925b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15926c;

    /* renamed from: d, reason: collision with root package name */
    private final long f15927d;

    /* renamed from: e, reason: collision with root package name */
    private final long f15928e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f15929f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f15930g;

    /* renamed from: h, reason: collision with root package name */
    private final int f15931h;

    /* renamed from: i, reason: collision with root package name */
    private final int f15932i;

    public MethodInvocation(int i9, int i10, int i11, long j9, long j10, java.lang.String str, java.lang.String str2, int i12, int i13) {
        this.f15924a = i9;
        this.f15925b = i10;
        this.f15926c = i11;
        this.f15927d = j9;
        this.f15928e = j10;
        this.f15929f = str;
        this.f15930g = str2;
        this.f15931h = i12;
        this.f15932i = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15924a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.n(parcel, 2, this.f15925b);
        A3.b.n(parcel, 3, this.f15926c);
        A3.b.r(parcel, 4, this.f15927d);
        A3.b.r(parcel, 5, this.f15928e);
        A3.b.w(parcel, 6, this.f15929f, false);
        A3.b.w(parcel, 7, this.f15930g, false);
        A3.b.n(parcel, 8, this.f15931h);
        A3.b.n(parcel, 9, this.f15932i);
        A3.b.b(parcel, a9);
    }
}
