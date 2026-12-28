package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzb<T> extends zza {
    public static final a CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final zzx f13161a;

    /* renamed from: b, reason: collision with root package name */
    private final MetadataBundle f13162b;

    /* renamed from: c, reason: collision with root package name */
    private final L3.a f13163c;

    zzb(zzx zzxVar, MetadataBundle metadataBundle) {
        this.f13161a = zzxVar;
        this.f13162b = metadataBundle;
        this.f13163c = d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        zzx zzxVar = this.f13161a;
        L3.a aVar = this.f13163c;
        return cVar.j(zzxVar, aVar, this.f13162b.I2(aVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13161a, i5, false);
        A3.b.u(parcel, 2, this.f13162b, i5, false);
        A3.b.b(parcel, a5);
    }
}
