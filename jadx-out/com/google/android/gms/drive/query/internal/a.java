package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.drive.query.internal.zzx zzxVar = null;
        com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                zzxVar = (com.google.android.gms.drive.query.internal.zzx) A3.a.p(parcel, D9, com.google.android.gms.drive.query.internal.zzx.CREATOR);
            } else if (w9 != 2) {
                A3.a.L(parcel, D9);
            } else {
                metadataBundle = (com.google.android.gms.drive.metadata.internal.MetadataBundle) A3.a.p(parcel, D9, com.google.android.gms.drive.metadata.internal.MetadataBundle.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.drive.query.internal.zzb(zzxVar, metadataBundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.drive.query.internal.zzb[i9];
    }
}
