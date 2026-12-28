package com.google.android.gms.common.internal;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzai extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.zzai> CREATOR = new com.google.android.gms.common.internal.q();

    /* renamed from: a, reason: collision with root package name */
    final int f16022a;

    zzai(int i9) {
        this.f16022a = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16022a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.b(parcel, a9);
    }
}
