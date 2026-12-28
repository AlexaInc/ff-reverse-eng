package com.google.android.gms.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zaa extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements w3.i {
    public static final android.os.Parcelable.Creator<com.google.android.gms.signin.internal.zaa> CREATOR = new com.google.android.gms.signin.internal.b();

    /* renamed from: a, reason: collision with root package name */
    final int f19863a;

    /* renamed from: b, reason: collision with root package name */
    private int f19864b;

    /* renamed from: c, reason: collision with root package name */
    private android.content.Intent f19865c;

    zaa(int i9, int i10, android.content.Intent intent) {
        this.f19863a = i9;
        this.f19864b = i10;
        this.f19865c = intent;
    }

    @Override // w3.i
    public final com.google.android.gms.common.api.Status getStatus() {
        return this.f19864b == 0 ? com.google.android.gms.common.api.Status.f15802f : com.google.android.gms.common.api.Status.f15806j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f19863a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.n(parcel, 2, this.f19864b);
        A3.b.u(parcel, 3, this.f19865c, i9, false);
        A3.b.b(parcel, a9);
    }
}
