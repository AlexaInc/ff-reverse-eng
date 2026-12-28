package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1221l implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.common.data.DataHolder dataHolder = null;
        java.util.ArrayList arrayList = null;
        com.google.android.gms.drive.zza zzaVar = null;
        boolean z9 = false;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 2) {
                dataHolder = (com.google.android.gms.common.data.DataHolder) A3.a.p(parcel, D9, com.google.android.gms.common.data.DataHolder.CREATOR);
            } else if (w9 == 3) {
                arrayList = A3.a.u(parcel, D9, com.google.android.gms.drive.DriveId.CREATOR);
            } else if (w9 == 4) {
                zzaVar = (com.google.android.gms.drive.zza) A3.a.p(parcel, D9, com.google.android.gms.drive.zza.CREATOR);
            } else if (w9 != 5) {
                A3.a.L(parcel, D9);
            } else {
                z9 = A3.a.x(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.internal.drive.zzff(dataHolder, arrayList, zzaVar, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.internal.drive.zzff[i9];
    }
}
