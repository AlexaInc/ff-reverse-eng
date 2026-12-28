package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzo extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzo> CREATOR = new com.google.android.gms.internal.drive.p2();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.Contents f17230a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Boolean f17231b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17232c;

    public zzo(com.google.android.gms.drive.Contents contents, java.lang.Boolean bool, int i9) {
        this.f17230a = contents;
        this.f17231b = bool;
        this.f17232c = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, this.f17230a, i9, false);
        A3.b.e(parcel, 3, this.f17231b, false);
        A3.b.n(parcel, 4, this.f17232c);
        A3.b.b(parcel, a9);
    }
}
