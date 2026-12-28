package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class n implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        com.google.android.gms.fido.fido2.api.common.UvmEntries uvmEntries = null;
        com.google.android.gms.fido.fido2.api.common.zzf zzfVar = null;
        com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs = null;
        com.google.android.gms.fido.fido2.api.common.zzh zzhVar = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                uvmEntries = (com.google.android.gms.fido.fido2.api.common.UvmEntries) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.UvmEntries.CREATOR);
            } else if (w9 == 2) {
                zzfVar = (com.google.android.gms.fido.fido2.api.common.zzf) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.zzf.CREATOR);
            } else if (w9 == 3) {
                authenticationExtensionsCredPropsOutputs = (com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs.CREATOR);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                zzhVar = (com.google.android.gms.fido.fido2.api.common.zzh) A3.a.p(parcel, D9, com.google.android.gms.fido.fido2.api.common.zzh.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs(uvmEntries, zzfVar, authenticationExtensionsCredPropsOutputs, zzhVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs[i9];
    }
}
