package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TelemetryData extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.TelemetryData> CREATOR = new z3.r();

    /* renamed from: a, reason: collision with root package name */
    private final int f15938a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.List f15939b;

    public TelemetryData(int i9, java.util.List list) {
        this.f15938a = i9;
        this.f15939b = list;
    }

    public final int I2() {
        return this.f15938a;
    }

    public final java.util.List J2() {
        return this.f15939b;
    }

    public final void K2(com.google.android.gms.common.internal.MethodInvocation methodInvocation) {
        if (this.f15939b == null) {
            this.f15939b = new java.util.ArrayList();
        }
        this.f15939b.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15938a);
        A3.b.A(parcel, 2, this.f15939b, false);
        A3.b.b(parcel, a9);
    }
}
