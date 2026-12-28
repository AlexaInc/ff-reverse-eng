package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ClientIdentity extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.ClientIdentity> CREATOR = new z3.q();

    /* renamed from: a, reason: collision with root package name */
    public final int f15895a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f15896b;

    public ClientIdentity(int i9, java.lang.String str) {
        this.f15895a = i9;
        this.f15896b = str;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.common.internal.ClientIdentity)) {
            return false;
        }
        com.google.android.gms.common.internal.ClientIdentity clientIdentity = (com.google.android.gms.common.internal.ClientIdentity) obj;
        return clientIdentity.f15895a == this.f15895a && z3.AbstractC3517i.a(clientIdentity.f15896b, this.f15896b);
    }

    public final int hashCode() {
        return this.f15895a;
    }

    public final java.lang.String toString() {
        return this.f15895a + ":" + this.f15896b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f15895a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.w(parcel, 2, this.f15896b, false);
        A3.b.b(parcel, a9);
    }
}
