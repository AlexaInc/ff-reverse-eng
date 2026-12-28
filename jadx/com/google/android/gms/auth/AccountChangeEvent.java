package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AccountChangeEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f12414a;

    /* renamed from: b, reason: collision with root package name */
    final long f12415b;

    /* renamed from: c, reason: collision with root package name */
    final String f12416c;

    /* renamed from: d, reason: collision with root package name */
    final int f12417d;

    /* renamed from: e, reason: collision with root package name */
    final int f12418e;

    /* renamed from: f, reason: collision with root package name */
    final String f12419f;

    AccountChangeEvent(int i5, long j5, String str, int i6, int i7, String str2) {
        this.f12414a = i5;
        this.f12415b = j5;
        this.f12416c = (String) AbstractC2546k.l(str);
        this.f12417d = i6;
        this.f12418e = i7;
        this.f12419f = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
        return this.f12414a == accountChangeEvent.f12414a && this.f12415b == accountChangeEvent.f12415b && AbstractC2544i.a(this.f12416c, accountChangeEvent.f12416c) && this.f12417d == accountChangeEvent.f12417d && this.f12418e == accountChangeEvent.f12418e && AbstractC2544i.a(this.f12419f, accountChangeEvent.f12419f);
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(this.f12414a), Long.valueOf(this.f12415b), this.f12416c, Integer.valueOf(this.f12417d), Integer.valueOf(this.f12418e), this.f12419f);
    }

    public String toString() {
        int i5 = this.f12417d;
        String str = i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "UNKNOWN" : "RENAMED_TO" : "RENAMED_FROM" : "REMOVED" : "ADDED";
        return "AccountChangeEvent {accountName = " + this.f12416c + ", changeType = " + str + ", changeData = " + this.f12419f + ", eventIndex = " + this.f12418e + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.n(parcel, 1, this.f12414a);
        A3.b.r(parcel, 2, this.f12415b);
        A3.b.w(parcel, 3, this.f12416c, false);
        A3.b.n(parcel, 4, this.f12417d);
        A3.b.n(parcel, 5, this.f12418e);
        A3.b.w(parcel, 6, this.f12419f, false);
        A3.b.b(parcel, a5);
    }
}
