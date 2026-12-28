package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AuthenticationExtensions extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions> CREATOR = new com.google.android.gms.fido.fido2.api.common.o();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension f16323a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzs f16324b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension f16325c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzz f16326d;

    /* renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzab f16327e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzad f16328f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzu f16329g;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzag f16330h;

    /* renamed from: i, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension f16331i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzai f16332j;

    AuthenticationExtensions(com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension fidoAppIdExtension, com.google.android.gms.fido.fido2.api.common.zzs zzsVar, com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension userVerificationMethodExtension, com.google.android.gms.fido.fido2.api.common.zzz zzzVar, com.google.android.gms.fido.fido2.api.common.zzab zzabVar, com.google.android.gms.fido.fido2.api.common.zzad zzadVar, com.google.android.gms.fido.fido2.api.common.zzu zzuVar, com.google.android.gms.fido.fido2.api.common.zzag zzagVar, com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, com.google.android.gms.fido.fido2.api.common.zzai zzaiVar) {
        this.f16323a = fidoAppIdExtension;
        this.f16325c = userVerificationMethodExtension;
        this.f16324b = zzsVar;
        this.f16326d = zzzVar;
        this.f16327e = zzabVar;
        this.f16328f = zzadVar;
        this.f16329g = zzuVar;
        this.f16330h = zzagVar;
        this.f16331i = googleThirdPartyPaymentExtension;
        this.f16332j = zzaiVar;
    }

    public com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension I2() {
        return this.f16323a;
    }

    public com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension J2() {
        return this.f16325c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions authenticationExtensions = (com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions) obj;
        return z3.AbstractC3517i.a(this.f16323a, authenticationExtensions.f16323a) && z3.AbstractC3517i.a(this.f16324b, authenticationExtensions.f16324b) && z3.AbstractC3517i.a(this.f16325c, authenticationExtensions.f16325c) && z3.AbstractC3517i.a(this.f16326d, authenticationExtensions.f16326d) && z3.AbstractC3517i.a(this.f16327e, authenticationExtensions.f16327e) && z3.AbstractC3517i.a(this.f16328f, authenticationExtensions.f16328f) && z3.AbstractC3517i.a(this.f16329g, authenticationExtensions.f16329g) && z3.AbstractC3517i.a(this.f16330h, authenticationExtensions.f16330h) && z3.AbstractC3517i.a(this.f16331i, authenticationExtensions.f16331i) && z3.AbstractC3517i.a(this.f16332j, authenticationExtensions.f16332j);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16323a, this.f16324b, this.f16325c, this.f16326d, this.f16327e, this.f16328f, this.f16329g, this.f16330h, this.f16331i, this.f16332j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, I2(), i9, false);
        A3.b.u(parcel, 3, this.f16324b, i9, false);
        A3.b.u(parcel, 4, J2(), i9, false);
        A3.b.u(parcel, 5, this.f16326d, i9, false);
        A3.b.u(parcel, 6, this.f16327e, i9, false);
        A3.b.u(parcel, 7, this.f16328f, i9, false);
        A3.b.u(parcel, 8, this.f16329g, i9, false);
        A3.b.u(parcel, 9, this.f16330h, i9, false);
        A3.b.u(parcel, 10, this.f16331i, i9, false);
        A3.b.u(parcel, 11, this.f16332j, i9, false);
        A3.b.b(parcel, a9);
    }
}
