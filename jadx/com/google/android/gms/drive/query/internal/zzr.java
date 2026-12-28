package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzr extends zza {
    public static final Parcelable.Creator<zzr> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    private final zzx f13173a;

    /* renamed from: b, reason: collision with root package name */
    private final List f13174b;

    zzr(zzx zzxVar, List list) {
        this.f13173a = zzxVar;
        this.f13174b = list;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f13174b.iterator();
        while (it.hasNext()) {
            arrayList.add(((FilterHolder) it.next()).I2().X0(cVar));
        }
        return cVar.i(this.f13173a, arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f13173a, i5, false);
        A3.b.A(parcel, 2, this.f13174b, false);
        A3.b.b(parcel, a5);
    }
}
