package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.G;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new G();

    /* renamed from: a, reason: collision with root package name */
    private final RootTelemetryConfiguration f12814a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12815b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12816c;

    /* renamed from: d, reason: collision with root package name */
    private final int[] f12817d;

    /* renamed from: e, reason: collision with root package name */
    private final int f12818e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f12819f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z5, boolean z6, int[] iArr, int i5, int[] iArr2) {
        this.f12814a = rootTelemetryConfiguration;
        this.f12815b = z5;
        this.f12816c = z6;
        this.f12817d = iArr;
        this.f12818e = i5;
        this.f12819f = iArr2;
    }

    public int I2() {
        return this.f12818e;
    }

    public int[] J2() {
        return this.f12817d;
    }

    public int[] K2() {
        return this.f12819f;
    }

    public boolean L2() {
        return this.f12815b;
    }

    public boolean M2() {
        return this.f12816c;
    }

    public final RootTelemetryConfiguration N2() {
        return this.f12814a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f12814a, i5, false);
        A3.b.c(parcel, 2, L2());
        A3.b.c(parcel, 3, M2());
        A3.b.o(parcel, 4, J2(), false);
        A3.b.n(parcel, 5, I2());
        A3.b.o(parcel, 6, K2(), false);
        A3.b.b(parcel, a5);
    }
}
