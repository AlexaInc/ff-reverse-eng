package com.google.android.gms.internal.drive;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzei extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.drive.zzei> CREATOR = new com.google.android.gms.internal.drive.C1197d();

    /* renamed from: a, reason: collision with root package name */
    private int f17149a;

    /* renamed from: b, reason: collision with root package name */
    private int f17150b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17151c;

    public zzei(int i9, int i10, boolean z9) {
        this.f17149a = i9;
        this.f17150b = i10;
        this.f17151c = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f17149a);
        A3.b.n(parcel, 3, this.f17150b);
        A3.b.c(parcel, 4, this.f17151c);
        A3.b.b(parcel, a9);
    }
}
