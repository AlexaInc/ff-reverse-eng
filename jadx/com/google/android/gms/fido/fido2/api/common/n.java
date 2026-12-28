package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        UvmEntries uvmEntries = null;
        zzf zzfVar = null;
        AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs = null;
        zzh zzhVar = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                uvmEntries = (UvmEntries) A3.a.p(parcel, D5, UvmEntries.CREATOR);
            } else if (w5 == 2) {
                zzfVar = (zzf) A3.a.p(parcel, D5, zzf.CREATOR);
            } else if (w5 == 3) {
                authenticationExtensionsCredPropsOutputs = (AuthenticationExtensionsCredPropsOutputs) A3.a.p(parcel, D5, AuthenticationExtensionsCredPropsOutputs.CREATOR);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                zzhVar = (zzh) A3.a.p(parcel, D5, zzh.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new AuthenticationExtensionsClientOutputs(uvmEntries, zzfVar, authenticationExtensionsCredPropsOutputs, zzhVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new AuthenticationExtensionsClientOutputs[i5];
    }
}
