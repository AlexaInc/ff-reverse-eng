package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzb<T> extends com.google.android.gms.drive.query.internal.zza {
    public static final com.google.android.gms.drive.query.internal.a CREATOR = new com.google.android.gms.drive.query.internal.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.query.internal.zzx f16244a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f16245b;

    /* renamed from: c, reason: collision with root package name */
    private final L3.a f16246c;

    zzb(com.google.android.gms.drive.query.internal.zzx zzxVar, com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        this.f16244a = zzxVar;
        this.f16245b = metadataBundle;
        this.f16246c = com.google.android.gms.drive.query.internal.d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final java.lang.Object X0(O3.c cVar) {
        com.google.android.gms.drive.query.internal.zzx zzxVar = this.f16244a;
        L3.a aVar = this.f16246c;
        return cVar.j(zzxVar, aVar, this.f16245b.I2(aVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16244a, i9, false);
        A3.b.u(parcel, 2, this.f16245b, i9, false);
        A3.b.b(parcel, a9);
    }
}
