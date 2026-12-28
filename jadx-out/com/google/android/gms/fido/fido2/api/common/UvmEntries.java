package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class UvmEntries extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.UvmEntries> CREATOR = new com.google.android.gms.fido.fido2.api.common.k();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f16442a;

    UvmEntries(java.util.List list) {
        this.f16442a = list;
    }

    public java.util.List I2() {
        return this.f16442a;
    }

    public boolean equals(java.lang.Object obj) {
        java.util.List list;
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.UvmEntries)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.UvmEntries uvmEntries = (com.google.android.gms.fido.fido2.api.common.UvmEntries) obj;
        java.util.List list2 = this.f16442a;
        if (list2 == null && uvmEntries.f16442a == null) {
            return true;
        }
        return list2 != null && (list = uvmEntries.f16442a) != null && list2.containsAll(list) && uvmEntries.f16442a.containsAll(this.f16442a);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(new java.util.HashSet(this.f16442a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.A(parcel, 1, I2(), false);
        A3.b.b(parcel, a9);
    }
}
