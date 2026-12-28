package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzgq extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzgq> CREATOR = new com.google.android.gms.internal.drive.D();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.query.Query f17199a;

    public zzgq(com.google.android.gms.drive.query.Query query) {
        this.f17199a = query;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17199a, i9, false);
        A3.b.b(parcel, a9);
    }
}
