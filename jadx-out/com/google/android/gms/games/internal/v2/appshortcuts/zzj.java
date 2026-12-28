package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.v2.appshortcuts.zzj> CREATOR = new com.google.android.gms.games.internal.v2.appshortcuts.g();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16690a;

    /* renamed from: b, reason: collision with root package name */
    private final android.os.PersistableBundle f16691b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Boolean f16692c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Boolean f16693d;

    zzj(java.lang.String str, android.os.PersistableBundle persistableBundle, java.lang.Boolean bool, java.lang.Boolean bool2) {
        this.f16690a = str;
        this.f16691b = persistableBundle;
        this.f16692c = bool;
        this.f16693d = bool2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.lang.String str = this.f16690a;
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, str, false);
        A3.b.u(parcel, 2, this.f16691b, i9, false);
        A3.b.e(parcel, 3, this.f16692c, false);
        A3.b.e(parcel, 4, this.f16693d, false);
        A3.b.b(parcel, a9);
    }

    public final java.lang.String zza() {
        return this.f16690a;
    }
}
