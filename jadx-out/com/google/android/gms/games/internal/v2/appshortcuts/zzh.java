package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzh extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.v2.appshortcuts.zzh> CREATOR = new com.google.android.gms.games.internal.v2.appshortcuts.f();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16686a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f16687b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f16688c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f16689d;

    zzh(java.util.List list, java.util.List list2, java.util.List list3, java.util.List list4) {
        this.f16686a = list;
        this.f16687b = list2;
        this.f16688c = list3;
        this.f16689d = list4;
    }

    public final java.util.List I2() {
        return this.f16687b;
    }

    public final java.util.List J2() {
        return this.f16688c;
    }

    public final java.util.List K2() {
        return this.f16689d;
    }

    public final java.util.List L2() {
        return this.f16686a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.util.List list = this.f16686a;
        int a9 = A3.b.a(parcel);
        A3.b.y(parcel, 1, list, false);
        A3.b.A(parcel, 2, this.f16687b, false);
        A3.b.y(parcel, 3, this.f16688c, false);
        A3.b.y(parcel, 4, this.f16689d, false);
        A3.b.b(parcel, a9);
    }
}
