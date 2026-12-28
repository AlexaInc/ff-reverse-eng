package com.google.android.gms.fido.u2f.api.common;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class RegisteredKey extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.u2f.api.common.RegisteredKey> CREATOR = new S3.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.u2f.api.common.KeyHandle f16512a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16513b;

    /* renamed from: c, reason: collision with root package name */
    java.lang.String f16514c;

    public RegisteredKey(com.google.android.gms.fido.u2f.api.common.KeyHandle keyHandle, java.lang.String str, java.lang.String str2) {
        this.f16512a = (com.google.android.gms.fido.u2f.api.common.KeyHandle) z3.AbstractC3519k.l(keyHandle);
        this.f16514c = str;
        this.f16513b = str2;
    }

    public java.lang.String I2() {
        return this.f16513b;
    }

    public java.lang.String J2() {
        return this.f16514c;
    }

    public com.google.android.gms.fido.u2f.api.common.KeyHandle K2() {
        return this.f16512a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.gms.fido.u2f.api.common.RegisteredKey)) {
            return false;
        }
        com.google.android.gms.fido.u2f.api.common.RegisteredKey registeredKey = (com.google.android.gms.fido.u2f.api.common.RegisteredKey) obj;
        java.lang.String str = this.f16514c;
        if (str == null) {
            if (registeredKey.f16514c != null) {
                return false;
            }
        } else if (!str.equals(registeredKey.f16514c)) {
            return false;
        }
        if (!this.f16512a.equals(registeredKey.f16512a)) {
            return false;
        }
        java.lang.String str2 = this.f16513b;
        if (str2 == null) {
            if (registeredKey.f16513b != null) {
                return false;
            }
        } else if (!str2.equals(registeredKey.f16513b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.lang.String str = this.f16514c;
        int hashCode = (((str == null ? 0 : str.hashCode()) + 31) * 31) + this.f16512a.hashCode();
        java.lang.String str2 = this.f16513b;
        return (hashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public java.lang.String toString() {
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("keyHandle", android.util.Base64.encodeToString(this.f16512a.I2(), 11));
            if (this.f16512a.J2() != com.google.android.gms.fido.u2f.api.common.ProtocolVersion.UNKNOWN) {
                jSONObject.put("version", this.f16512a.J2().toString());
            }
            if (this.f16512a.K2() != null) {
                jSONObject.put("transports", this.f16512a.K2().toString());
            }
            java.lang.String str = this.f16514c;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            java.lang.String str2 = this.f16513b;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (org.json.JSONException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 2, K2(), i9, false);
        A3.b.w(parcel, 3, J2(), false);
        A3.b.w(parcel, 4, I2(), false);
        A3.b.b(parcel, a9);
    }
}
