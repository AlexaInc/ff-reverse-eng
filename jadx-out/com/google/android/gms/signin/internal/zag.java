package com.google.android.gms.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zag extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements w3.i {
    public static final android.os.Parcelable.Creator<com.google.android.gms.signin.internal.zag> CREATOR = new t4.C3290d();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f19866a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f19867b;

    public zag(java.util.List list, java.lang.String str) {
        this.f19866a = list;
        this.f19867b = str;
    }

    @Override // w3.i
    public final com.google.android.gms.common.api.Status getStatus() {
        return this.f19867b != null ? com.google.android.gms.common.api.Status.f15802f : com.google.android.gms.common.api.Status.f15806j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.util.List list = this.f19866a;
        int a9 = A3.b.a(parcel);
        A3.b.y(parcel, 1, list, false);
        A3.b.w(parcel, 2, this.f19867b, false);
        A3.b.b(parcel, a9);
    }
}
