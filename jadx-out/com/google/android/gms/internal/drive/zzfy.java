package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzfy extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzfy> CREATOR = new com.google.android.gms.internal.drive.C1247u();

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.drive.metadata.internal.MetadataBundle f17182a;

    public zzfy(com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        this.f17182a = metadataBundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17182a, i9, false);
        A3.b.b(parcel, a9);
    }
}
