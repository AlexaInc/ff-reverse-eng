package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import java.util.Collection;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzp<T> extends zza {
    public static final f CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    private final MetadataBundle f13171a;

    /* renamed from: b, reason: collision with root package name */
    private final L3.c f13172b;

    zzp(MetadataBundle metadataBundle) {
        this.f13171a = metadataBundle;
        this.f13172b = (L3.c) d.a(metadataBundle);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        L3.c cVar2 = this.f13172b;
        return cVar.f(cVar2, ((Collection) this.f13171a.I2(cVar2)).iterator().next());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13171a, i5, false);
        A3.b.b(parcel, a5);
    }
}
