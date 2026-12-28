package com.google.android.gms.auth;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AccountChangeEventsRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.AccountChangeEventsRequest> CREATOR = new com.google.android.gms.auth.b();

    /* renamed from: a, reason: collision with root package name */
    final int f15503a;

    /* renamed from: b, reason: collision with root package name */
    int f15504b;

    /* renamed from: c, reason: collision with root package name */
    java.lang.String f15505c;

    /* renamed from: d, reason: collision with root package name */
    android.accounts.Account f15506d;

    AccountChangeEventsRequest(int i9, int i10, java.lang.String str, android.accounts.Account account) {
        this.f15503a = i9;
        this.f15504b = i10;
        this.f15505c = str;
        if (account != null || android.text.TextUtils.isEmpty(str)) {
            this.f15506d = account;
        } else {
            this.f15506d = new android.accounts.Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f15503a);
        A3.b.n(parcel, 2, this.f15504b);
        A3.b.w(parcel, 3, this.f15505c, false);
        A3.b.u(parcel, 4, this.f15506d, i9, false);
        A3.b.b(parcel, a9);
    }
}
