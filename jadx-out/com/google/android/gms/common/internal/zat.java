package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class zat extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.internal.zat> CREATOR = new com.google.android.gms.common.internal.k();

    /* renamed from: a, reason: collision with root package name */
    final int f16009a;

    /* renamed from: b, reason: collision with root package name */
    private final android.accounts.Account f16010b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16011c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.auth.api.signin.GoogleSignInAccount f16012d;

    zat(int i9, android.accounts.Account account, int i10, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        this.f16009a = i9;
        this.f16010b = account;
        this.f16011c = i10;
        this.f16012d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        int i10 = this.f16009a;
        int a9 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i10);
        A3.b.u(parcel, 2, this.f16010b, i9, false);
        A3.b.n(parcel, 3, this.f16011c);
        A3.b.u(parcel, 4, this.f16012d, i9, false);
        A3.b.b(parcel, a9);
    }

    public zat(android.accounts.Account account, int i9, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount) {
        this(2, account, i9, googleSignInAccount);
    }
}
