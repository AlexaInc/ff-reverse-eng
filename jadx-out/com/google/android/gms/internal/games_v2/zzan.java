package com.google.android.gms.internal.games_v2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzan extends com.google.android.gms.games.internal.zzh {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.games_v2.zzan> CREATOR = new com.google.android.gms.internal.games_v2.c();

    /* renamed from: a, reason: collision with root package name */
    private final android.os.Bundle f17251a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.IBinder f17252b;

    zzan(android.os.Bundle bundle, android.os.IBinder iBinder) {
        this.f17251a = bundle;
        this.f17252b = iBinder;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        android.os.Bundle bundle = this.f17251a;
        int a9 = A3.b.a(parcel);
        A3.b.f(parcel, 1, bundle, false);
        A3.b.m(parcel, 2, this.f17252b, false);
        A3.b.b(parcel, a9);
    }

    public zzan(h4.C2043g c2043g) {
        this.f17251a = c2043g.a();
        this.f17252b = c2043g.f24442a;
    }
}
