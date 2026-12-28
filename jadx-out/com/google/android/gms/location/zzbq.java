package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzbq extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.zzbq> CREATOR = new com.google.android.gms.location.h();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f18765a;

    /* renamed from: b, reason: collision with root package name */
    private final android.app.PendingIntent f18766b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f18767c;

    zzbq(java.util.List list, android.app.PendingIntent pendingIntent, java.lang.String str) {
        this.f18765a = list == null ? i4.n.j() : i4.n.k(list);
        this.f18766b = pendingIntent;
        this.f18767c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.y(parcel, 1, this.f18765a, false);
        A3.b.u(parcel, 2, this.f18766b, i9, false);
        A3.b.w(parcel, 3, this.f18767c, false);
        A3.b.b(parcel, a9);
    }
}
