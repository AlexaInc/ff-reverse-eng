package com.google.android.gms.measurement.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzpc extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.measurement.internal.zzpc> CREATOR = new com.google.android.gms.measurement.internal.G5();

    /* renamed from: a, reason: collision with root package name */
    public final java.util.List f19816a;

    zzpc(java.util.List list) {
        this.f19816a = list;
    }

    public static com.google.android.gms.measurement.internal.zzpc I2(r4.a0... a0VarArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList(1);
        arrayList.add(java.lang.Integer.valueOf(a0VarArr[0].a()));
        return new com.google.android.gms.measurement.internal.zzpc(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        java.util.List list = this.f19816a;
        int a9 = A3.b.a(parcel);
        A3.b.p(parcel, 1, list, false);
        A3.b.b(parcel, a9);
    }
}
