package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzn<T> extends com.google.android.gms.drive.query.internal.zza {
    public static final com.google.android.gms.drive.query.internal.e CREATOR = new com.google.android.gms.drive.query.internal.e();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f16252a;

    /* renamed from: b, reason: collision with root package name */
    private final L3.a f16253b;

    zzn(com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        this.f16252a = metadataBundle;
        this.f16253b = com.google.android.gms.drive.query.internal.d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final java.lang.Object X0(O3.c cVar) {
        L3.a aVar = this.f16253b;
        return cVar.h(aVar, this.f16252a.I2(aVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16252a, i9, false);
        A3.b.b(parcel, a9);
    }
}
