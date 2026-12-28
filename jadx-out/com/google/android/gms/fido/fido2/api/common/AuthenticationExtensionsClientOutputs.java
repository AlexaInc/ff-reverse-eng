package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AuthenticationExtensionsClientOutputs extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs> CREATOR = new com.google.android.gms.fido.fido2.api.common.n();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.UvmEntries f16333a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzf f16334b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs f16335c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzh f16336d;

    AuthenticationExtensionsClientOutputs(com.google.android.gms.fido.fido2.api.common.UvmEntries uvmEntries, com.google.android.gms.fido.fido2.api.common.zzf zzfVar, com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs, com.google.android.gms.fido.fido2.api.common.zzh zzhVar) {
        this.f16333a = uvmEntries;
        this.f16334b = zzfVar;
        this.f16335c = authenticationExtensionsCredPropsOutputs;
        this.f16336d = zzhVar;
    }

    public com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs I2() {
        return this.f16335c;
    }

    public com.google.android.gms.fido.fido2.api.common.UvmEntries J2() {
        return this.f16333a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsClientOutputs) obj;
        return z3.AbstractC3517i.a(this.f16333a, authenticationExtensionsClientOutputs.f16333a) && z3.AbstractC3517i.a(this.f16334b, authenticationExtensionsClientOutputs.f16334b) && z3.AbstractC3517i.a(this.f16335c, authenticationExtensionsClientOutputs.f16335c) && z3.AbstractC3517i.a(this.f16336d, authenticationExtensionsClientOutputs.f16336d);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16333a, this.f16334b, this.f16335c, this.f16336d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, J2(), i9, false);
        A3.b.u(parcel, 2, this.f16334b, i9, false);
        A3.b.u(parcel, 3, I2(), i9, false);
        A3.b.u(parcel, 4, this.f16336d, i9, false);
        A3.b.b(parcel, a9);
    }
}
