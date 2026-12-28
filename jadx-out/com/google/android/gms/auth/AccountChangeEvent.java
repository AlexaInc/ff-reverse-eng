package com.google.android.gms.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AccountChangeEvent extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.AccountChangeEvent> CREATOR = new com.google.android.gms.auth.a();

    /* renamed from: a, reason: collision with root package name */
    final int f15497a;

    /* renamed from: b, reason: collision with root package name */
    final long f15498b;

    /* renamed from: c, reason: collision with root package name */
    final java.lang.String f15499c;

    /* renamed from: d, reason: collision with root package name */
    final int f15500d;

    /* renamed from: e, reason: collision with root package name */
    final int f15501e;

    /* renamed from: f, reason: collision with root package name */
    final java.lang.String f15502f;

    AccountChangeEvent(int i9, long j9, java.lang.String str, int i10, int i11, java.lang.String str2) {
        this.f15497a = i9;
        this.f15498b = j9;
        this.f15499c = (java.lang.String) z3.AbstractC3519k.l(str);
        this.f15500d = i10;
        this.f15501e = i11;
        this.f15502f = str2;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        com.google.android.gms.auth.AccountChangeEvent accountChangeEvent = (com.google.android.gms.auth.AccountChangeEvent) obj;
        return this.f15497a == accountChangeEvent.f15497a && this.f15498b == accountChangeEvent.f15498b && z3.AbstractC3517i.a(this.f15499c, accountChangeEvent.f15499c) && this.f15500d == accountChangeEvent.f15500d && this.f15501e == accountChangeEvent.f15501e && z3.AbstractC3517i.a(this.f15502f, accountChangeEvent.f15502f);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(java.lang.Integer.valueOf(this.f15497a), java.lang.Long.valueOf(this.f15498b), this.f15499c, java.lang.Integer.valueOf(this.f15500d), java.lang.Integer.valueOf(this.f15501e), this.f15502f);
    }

    public java.lang.String toString() {
        int i9 = this.f15500d;
        java.lang.String str = i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "UNKNOWN" : "RENAMED_TO" : "RENAMED_FROM" : "REMOVED" : "ADDED";
        return "AccountChangeEvent {accountName = " + this.f15499c + ", changeType = " + str + ", changeData = " + this.f15502f + ", eventIndex = " + this.f15501e + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15497a);
        A3.b.r(parcel, 2, this.f15498b);
        A3.b.w(parcel, 3, this.f15499c, false);
        A3.b.n(parcel, 4, this.f15500d);
        A3.b.n(parcel, 5, this.f15501e);
        A3.b.w(parcel, 6, this.f15502f, false);
        A3.b.b(parcel, a9);
    }
}
