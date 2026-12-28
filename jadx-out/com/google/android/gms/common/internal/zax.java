package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zax extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.zax> CREATOR = new com.google.android.gms.common.internal.m();

    /* renamed from: a, reason: collision with root package name */
    final int f16018a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16019b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16020c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.api.Scope[] f16021d;

    zax(int i9, int i10, int i11, com.google.android.gms.common.api.Scope[] scopeArr) {
        this.f16018a = i9;
        this.f16019b = i10;
        this.f16020c = i11;
        this.f16021d = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16018a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.n(parcel, 2, this.f16019b);
        A3.b.n(parcel, 3, this.f16020c);
        A3.b.z(parcel, 4, this.f16021d, i9, false);
        A3.b.b(parcel, a9);
    }
}
