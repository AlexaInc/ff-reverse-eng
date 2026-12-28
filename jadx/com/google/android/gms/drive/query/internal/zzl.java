package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zzl extends zza {
    public static final Parcelable.Creator<zzl> CREATOR = new O3.d();

    /* renamed from: a, reason: collision with root package name */
    private final String f13168a;

    public zzl(String str) {
        this.f13168a = str;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final Object X0(O3.c cVar) {
        return cVar.l(this.f13168a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f13168a, false);
        A3.b.b(parcel, a5);
    }
}
