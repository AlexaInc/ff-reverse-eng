package com.google.android.gms.auth.api.identity;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AuthorizationResult extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.AuthorizationResult> CREATOR = new q3.C3140a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f15557a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15558b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15559c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.List f15560d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.auth.api.signin.GoogleSignInAccount f15561e;

    /* renamed from: f, reason: collision with root package name */
    private final android.app.PendingIntent f15562f;

    public AuthorizationResult(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.List list, com.google.android.gms.auth.api.signin.GoogleSignInAccount googleSignInAccount, android.app.PendingIntent pendingIntent) {
        this.f15557a = str;
        this.f15558b = str2;
        this.f15559c = str3;
        this.f15560d = (java.util.List) z3.AbstractC3519k.l(list);
        this.f15562f = pendingIntent;
        this.f15561e = googleSignInAccount;
    }

    public java.lang.String I2() {
        return this.f15558b;
    }

    public java.util.List J2() {
        return this.f15560d;
    }

    public android.app.PendingIntent K2() {
        return this.f15562f;
    }

    public java.lang.String L2() {
        return this.f15557a;
    }

    public com.google.android.gms.auth.api.signin.GoogleSignInAccount M2() {
        return this.f15561e;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.AuthorizationResult)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.AuthorizationResult authorizationResult = (com.google.android.gms.auth.api.identity.AuthorizationResult) obj;
        return z3.AbstractC3517i.a(this.f15557a, authorizationResult.f15557a) && z3.AbstractC3517i.a(this.f15558b, authorizationResult.f15558b) && z3.AbstractC3517i.a(this.f15559c, authorizationResult.f15559c) && z3.AbstractC3517i.a(this.f15560d, authorizationResult.f15560d) && z3.AbstractC3517i.a(this.f15562f, authorizationResult.f15562f) && z3.AbstractC3517i.a(this.f15561e, authorizationResult.f15561e);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15557a, this.f15558b, this.f15559c, this.f15560d, this.f15562f, this.f15561e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, L2(), false);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.w(parcel, 3, this.f15559c, false);
        A3.b.y(parcel, 4, J2(), false);
        A3.b.u(parcel, 5, M2(), i9, false);
        A3.b.u(parcel, 6, K2(), i9, false);
        A3.b.b(parcel, a9);
    }
}
