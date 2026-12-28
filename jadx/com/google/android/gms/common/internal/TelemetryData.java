package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TelemetryData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TelemetryData> CREATOR = new z3.r();

    /* renamed from: a, reason: collision with root package name */
    private final int f12855a;

    /* renamed from: b, reason: collision with root package name */
    private List f12856b;

    public TelemetryData(int i5, List list) {
        this.f12855a = i5;
        this.f12856b = list;
    }

    public final int I2() {
        return this.f12855a;
    }

    public final List J2() {
        return this.f12856b;
    }

    public final void K2(MethodInvocation methodInvocation) {
        if (this.f12856b == null) {
            this.f12856b = new ArrayList();
        }
        this.f12856b.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12855a);
        A3.b.A(parcel, 2, this.f12856b, false);
        A3.b.b(parcel, a5);
    }
}
