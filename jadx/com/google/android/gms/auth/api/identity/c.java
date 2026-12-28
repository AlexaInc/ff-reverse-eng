package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            if (A3.a.w(D5) != 1) {
                A3.a.L(parcel, D5);
            } else {
                i5 = A3.a.F(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new GetPhoneNumberHintIntentRequest(i5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new GetPhoneNumberHintIntentRequest[i5];
    }
}
