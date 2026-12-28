package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AccountChangeEventsResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEventsResponse> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    final int f12424a;

    /* renamed from: b, reason: collision with root package name */
    final List f12425b;

    AccountChangeEventsResponse(int i5, List list) {
        this.f12424a = i5;
        this.f12425b = (List) AbstractC2546k.l(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12424a);
        A3.b.A(parcel, 2, this.f12425b, false);
        A3.b.b(parcel, a5);
    }
}
