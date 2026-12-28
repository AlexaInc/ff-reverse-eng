package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.List;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PublicKeyCredentialRequestOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f13325a;

    /* renamed from: b, reason: collision with root package name */
    private final Double f13326b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13327c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13328d;

    /* renamed from: e, reason: collision with root package name */
    private final Integer f13329e;

    /* renamed from: f, reason: collision with root package name */
    private final TokenBinding f13330f;

    /* renamed from: g, reason: collision with root package name */
    private final zzay f13331g;

    /* renamed from: h, reason: collision with root package name */
    private final AuthenticationExtensions f13332h;

    /* renamed from: i, reason: collision with root package name */
    private final Long f13333i;

    PublicKeyCredentialRequestOptions(byte[] bArr, Double d5, String str, List list, Integer num, TokenBinding tokenBinding, String str2, AuthenticationExtensions authenticationExtensions, Long l5) {
        this.f13325a = (byte[]) AbstractC2546k.l(bArr);
        this.f13326b = d5;
        this.f13327c = (String) AbstractC2546k.l(str);
        this.f13328d = list;
        this.f13329e = num;
        this.f13330f = tokenBinding;
        this.f13333i = l5;
        if (str2 != null) {
            try {
                this.f13331g = zzay.l(str2);
            } catch (R3.n e5) {
                throw new IllegalArgumentException(e5);
            }
        } else {
            this.f13331g = null;
        }
        this.f13332h = authenticationExtensions;
    }

    public List I2() {
        return this.f13328d;
    }

    public AuthenticationExtensions J2() {
        return this.f13332h;
    }

    public byte[] K2() {
        return this.f13325a;
    }

    public Integer L2() {
        return this.f13329e;
    }

    public String M2() {
        return this.f13327c;
    }

    public Double N2() {
        return this.f13326b;
    }

    public TokenBinding O2() {
        return this.f13330f;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        return Arrays.equals(this.f13325a, publicKeyCredentialRequestOptions.f13325a) && AbstractC2544i.a(this.f13326b, publicKeyCredentialRequestOptions.f13326b) && AbstractC2544i.a(this.f13327c, publicKeyCredentialRequestOptions.f13327c) && (((list = this.f13328d) == null && publicKeyCredentialRequestOptions.f13328d == null) || (list != null && (list2 = publicKeyCredentialRequestOptions.f13328d) != null && list.containsAll(list2) && publicKeyCredentialRequestOptions.f13328d.containsAll(this.f13328d))) && AbstractC2544i.a(this.f13329e, publicKeyCredentialRequestOptions.f13329e) && AbstractC2544i.a(this.f13330f, publicKeyCredentialRequestOptions.f13330f) && AbstractC2544i.a(this.f13331g, publicKeyCredentialRequestOptions.f13331g) && AbstractC2544i.a(this.f13332h, publicKeyCredentialRequestOptions.f13332h) && AbstractC2544i.a(this.f13333i, publicKeyCredentialRequestOptions.f13333i);
    }

    public int hashCode() {
        return AbstractC2544i.b(Integer.valueOf(Arrays.hashCode(this.f13325a)), this.f13326b, this.f13327c, this.f13328d, this.f13329e, this.f13330f, this.f13331g, this.f13332h, this.f13333i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.g(parcel, 2, K2(), false);
        A3.b.j(parcel, 3, N2(), false);
        A3.b.w(parcel, 4, M2(), false);
        A3.b.A(parcel, 5, I2(), false);
        A3.b.q(parcel, 6, L2(), false);
        A3.b.u(parcel, 7, O2(), i5, false);
        zzay zzayVar = this.f13331g;
        A3.b.w(parcel, 8, zzayVar == null ? null : zzayVar.toString(), false);
        A3.b.u(parcel, 9, J2(), i5, false);
        A3.b.s(parcel, 10, this.f13333i, false);
        A3.b.b(parcel, a5);
    }
}
