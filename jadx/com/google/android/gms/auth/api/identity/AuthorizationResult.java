package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;
import q3.C2297a;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AuthorizationResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = new C2297a();

    /* renamed from: a, reason: collision with root package name */
    private final String f12474a;

    /* renamed from: b, reason: collision with root package name */
    private final String f12475b;

    /* renamed from: c, reason: collision with root package name */
    private final String f12476c;

    /* renamed from: d, reason: collision with root package name */
    private final List f12477d;

    /* renamed from: e, reason: collision with root package name */
    private final GoogleSignInAccount f12478e;

    /* renamed from: f, reason: collision with root package name */
    private final PendingIntent f12479f;

    public AuthorizationResult(String str, String str2, String str3, List list, GoogleSignInAccount googleSignInAccount, PendingIntent pendingIntent) {
        this.f12474a = str;
        this.f12475b = str2;
        this.f12476c = str3;
        this.f12477d = (List) AbstractC2546k.l(list);
        this.f12479f = pendingIntent;
        this.f12478e = googleSignInAccount;
    }

    public String I2() {
        return this.f12475b;
    }

    public List J2() {
        return this.f12477d;
    }

    public PendingIntent K2() {
        return this.f12479f;
    }

    public String L2() {
        return this.f12474a;
    }

    public GoogleSignInAccount M2() {
        return this.f12478e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return AbstractC2544i.a(this.f12474a, authorizationResult.f12474a) && AbstractC2544i.a(this.f12475b, authorizationResult.f12475b) && AbstractC2544i.a(this.f12476c, authorizationResult.f12476c) && AbstractC2544i.a(this.f12477d, authorizationResult.f12477d) && AbstractC2544i.a(this.f12479f, authorizationResult.f12479f) && AbstractC2544i.a(this.f12478e, authorizationResult.f12478e);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f12474a, this.f12475b, this.f12476c, this.f12477d, this.f12479f, this.f12478e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.w(parcel, 1, L2(), false);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.w(parcel, 3, this.f12476c, false);
        A3.b.y(parcel, 4, J2(), false);
        A3.b.u(parcel, 5, M2(), i5, false);
        A3.b.u(parcel, 6, K2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
