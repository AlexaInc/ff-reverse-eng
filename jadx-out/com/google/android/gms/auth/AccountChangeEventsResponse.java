package com.google.android.gms.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AccountChangeEventsResponse extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.AccountChangeEventsResponse> CREATOR = new com.google.android.gms.auth.c();

    /* renamed from: a, reason: collision with root package name */
    final int f15507a;

    /* renamed from: b, reason: collision with root package name */
    final java.util.List f15508b;

    AccountChangeEventsResponse(int i9, java.util.List list) {
        this.f15507a = i9;
        this.f15508b = (java.util.List) z3.AbstractC3519k.l(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15507a);
        A3.b.A(parcel, 2, this.f15508b, false);
        A3.b.b(parcel, a9);
    }
}
