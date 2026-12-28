package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AuthorizationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f12465a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12466b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12467c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f12468d;

    /* renamed from: e, reason: collision with root package name */
    private final Account f12469e;

    /* renamed from: f, reason: collision with root package name */
    private final String f12470f;

    /* renamed from: g, reason: collision with root package name */
    private final String f12471g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f12472h;

    /* renamed from: i, reason: collision with root package name */
    private final Bundle f12473i;

    AuthorizationRequest(List list, String str, boolean z5, boolean z6, Account account, String str2, String str3, boolean z7, Bundle bundle) {
        boolean z8 = false;
        if (list != null && !list.isEmpty()) {
            z8 = true;
        }
        AbstractC2546k.b(z8, "requestedScopes cannot be null or empty");
        this.f12465a = list;
        this.f12466b = str;
        this.f12467c = z5;
        this.f12468d = z6;
        this.f12469e = account;
        this.f12470f = str2;
        this.f12471g = str3;
        this.f12472h = z7;
        this.f12473i = bundle;
    }

    public Account I2() {
        return this.f12469e;
    }

    public String J2() {
        return this.f12470f;
    }

    public List K2() {
        return this.f12465a;
    }

    public String L2() {
        return this.f12466b;
    }

    public boolean M2() {
        return this.f12472h;
    }

    public boolean N2() {
        return this.f12467c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        if (this.f12465a.size() == authorizationRequest.f12465a.size() && this.f12465a.containsAll(authorizationRequest.f12465a)) {
            Bundle bundle = authorizationRequest.f12473i;
            Bundle bundle2 = this.f12473i;
            if (bundle2 == null) {
                if (bundle == null) {
                    bundle = null;
                }
                return false;
            }
            if (bundle2 == null || bundle != null) {
                if (bundle2 != null) {
                    if (bundle2.size() != bundle.size()) {
                        return false;
                    }
                    for (String str : this.f12473i.keySet()) {
                        if (!AbstractC2544i.a(this.f12473i.getString(str), bundle.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.f12467c == authorizationRequest.f12467c && this.f12472h == authorizationRequest.f12472h && this.f12468d == authorizationRequest.f12468d && AbstractC2544i.a(this.f12466b, authorizationRequest.f12466b) && AbstractC2544i.a(this.f12469e, authorizationRequest.f12469e) && AbstractC2544i.a(this.f12470f, authorizationRequest.f12470f) && AbstractC2544i.a(this.f12471g, authorizationRequest.f12471g)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12465a, this.f12466b, Boolean.valueOf(this.f12467c), Boolean.valueOf(this.f12472h), Boolean.valueOf(this.f12468d), this.f12469e, this.f12470f, this.f12471g, this.f12473i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.A(parcel, 1, K2(), false);
        A3.b.w(parcel, 2, L2(), false);
        A3.b.c(parcel, 3, N2());
        A3.b.c(parcel, 4, this.f12468d);
        A3.b.u(parcel, 5, I2(), i5, false);
        A3.b.w(parcel, 6, J2(), false);
        A3.b.w(parcel, 7, this.f12471g, false);
        A3.b.c(parcel, 8, M2());
        A3.b.f(parcel, 9, this.f12473i, false);
        A3.b.b(parcel, a5);
    }
}
