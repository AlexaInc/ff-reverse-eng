package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzaa extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements w3.i {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.Status f17258a;

    /* renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.internal.location.zzaa f17257b = new com.google.android.gms.internal.location.zzaa(com.google.android.gms.common.api.Status.f15802f);
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.location.zzaa> CREATOR = new i4.b();

    public zzaa(com.google.android.gms.common.api.Status status) {
        this.f17258a = status;
    }

    @Override // w3.i
    public final com.google.android.gms.common.api.Status getStatus() {
        return this.f17258a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f17258a, i9, false);
        A3.b.b(parcel, a9);
    }
}
