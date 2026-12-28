package com.google.android.gms.internal.location;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzj extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    /* renamed from: a, reason: collision with root package name */
    final com.google.android.gms.location.zzs f17288a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.List f17289b;

    /* renamed from: c, reason: collision with root package name */
    final java.lang.String f17290c;

    /* renamed from: d, reason: collision with root package name */
    static final java.util.List f17286d = java.util.Collections.EMPTY_LIST;

    /* renamed from: e, reason: collision with root package name */
    static final com.google.android.gms.location.zzs f17287e = new com.google.android.gms.location.zzs();
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.location.zzj> CREATOR = new com.google.android.gms.internal.location.d();

    zzj(com.google.android.gms.location.zzs zzsVar, java.util.List list, java.lang.String str) {
        this.f17288a = zzsVar;
        this.f17289b = list;
        this.f17290c = str;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.internal.location.zzj)) {
            return false;
        }
        com.google.android.gms.internal.location.zzj zzjVar = (com.google.android.gms.internal.location.zzj) obj;
        return z3.AbstractC3517i.a(this.f17288a, zzjVar.f17288a) && z3.AbstractC3517i.a(this.f17289b, zzjVar.f17289b) && z3.AbstractC3517i.a(this.f17290c, zzjVar.f17290c);
    }

    public final int hashCode() {
        return this.f17288a.hashCode();
    }

    public final java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f17288a);
        java.lang.String valueOf2 = java.lang.String.valueOf(this.f17289b);
        java.lang.String str = this.f17290c;
        int length = valueOf.length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(length + 77 + valueOf2.length() + java.lang.String.valueOf(str).length());
        sb.append("DeviceOrientationRequestInternal{deviceOrientationRequest=");
        sb.append(valueOf);
        sb.append(", clients=");
        sb.append(valueOf2);
        sb.append(", tag='");
        sb.append(str);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, this.f17288a, i9, false);
        A3.b.A(parcel, 2, this.f17289b, false);
        A3.b.w(parcel, 3, this.f17290c, false);
        A3.b.b(parcel, a9);
    }
}
