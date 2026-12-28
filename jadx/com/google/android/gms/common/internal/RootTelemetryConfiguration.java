package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.F;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new F();

    /* renamed from: a, reason: collision with root package name */
    private final int f12850a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12851b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12852c;

    /* renamed from: d, reason: collision with root package name */
    private final int f12853d;

    /* renamed from: e, reason: collision with root package name */
    private final int f12854e;

    public RootTelemetryConfiguration(int i5, boolean z5, boolean z6, int i6, int i7) {
        this.f12850a = i5;
        this.f12851b = z5;
        this.f12852c = z6;
        this.f12853d = i6;
        this.f12854e = i7;
    }

    public int I2() {
        return this.f12853d;
    }

    public int J2() {
        return this.f12854e;
    }

    public boolean K2() {
        return this.f12851b;
    }

    public boolean L2() {
        return this.f12852c;
    }

    public int M2() {
        return this.f12850a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, M2());
        A3.b.c(parcel, 2, K2());
        A3.b.c(parcel, 3, L2());
        A3.b.n(parcel, 4, I2());
        A3.b.n(parcel, 5, J2());
        A3.b.b(parcel, a5);
    }
}
