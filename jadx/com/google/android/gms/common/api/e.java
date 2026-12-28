package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Parcelable.Creator {
    public static final ApiMetadata a(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        boolean z5 = false;
        ComplianceOptions complianceOptions = null;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                complianceOptions = (ComplianceOptions) A3.a.p(parcel, D5, ComplianceOptions.CREATOR);
            } else if (w5 != 2) {
                A3.a.L(parcel, D5);
            } else {
                z5 = A3.a.x(parcel, D5);
            }
        }
        A3.a.v(parcel, M5);
        return new ApiMetadata(complianceOptions, z5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new ApiMetadata[i5];
    }
}
