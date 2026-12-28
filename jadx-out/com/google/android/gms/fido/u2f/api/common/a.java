package com.google.android.gms.fido.u2f.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
final class a implements android.os.Parcelable.Creator {
    a() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        try {
            return com.google.android.gms.fido.u2f.api.common.ChannelIdValue.L2(parcel.readInt());
        } catch (com.google.android.gms.fido.u2f.api.common.ChannelIdValue.a e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.fido.u2f.api.common.ChannelIdValue.ChannelIdValueType[i9];
    }
}
