package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class v implements Parcelable.Creator {
    v() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        try {
            return COSEAlgorithmIdentifier.i(parcel.readInt());
        } catch (COSEAlgorithmIdentifier.a e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new COSEAlgorithmIdentifier[i5];
    }
}
