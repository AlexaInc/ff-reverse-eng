package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class y implements android.os.Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ java.lang.Object createFromParcel(android.os.Parcel parcel) {
        int M9 = A3.a.M(parcel);
        android.os.Bundle bundle = null;
        com.google.android.gms.common.Feature[] featureArr = null;
        com.google.android.gms.common.internal.ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int i9 = 0;
        while (parcel.dataPosition() < M9) {
            int D9 = A3.a.D(parcel);
            int w9 = A3.a.w(D9);
            if (w9 == 1) {
                bundle = A3.a.f(parcel, D9);
            } else if (w9 == 2) {
                featureArr = (com.google.android.gms.common.Feature[]) A3.a.t(parcel, D9, com.google.android.gms.common.Feature.CREATOR);
            } else if (w9 == 3) {
                i9 = A3.a.F(parcel, D9);
            } else if (w9 != 4) {
                A3.a.L(parcel, D9);
            } else {
                connectionTelemetryConfiguration = (com.google.android.gms.common.internal.ConnectionTelemetryConfiguration) A3.a.p(parcel, D9, com.google.android.gms.common.internal.ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        A3.a.v(parcel, M9);
        return new com.google.android.gms.common.internal.zzj(bundle, featureArr, i9, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i9) {
        return new com.google.android.gms.common.internal.zzj[i9];
    }
}
