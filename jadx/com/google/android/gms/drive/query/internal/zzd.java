package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzd extends zza {
    public static final Parcelable.Creator<zzd> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private final MetadataBundle f13164a;

    /* renamed from: b, reason: collision with root package name */
    private final L3.a f13165b;

    zzd(MetadataBundle metadataBundle) {
        this.f13164a = metadataBundle;
        this.f13165b = d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        return cVar.k(this.f13165b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13164a, i5, false);
        A3.b.b(parcel, a5);
    }
}
