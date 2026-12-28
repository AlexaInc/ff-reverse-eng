package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    final int f12926a;

    /* renamed from: b, reason: collision with root package name */
    private final Account f12927b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12928c;

    /* renamed from: d, reason: collision with root package name */
    private final GoogleSignInAccount f12929d;

    zat(int i5, Account account, int i6, GoogleSignInAccount googleSignInAccount) {
        this.f12926a = i5;
        this.f12927b = account;
        this.f12928c = i6;
        this.f12929d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6 = this.f12926a;
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, i6);
        A3.b.u(parcel, 2, this.f12927b, i5, false);
        A3.b.n(parcel, 3, this.f12928c);
        A3.b.u(parcel, 4, this.f12929d, i5, false);
        A3.b.b(parcel, a5);
    }

    public zat(Account account, int i5, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i5, googleSignInAccount);
    }
}
