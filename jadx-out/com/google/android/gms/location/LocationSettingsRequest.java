package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class LocationSettingsRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.LocationSettingsRequest> CREATOR = new com.google.android.gms.location.f();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f18726a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f18727b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f18728c;

    /* renamed from: d, reason: collision with root package name */
    private com.google.android.gms.location.zzbj f18729d;

    LocationSettingsRequest(java.util.List list, boolean z9, boolean z10, com.google.android.gms.location.zzbj zzbjVar) {
        this.f18726a = list;
        this.f18727b = z9;
        this.f18728c = z10;
        this.f18729d = zzbjVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, j$.util.DesugarCollections.unmodifiableList(this.f18726a), false);
        A3.b.c(parcel, 2, this.f18727b);
        A3.b.c(parcel, 3, this.f18728c);
        A3.b.u(parcel, 5, this.f18729d, i9, false);
        A3.b.b(parcel, a9);
    }
}
