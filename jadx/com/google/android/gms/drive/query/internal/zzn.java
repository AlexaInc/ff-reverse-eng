package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzn<T> extends zza {
    public static final e CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final MetadataBundle f13169a;

    /* renamed from: b, reason: collision with root package name */
    private final L3.a f13170b;

    zzn(MetadataBundle metadataBundle) {
        this.f13169a = metadataBundle;
        this.f13170b = d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        L3.a aVar = this.f13170b;
        return cVar.h(aVar, this.f13169a.I2(aVar));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13169a, i5, false);
        A3.b.b(parcel, a5);
    }
}
