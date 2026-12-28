package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e implements android.os.Parcelable.Creator {
    public static final com.google.android.gms.common.api.ApiMetadata a(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        boolean z9 = false;
        com.google.android.gms.common.api.ComplianceOptions complianceOptions = null;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                complianceOptions = (com.google.android.gms.common.api.ComplianceOptions) A3.a.p(parcel, D9, com.google.android.gms.common.api.ComplianceOptions.CREATOR);
            } else if (w9 != 2) {
                A3.a.L(parcel, D9);
            } else {
                z9 = A3.a.x(parcel, D9);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.api.ApiMetadata(complianceOptions, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        return a(parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.api.ApiMetadata[i9];
    }
}
