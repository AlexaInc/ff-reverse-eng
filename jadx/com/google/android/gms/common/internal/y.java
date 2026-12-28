package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class y implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M5 = A3.a.M(parcel);
        Bundle bundle = null;
        Feature[] featureArr = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int i5 = 0;
        while (parcel.dataPosition() < M5) {
            int D5 = A3.a.D(parcel);
            int w5 = A3.a.w(D5);
            if (w5 == 1) {
                bundle = A3.a.f(parcel, D5);
            } else if (w5 == 2) {
                featureArr = (Feature[]) A3.a.t(parcel, D5, Feature.CREATOR);
            } else if (w5 == 3) {
                i5 = A3.a.F(parcel, D5);
            } else if (w5 != 4) {
                A3.a.L(parcel, D5);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) A3.a.p(parcel, D5, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        A3.a.v(parcel, M5);
        return new zzj(bundle, featureArr, i5, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i5) {
        return new zzj[i5];
    }
}
