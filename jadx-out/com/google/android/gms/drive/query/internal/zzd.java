package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzd extends com.google.android.gms.drive.query.internal.zza {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.internal.zzd> CREATOR = new com.google.android.gms.drive.query.internal.b();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f16247a;

    /* renamed from: b, reason: collision with root package name */
    private final L3.a f16248b;

    zzd(com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        this.f16247a = metadataBundle;
        this.f16248b = com.google.android.gms.drive.query.internal.d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final java.lang.Object X0(O3.c cVar) {
        return cVar.k(this.f16248b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16247a, i9, false);
        A3.b.b(parcel, a9);
    }
}
