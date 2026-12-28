package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgd extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgd> CREATOR = new com.google.android.gms.internal.drive.C1256x();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f17184a;

    zzgd(java.util.List list) {
        this.f17184a = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.y(parcel, 2, this.f17184a, false);
        A3.b.b(parcel, a9);
    }
}
