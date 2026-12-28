package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzfl extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final long f17165a;

    /* renamed from: b, reason: collision with root package name */
    final long f17166b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17167c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f17168d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.List f17164e = java.util.Collections.EMPTY_LIST;
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzfl> CREATOR = new com.google.android.gms.internal.drive.C1230o();

    public zzfl(long j9, long j10, int i9, java.util.List list) {
        this.f17165a = j9;
        this.f17166b = j10;
        this.f17167c = i9;
        this.f17168d = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.r(parcel, 2, this.f17165a);
        A3.b.r(parcel, 3, this.f17166b);
        A3.b.n(parcel, 4, this.f17167c);
        A3.b.A(parcel, 5, this.f17168d, false);
        A3.b.b(parcel, a9);
    }
}
