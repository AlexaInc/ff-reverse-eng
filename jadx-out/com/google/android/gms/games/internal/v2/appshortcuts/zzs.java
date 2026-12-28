package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzs extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.v2.appshortcuts.zzs> CREATOR = new com.google.android.gms.games.internal.v2.appshortcuts.o();

    /* renamed from: a, reason: collision with root package name */
    private final long f16694a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16695b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16696c;

    /* renamed from: d, reason: collision with root package name */
    private final android.content.ComponentName f16697d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16698e;

    zzs(long j9, java.lang.String str, int i9, android.content.ComponentName componentName, java.lang.String str2) {
        this.f16694a = j9;
        this.f16695b = str;
        this.f16696c = i9;
        this.f16697d = componentName;
        this.f16698e = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 1, this.f16694a);
        A3.b.w(parcel, 2, this.f16695b, false);
        A3.b.n(parcel, 3, this.f16696c);
        A3.b.u(parcel, 4, this.f16697d, i9, false);
        A3.b.w(parcel, 5, this.f16698e, false);
        A3.b.b(parcel, a9);
    }

    public final int zza() {
        return this.f16696c;
    }

    public final java.lang.String zzb() {
        return this.f16698e;
    }
}
