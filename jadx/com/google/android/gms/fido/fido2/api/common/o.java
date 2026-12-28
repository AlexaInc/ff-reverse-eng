package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        FidoAppIdExtension fidoAppIdExtension = null;
        zzs zzsVar = null;
        UserVerificationMethodExtension userVerificationMethodExtension = null;
        zzz zzzVar = null;
        zzab zzabVar = null;
        zzad zzadVar = null;
        zzu zzuVar = null;
        zzag zzagVar = null;
        GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = null;
        zzai zzaiVar = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            switch (A3.a.w(D5)) {
                case 2:
                    fidoAppIdExtension = (FidoAppIdExtension) A3.a.p(parcel, D5, FidoAppIdExtension.CREATOR);
                    break;
                case 3:
                    zzsVar = (zzs) A3.a.p(parcel, D5, zzs.CREATOR);
                    break;
                case 4:
                    userVerificationMethodExtension = (UserVerificationMethodExtension) A3.a.p(parcel, D5, UserVerificationMethodExtension.CREATOR);
                    break;
                case 5:
                    zzzVar = (zzz) A3.a.p(parcel, D5, zzz.CREATOR);
                    break;
                case 6:
                    zzabVar = (zzab) A3.a.p(parcel, D5, zzab.CREATOR);
                    break;
                case 7:
                    zzadVar = (zzad) A3.a.p(parcel, D5, zzad.CREATOR);
                    break;
                case 8:
                    zzuVar = (zzu) A3.a.p(parcel, D5, zzu.CREATOR);
                    break;
                case 9:
                    zzagVar = (zzag) A3.a.p(parcel, D5, zzag.CREATOR);
                    break;
                case 10:
                    googleThirdPartyPaymentExtension = (GoogleThirdPartyPaymentExtension) A3.a.p(parcel, D5, GoogleThirdPartyPaymentExtension.CREATOR);
                    break;
                case 11:
                    zzaiVar = (zzai) A3.a.p(parcel, D5, zzai.CREATOR);
                    break;
                default:
                    A3.a.L(parcel, D5);
                    break;
            }
        }
        A3.a.v(parcel, M5);
        return new AuthenticationExtensions(fidoAppIdExtension, zzsVar, userVerificationMethodExtension, zzzVar, zzabVar, zzadVar, zzuVar, zzagVar, googleThirdPartyPaymentExtension, zzaiVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new AuthenticationExtensions[i5];
    }
}
