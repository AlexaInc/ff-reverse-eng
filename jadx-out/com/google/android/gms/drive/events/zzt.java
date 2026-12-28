package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzt extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.zzt> CREATOR = new K3.e();

    /* renamed from: a, reason: collision with root package name */
    private final int f16208a;

    public zzt(int i9) {
        this.f16208a = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f16208a);
        A3.b.b(parcel, a9);
    }
}
