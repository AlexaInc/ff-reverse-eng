package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzp<T> extends com.google.android.gms.drive.query.internal.zza {
    public static final com.google.android.gms.drive.query.internal.f CREATOR = new com.google.android.gms.drive.query.internal.f();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.drive.metadata.internal.MetadataBundle f16254a;

    /* renamed from: b, reason: collision with root package name */
    private final L3.c f16255b;

    zzp(com.google.android.gms.drive.metadata.internal.MetadataBundle metadataBundle) {
        this.f16254a = metadataBundle;
        this.f16255b = (L3.c) com.google.android.gms.drive.query.internal.d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final java.lang.Object X0(O3.c cVar) {
        L3.c cVar2 = this.f16255b;
        return cVar.f(cVar2, ((java.util.Collection) this.f16254a.I2(cVar2)).iterator().next());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f16254a, i9, false);
        A3.b.b(parcel, a9);
    }
}
