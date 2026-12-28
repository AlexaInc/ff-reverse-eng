package com.google.android.gms.drive.events;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zze extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.drive.events.zze> CREATOR = new com.google.android.gms.drive.events.a();

    /* renamed from: a, reason: collision with root package name */
    private final int f16201a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16202b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.List f16203c;

    zze(int i9, boolean z9, java.util.List list) {
        this.f16201a = i9;
        this.f16202b = z9;
        this.f16203c = list;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj != null && obj.getClass() == com.google.android.gms.drive.events.zze.class) {
            if (obj == this) {
                return true;
            }
            com.google.android.gms.drive.events.zze zzeVar = (com.google.android.gms.drive.events.zze) obj;
            if (z3.AbstractC3517i.a(this.f16203c, zzeVar.f16203c) && this.f16201a == zzeVar.f16201a && this.f16202b == zzeVar.f16202b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16203c, java.lang.Integer.valueOf(this.f16201a), java.lang.Boolean.valueOf(this.f16202b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f16201a);
        A3.b.c(parcel, 3, this.f16202b);
        A3.b.A(parcel, 4, this.f16203c, false);
        A3.b.b(parcel, a9);
    }
}
