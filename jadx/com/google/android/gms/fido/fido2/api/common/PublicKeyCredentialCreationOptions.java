package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import java.util.Arrays;
import java.util.List;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PublicKeyCredentialCreationOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private final PublicKeyCredentialRpEntity f13308a;

    /* renamed from: b, reason: collision with root package name */
    private final PublicKeyCredentialUserEntity f13309b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f13310c;

    /* renamed from: d, reason: collision with root package name */
    private final List f13311d;

    /* renamed from: e, reason: collision with root package name */
    private final Double f13312e;

    /* renamed from: f, reason: collision with root package name */
    private final List f13313f;

    /* renamed from: g, reason: collision with root package name */
    private final AuthenticatorSelectionCriteria f13314g;

    /* renamed from: h, reason: collision with root package name */
    private final Integer f13315h;

    /* renamed from: i, reason: collision with root package name */
    private final TokenBinding f13316i;

    /* renamed from: j, reason: collision with root package name */
    private final AttestationConveyancePreference f13317j;

    /* renamed from: k, reason: collision with root package name */
    private final AuthenticationExtensions f13318k;

    PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, List list, Double d5, List list2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, Integer num, TokenBinding tokenBinding, String str, AuthenticationExtensions authenticationExtensions) {
        this.f13308a = (PublicKeyCredentialRpEntity) AbstractC2546k.l(publicKeyCredentialRpEntity);
        this.f13309b = (PublicKeyCredentialUserEntity) AbstractC2546k.l(publicKeyCredentialUserEntity);
        this.f13310c = (byte[]) AbstractC2546k.l(bArr);
        this.f13311d = (List) AbstractC2546k.l(list);
        this.f13312e = d5;
        this.f13313f = list2;
        this.f13314g = authenticatorSelectionCriteria;
        this.f13315h = num;
        this.f13316i = tokenBinding;
        if (str != null) {
            try {
                this.f13317j = AttestationConveyancePreference.l(str);
            } catch (AttestationConveyancePreference.a e5) {
                throw new IllegalArgumentException(e5);
            }
        } else {
            this.f13317j = null;
        }
        this.f13318k = authenticationExtensions;
    }

    public String I2() {
        AttestationConveyancePreference attestationConveyancePreference = this.f13317j;
        if (attestationConveyancePreference == null) {
            return null;
        }
        return attestationConveyancePreference.toString();
    }

    public AuthenticationExtensions J2() {
        return this.f13318k;
    }

    public AuthenticatorSelectionCriteria K2() {
        return this.f13314g;
    }

    public byte[] L2() {
        return this.f13310c;
    }

    public List M2() {
        return this.f13313f;
    }

    public List N2() {
        return this.f13311d;
    }

    public Integer O2() {
        return this.f13315h;
    }

    public PublicKeyCredentialRpEntity P2() {
        return this.f13308a;
    }

    public Double Q2() {
        return this.f13312e;
    }

    public TokenBinding R2() {
        return this.f13316i;
    }

    public PublicKeyCredentialUserEntity S2() {
        return this.f13309b;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        return AbstractC2544i.a(this.f13308a, publicKeyCredentialCreationOptions.f13308a) && AbstractC2544i.a(this.f13309b, publicKeyCredentialCreationOptions.f13309b) && Arrays.equals(this.f13310c, publicKeyCredentialCreationOptions.f13310c) && AbstractC2544i.a(this.f13312e, publicKeyCredentialCreationOptions.f13312e) && this.f13311d.containsAll(publicKeyCredentialCreationOptions.f13311d) && publicKeyCredentialCreationOptions.f13311d.containsAll(this.f13311d) && (((list = this.f13313f) == null && publicKeyCredentialCreationOptions.f13313f == null) || (list != null && (list2 = publicKeyCredentialCreationOptions.f13313f) != null && list.containsAll(list2) && publicKeyCredentialCreationOptions.f13313f.containsAll(this.f13313f))) && AbstractC2544i.a(this.f13314g, publicKeyCredentialCreationOptions.f13314g) && AbstractC2544i.a(this.f13315h, publicKeyCredentialCreationOptions.f13315h) && AbstractC2544i.a(this.f13316i, publicKeyCredentialCreationOptions.f13316i) && AbstractC2544i.a(this.f13317j, publicKeyCredentialCreationOptions.f13317j) && AbstractC2544i.a(this.f13318k, publicKeyCredentialCreationOptions.f13318k);
    }

    public int hashCode() {
        return AbstractC2544i.b(this.f13308a, this.f13309b, Integer.valueOf(Arrays.hashCode(this.f13310c)), this.f13311d, this.f13312e, this.f13313f, this.f13314g, this.f13315h, this.f13316i, this.f13317j, this.f13318k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 2, P2(), i5, false);
        A3.b.u(parcel, 3, S2(), i5, false);
        A3.b.g(parcel, 4, L2(), false);
        A3.b.A(parcel, 5, N2(), false);
        A3.b.j(parcel, 6, Q2(), false);
        A3.b.A(parcel, 7, M2(), false);
        A3.b.u(parcel, 8, K2(), i5, false);
        A3.b.q(parcel, 9, O2(), false);
        A3.b.u(parcel, 10, R2(), i5, false);
        A3.b.w(parcel, 11, I2(), false);
        A3.b.u(parcel, 12, J2(), i5, false);
        A3.b.b(parcel, a5);
    }
}
