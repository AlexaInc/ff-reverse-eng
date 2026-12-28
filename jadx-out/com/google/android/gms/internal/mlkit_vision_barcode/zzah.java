package com.google.android.gms.internal.mlkit_vision_barcode;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zzah extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.internal.mlkit_vision_barcode.zzah> CREATOR = new k4.C2477i();

    /* renamed from: a, reason: collision with root package name */
    public int f18055a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18056b;

    public zzah() {
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.internal.mlkit_vision_barcode.zzah)) {
            return false;
        }
        com.google.android.gms.internal.mlkit_vision_barcode.zzah zzahVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzah) obj;
        return this.f18055a == zzahVar.f18055a && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(this.f18056b), java.lang.Boolean.valueOf(zzahVar.f18056b));
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f18055a), java.lang.Boolean.valueOf(this.f18056b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 2, this.f18055a);
        A3.b.c(parcel, 3, this.f18056b);
        A3.b.b(parcel, a9);
    }

    public zzah(int i9, boolean z9) {
        this.f18055a = i9;
        this.f18056b = z9;
    }
}
