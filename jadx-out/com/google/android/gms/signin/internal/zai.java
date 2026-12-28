package com.google.android.gms.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zai extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.signin.internal.zai> CREATOR = new com.google.android.gms.signin.internal.d();

    /* renamed from: a, reason: collision with root package name */
    final int f19868a;

    /* renamed from: b, reason: collision with root package name */
    final com.google.android.gms.common.internal.zat f19869b;

    zai(int i9, com.google.android.gms.common.internal.zat zatVar) {
        this.f19868a = i9;
        this.f19869b = zatVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f19868a);
        A3.b.u(parcel, 2, this.f19869b, i9, false);
        A3.b.b(parcel, a9);
    }
}
