package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        zzb zzbVar = null;
        zzd zzdVar = null;
        zzr zzrVar = null;
        zzv zzvVar = null;
        zzp zzpVar = null;
        zzt zztVar = null;
        zzn zznVar = null;
        zzl zzlVar = null;
        zzz zzzVar = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 1:
                    zzbVar = (zzb) A3.a.p(parcel, D5, zzb.CREATOR);
                    break;
                case 2:
                    zzdVar = (zzd) A3.a.p(parcel, D5, zzd.CREATOR);
                    break;
                case 3:
                    zzrVar = (zzr) A3.a.p(parcel, D5, zzr.CREATOR);
                    break;
                case 4:
                    zzvVar = (zzv) A3.a.p(parcel, D5, zzv.CREATOR);
                    break;
                case 5:
                    zzpVar = (zzp) A3.a.p(parcel, D5, zzp.CREATOR);
                    break;
                case 6:
                    zztVar = (zzt) A3.a.p(parcel, D5, zzt.CREATOR);
                    break;
                case 7:
                    zznVar = (zzn) A3.a.p(parcel, D5, zzn.CREATOR);
                    break;
                case 8:
                    zzlVar = (zzl) A3.a.p(parcel, D5, zzl.CREATOR);
                    break;
                case 9:
                    zzzVar = (zzz) A3.a.p(parcel, D5, zzz.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new FilterHolder(zzbVar, zzdVar, zzrVar, zzvVar, zzpVar, zztVar, zznVar, zzlVar, zzzVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new FilterHolder[i5];
    }
}
