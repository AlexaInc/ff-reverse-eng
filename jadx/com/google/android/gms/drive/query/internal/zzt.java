package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzt extends zza {
    public static final Parcelable.Creator<zzt> CREATOR = new O3.e();

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        return cVar.e();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        A3.b.b(parcel, A3.b.a(parcel));
    }
}
