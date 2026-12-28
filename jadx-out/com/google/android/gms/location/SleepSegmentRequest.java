package com.google.android.gms.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SleepSegmentRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.location.SleepSegmentRequest> CREATOR = new p4.n();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f18752a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18753b;

    public SleepSegmentRequest(java.util.List list, int i9) {
        this.f18752a = list;
        this.f18753b = i9;
    }

    public int I2() {
        return this.f18753b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.location.SleepSegmentRequest)) {
            return false;
        }
        com.google.android.gms.location.SleepSegmentRequest sleepSegmentRequest = (com.google.android.gms.location.SleepSegmentRequest) obj;
        return z3.AbstractC3517i.a(this.f18752a, sleepSegmentRequest.f18752a) && this.f18753b == sleepSegmentRequest.f18753b;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f18752a, java.lang.Integer.valueOf(this.f18753b));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        z3.AbstractC3519k.l(parcel);
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, this.f18752a, false);
        A3.b.n(parcel, 2, I2());
        A3.b.b(parcel, a9);
    }
}
