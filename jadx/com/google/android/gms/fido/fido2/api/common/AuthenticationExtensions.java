package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z3.AbstractC2544i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AuthenticationExtensions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new o();

    /* renamed from: a, reason: collision with root package name */
    private final FidoAppIdExtension f13240a;

    /* renamed from: b, reason: collision with root package name */
    private final zzs f13241b;

    /* renamed from: c, reason: collision with root package name */
    private final UserVerificationMethodExtension f13242c;

    /* renamed from: d, reason: collision with root package name */
    private final zzz f13243d;

    /* renamed from: e, reason: collision with root package name */
    private final zzab f13244e;

    /* renamed from: f, reason: collision with root package name */
    private final zzad f13245f;

    /* renamed from: g, reason: collision with root package name */
    private final zzu f13246g;

    /* renamed from: h, reason: collision with root package name */
    private final zzag f13247h;

    /* renamed from: i, reason: collision with root package name */
    private final GoogleThirdPartyPaymentExtension f13248i;

    /* renamed from: j, reason: collision with root package name */
    private final zzai f13249j;

    AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, zzs zzsVar, UserVerificationMethodExtension userVerificationMethodExtension, zzz zzzVar, zzab zzabVar, zzad zzadVar, zzu zzuVar, zzag zzagVar, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, zzai zzaiVar) {
        this.f13240a = fidoAppIdExtension;
        this.f13242c = userVerificationMethodExtension;
        this.f13241b = zzsVar;
        this.f13243d = zzzVar;
        this.f13244e = zzabVar;
        this.f13245f = zzadVar;
        this.f13246g = zzuVar;
        this.f13247h = zzagVar;
        this.f13248i = googleThirdPartyPaymentExtension;
        this.f13249j = zzaiVar;
    }

    public FidoAppIdExtension I2() {
        return this.f13240a;
    }

    public UserVerificationMethodExtension J2() {
        return this.f13242c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return AbstractC2544i.a(this.f13240a, authenticationExtensions.f13240a) && AbstractC2544i.a(this.f13241b, authenticationExtensions.f13241b) && AbstractC2544i.a(this.f13242c, authenticationExtensions.f13242c) && AbstractC2544i.a(this.f13243d, authenticationExtensions.f13243d) && AbstractC2544i.a(this.f13244e, authenticationExtensions.f13244e) && AbstractC2544i.a(this.f13245f, authenticationExtensions.f13245f) && AbstractC2544i.a(this.f13246g, authenticationExtensions.f13246g) && AbstractC2544i.a(this.f13247h, authenticationExtensions.f13247h) && AbstractC2544i.a(this.f13248i, authenticationExtensions.f13248i) && AbstractC2544i.a(this.f13249j, authenticationExtensions.f13249j);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13240a, this.f13241b, this.f13242c, this.f13243d, this.f13244e, this.f13245f, this.f13246g, this.f13247h, this.f13248i, this.f13249j);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, I2(), i5, false);
        A3.b.u(parcel, 3, this.f13241b, i5, false);
        A3.b.u(parcel, 4, J2(), i5, false);
        A3.b.u(parcel, 5, this.f13243d, i5, false);
        A3.b.u(parcel, 6, this.f13244e, i5, false);
        A3.b.u(parcel, 7, this.f13245f, i5, false);
        A3.b.u(parcel, 8, this.f13246g, i5, false);
        A3.b.u(parcel, 9, this.f13247h, i5, false);
        A3.b.u(parcel, 10, this.f13248i, i5, false);
        A3.b.u(parcel, 11, this.f13249j, i5, false);
        A3.b.b(parcel, a5);
    }
}
