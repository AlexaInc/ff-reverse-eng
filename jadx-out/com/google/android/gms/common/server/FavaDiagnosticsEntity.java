package com.google.android.gms.common.server;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FavaDiagnosticsEntity extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.server.FavaDiagnosticsEntity> CREATOR = new F3.a();

    /* renamed from: a, reason: collision with root package name */
    final int f16065a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f16066b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16067c;

    public FavaDiagnosticsEntity(int i9, java.lang.String str, int i10) {
        this.f16065a = i9;
        this.f16066b = str;
        this.f16067c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16065a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, this.f16066b, false);
        A3.b.n(parcel, 3, this.f16067c);
        A3.b.b(parcel, a9);
    }
}
