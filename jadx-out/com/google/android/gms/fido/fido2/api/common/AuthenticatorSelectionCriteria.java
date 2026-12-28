package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AuthenticatorSelectionCriteria extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria> CREATOR = new com.google.android.gms.fido.fido2.api.common.s();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.Attachment f16350a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Boolean f16351b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.zzay f16352c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement f16353d;

    AuthenticatorSelectionCriteria(java.lang.String str, java.lang.Boolean bool, java.lang.String str2, java.lang.String str3) {
        com.google.android.gms.fido.fido2.api.common.Attachment l9;
        com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement residentKeyRequirement = null;
        if (str == null) {
            l9 = null;
        } else {
            try {
                l9 = com.google.android.gms.fido.fido2.api.common.Attachment.l(str);
            } catch (R3.n | com.google.android.gms.fido.fido2.api.common.Attachment.a | com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement.a e9) {
                throw new java.lang.IllegalArgumentException(e9);
            }
        }
        this.f16350a = l9;
        this.f16351b = bool;
        this.f16352c = str2 == null ? null : com.google.android.gms.fido.fido2.api.common.zzay.l(str2);
        if (str3 != null) {
            residentKeyRequirement = com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement.l(str3);
        }
        this.f16353d = residentKeyRequirement;
    }

    public java.lang.String I2() {
        com.google.android.gms.fido.fido2.api.common.Attachment attachment = this.f16350a;
        if (attachment == null) {
            return null;
        }
        return attachment.toString();
    }

    public java.lang.Boolean J2() {
        return this.f16351b;
    }

    public java.lang.String K2() {
        com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement residentKeyRequirement = this.f16353d;
        if (residentKeyRequirement == null) {
            return null;
        }
        return residentKeyRequirement.toString();
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria) obj;
        return z3.AbstractC3517i.a(this.f16350a, authenticatorSelectionCriteria.f16350a) && z3.AbstractC3517i.a(this.f16351b, authenticatorSelectionCriteria.f16351b) && z3.AbstractC3517i.a(this.f16352c, authenticatorSelectionCriteria.f16352c) && z3.AbstractC3517i.a(this.f16353d, authenticatorSelectionCriteria.f16353d);
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f16350a, this.f16351b, this.f16352c, this.f16353d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, I2(), false);
        A3.b.e(parcel, 3, J2(), false);
        com.google.android.gms.fido.fido2.api.common.zzay zzayVar = this.f16352c;
        A3.b.w(parcel, 4, zzayVar == null ? null : zzayVar.toString(), false);
        A3.b.w(parcel, 5, K2(), false);
        A3.b.b(parcel, a9);
    }
}
