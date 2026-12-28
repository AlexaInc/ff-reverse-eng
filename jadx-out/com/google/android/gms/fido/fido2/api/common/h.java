package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
final class h implements android.os.Parcelable.Creator {
    h() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        try {
            return com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus.l(parcel.readString());
        } catch (com.google.android.gms.fido.fido2.api.common.TokenBinding.a e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus[i9];
    }
}
