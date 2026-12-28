package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new y();

    /* renamed from: a, reason: collision with root package name */
    Bundle f12940a;

    /* renamed from: b, reason: collision with root package name */
    Feature[] f12941b;

    /* renamed from: c, reason: collision with root package name */
    int f12942c;

    /* renamed from: d, reason: collision with root package name */
    ConnectionTelemetryConfiguration f12943d;

    zzj(Bundle bundle, Feature[] featureArr, int i5, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f12940a = bundle;
        this.f12941b = featureArr;
        this.f12942c = i5;
        this.f12943d = connectionTelemetryConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.f(parcel, 1, this.f12940a, false);
        A3.b.z(parcel, 2, this.f12941b, i5, false);
        A3.b.n(parcel, 3, this.f12942c);
        A3.b.u(parcel, 4, this.f12943d, i5, false);
        A3.b.b(parcel, a5);
    }
}
