package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FidoCredentialDetails extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails> CREATOR = new com.google.android.gms.fido.fido2.api.common.y();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16376a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16377b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f16378c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16379d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16380e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f16381f;

    FidoCredentialDetails(java.lang.String str, java.lang.String str2, byte[] bArr, byte[] bArr2, boolean z9, boolean z10) {
        this.f16376a = str;
        this.f16377b = str2;
        this.f16378c = bArr;
        this.f16379d = bArr2;
        this.f16380e = z9;
        this.f16381f = z10;
    }

    public byte[] I2() {
        return this.f16379d;
    }

    public boolean J2() {
        return this.f16380e;
    }

    public boolean K2() {
        return this.f16381f;
    }

    public java.lang.String L2() {
        return this.f16377b;
    }

    public byte[] M2() {
        return this.f16378c;
    }

    public java.lang.String N2() {
        return this.f16376a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails fidoCredentialDetails = (com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails) obj;
        return z3.AbstractC3517i.a(this.f16376a, fidoCredentialDetails.f16376a) && z3.AbstractC3517i.a(this.f16377b, fidoCredentialDetails.f16377b) && java.util.Arrays.equals(this.f16378c, fidoCredentialDetails.f16378c) && java.util.Arrays.equals(this.f16379d, fidoCredentialDetails.f16379d) && this.f16380e == fidoCredentialDetails.f16380e && this.f16381f == fidoCredentialDetails.f16381f;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16376a, this.f16377b, this.f16378c, this.f16379d, java.lang.Boolean.valueOf(this.f16380e), java.lang.Boolean.valueOf(this.f16381f));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, N2(), false);
        A3.b.w(parcel, 2, L2(), false);
        A3.b.g(parcel, 3, M2(), false);
        A3.b.g(parcel, 4, I2(), false);
        A3.b.c(parcel, 5, J2());
        A3.b.c(parcel, 6, K2());
        A3.b.b(parcel, a9);
    }
}
