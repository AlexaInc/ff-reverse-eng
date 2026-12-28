package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AccountChangeEventsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    final int f12420a;

    /* renamed from: b, reason: collision with root package name */
    int f12421b;

    /* renamed from: c, reason: collision with root package name */
    String f12422c;

    /* renamed from: d, reason: collision with root package name */
    Account f12423d;

    AccountChangeEventsRequest(int i5, int i6, String str, Account account) {
        this.f12420a = i5;
        this.f12421b = i6;
        this.f12422c = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.f12423d = account;
        } else {
            this.f12423d = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12420a);
        A3.b.n(parcel, 2, this.f12421b);
        A3.b.w(parcel, 3, this.f12422c, false);
        A3.b.u(parcel, 4, this.f12423d, i5, false);
        A3.b.b(parcel, a5);
    }
}
