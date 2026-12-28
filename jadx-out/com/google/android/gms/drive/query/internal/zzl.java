package com.google.android.gms.drive.query.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzl extends com.google.android.gms.drive.query.internal.zza {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.query.internal.zzl> CREATOR = new O3.d();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16251a;

    public zzl(java.lang.String str) {
        this.f16251a = str;
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final java.lang.Object X0(O3.c cVar) {
        return cVar.l(this.f16251a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, this.f16251a, false);
        A3.b.b(parcel, a9);
    }
}
