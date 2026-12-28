package com.google.android.gms.drive.metadata.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ParentDriveIdSet extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.metadata.internal.ParentDriveIdSet> CREATOR = new com.google.android.gms.drive.metadata.internal.c();

    /* renamed from: a, reason: collision with root package name */
    final java.util.List f16219a;

    ParentDriveIdSet(java.util.List list) {
        this.f16219a = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 2, this.f16219a, false);
        A3.b.b(parcel, a9);
    }
}
