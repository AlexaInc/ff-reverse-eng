package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GetSignInIntentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final String f12508a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12509b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12510c;

    /* renamed from: d, reason: collision with root package name */
    private final String f12511d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f12512e;

    /* renamed from: f, reason: collision with root package name */
    private final int f12513f;

    GetSignInIntentRequest(String str, String str2, String str3, String str4, boolean z5, int i5) {
        AbstractC2546k.l(str);
        this.f12508a = str;
        this.f12509b = str2;
        this.f12510c = str3;
        this.f12511d = str4;
        this.f12512e = z5;
        this.f12513f = i5;
    }

    public String I2() {
        return this.f12509b;
    }

    public String J2() {
        return this.f12511d;
    }

    public String K2() {
        return this.f12508a;
    }

    public boolean L2() {
        return this.f12512e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return AbstractC2544i.a(this.f12508a, getSignInIntentRequest.f12508a) && AbstractC2544i.a(this.f12511d, getSignInIntentRequest.f12511d) && AbstractC2544i.a(this.f12509b, getSignInIntentRequest.f12509b) && AbstractC2544i.a(Boolean.valueOf(this.f12512e), Boolean.valueOf(getSignInIntentRequest.f12512e)) && this.f12513f == getSignInIntentRequest.f12513f;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12508a, this.f12509b, this.f12511d, Boolean.valueOf(this.f12512e), Integer.valueOf(this.f12513f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, K2(), false);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.w(parcel, 3, this.f12510c, false);
        A3.b.w(parcel, 4, J2(), false);
        A3.b.c(parcel, 5, L2());
        A3.b.n(parcel, 6, this.f12513f);
        A3.b.b(parcel, a5);
    }
}
