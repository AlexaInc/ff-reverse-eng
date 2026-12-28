package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzr extends com.google.android.gms.drive.query.internal.zza {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.internal.zzr> CREATOR = new com.google.android.gms.drive.query.internal.g();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzx f16256a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f16257b;

    zzr(com.google.android.gms.drive.query.internal.zzx zzxVar, java.util.List list) {
        this.f16256a = zzxVar;
        this.f16257b = list;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final java.lang.Object X0(O3.c cVar) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = this.f16257b.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.google.android.gms.drive.query.internal.FilterHolder) it.next()).I2().X0(cVar));
        }
        return cVar.i(this.f16256a, arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16256a, i9, false);
        A3.b.A(parcel, 2, this.f16257b, false);
        A3.b.b(parcel, a9);
    }
}
