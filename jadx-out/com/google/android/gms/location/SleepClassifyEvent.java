package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SleepClassifyEvent extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.SleepClassifyEvent> CREATOR = new p4.l();

    /* renamed from: a, reason: collision with root package name */
    private final int f18738a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18739b;

    /* renamed from: c, reason: collision with root package name */
    private final int f18740c;

    /* renamed from: d, reason: collision with root package name */
    private final int f18741d;

    /* renamed from: e, reason: collision with root package name */
    private final int f18742e;

    /* renamed from: f, reason: collision with root package name */
    private final int f18743f;

    /* renamed from: g, reason: collision with root package name */
    private final int f18744g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f18745h;

    /* renamed from: i, reason: collision with root package name */
    private final int f18746i;

    public SleepClassifyEvent(int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z9, int i16) {
        this.f18738a = i9;
        this.f18739b = i10;
        this.f18740c = i11;
        this.f18741d = i12;
        this.f18742e = i13;
        this.f18743f = i14;
        this.f18744g = i15;
        this.f18745h = z9;
        this.f18746i = i16;
    }

    public int I2() {
        return this.f18739b;
    }

    public int J2() {
        return this.f18741d;
    }

    public int K2() {
        return this.f18740c;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.location.SleepClassifyEvent)) {
            return false;
        }
        com.google.android.gms.location.SleepClassifyEvent sleepClassifyEvent = (com.google.android.gms.location.SleepClassifyEvent) obj;
        return this.f18738a == sleepClassifyEvent.f18738a && this.f18739b == sleepClassifyEvent.f18739b;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18738a), java.lang.Integer.valueOf(this.f18739b));
    }

    public java.lang.String toString() {
        int i9 = this.f18738a;
        int i10 = this.f18739b;
        int i11 = this.f18740c;
        int i12 = this.f18741d;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(65);
        sb.append(i9);
        sb.append(" Conf:");
        sb.append(i10);
        sb.append(" Motion:");
        sb.append(i11);
        sb.append(" Light:");
        sb.append(i12);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f18738a);
        A3.b.n(parcel, 2, I2());
        A3.b.n(parcel, 3, K2());
        A3.b.n(parcel, 4, J2());
        A3.b.n(parcel, 5, this.f18742e);
        A3.b.n(parcel, 6, this.f18743f);
        A3.b.n(parcel, 7, this.f18744g);
        A3.b.c(parcel, 8, this.f18745h);
        A3.b.n(parcel, 9, this.f18746i);
        A3.b.b(parcel, a9);
    }
}
