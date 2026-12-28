package com.google.android.gms.fido.fido2.api.common;

/* loaded from: /home/user/ff_apk/classes.dex */
public class TokenBinding extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.TokenBinding> CREATOR = new com.google.android.gms.fido.fido2.api.common.i();

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.fido.fido2.api.common.TokenBinding f16432c = new com.google.android.gms.fido.fido2.api.common.TokenBinding(com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus.SUPPORTED.toString(), null);

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.fido.fido2.api.common.TokenBinding f16433d = new com.google.android.gms.fido.fido2.api.common.TokenBinding(com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus.NOT_SUPPORTED.toString(), null);

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus f16434a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16435b;

    public enum TokenBindingStatus implements android.os.Parcelable {
        PRESENT("present"),
        SUPPORTED("supported"),
        NOT_SUPPORTED("not-supported");


        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus> CREATOR = new com.google.android.gms.fido.fido2.api.common.h();

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f16440a;

        TokenBindingStatus(java.lang.String str) {
            this.f16440a = str;
        }

        public static com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus l(java.lang.String str) {
            for (com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus tokenBindingStatus : values()) {
                if (str.equals(tokenBindingStatus.f16440a)) {
                    return tokenBindingStatus;
                }
            }
            throw new com.google.android.gms.fido.fido2.api.common.TokenBinding.a(str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
            return this.f16440a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            parcel.writeString(this.f16440a);
        }
    }

    public static class a extends java.lang.Exception {
        public a(java.lang.String str) {
            super(java.lang.String.format("TokenBindingStatus %s not supported", str));
        }
    }

    TokenBinding(java.lang.String str, java.lang.String str2) {
        z3.AbstractC3519k.l(str);
        try {
            this.f16434a = com.google.android.gms.fido.fido2.api.common.TokenBinding.TokenBindingStatus.l(str);
            this.f16435b = str2;
        } catch (com.google.android.gms.fido.fido2.api.common.TokenBinding.a e9) {
            throw new java.lang.IllegalArgumentException(e9);
        }
    }

    public java.lang.String I2() {
        return this.f16435b;
    }

    public java.lang.String J2() {
        return this.f16434a.toString();
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.fido.fido2.api.common.TokenBinding)) {
            return false;
        }
        com.google.android.gms.fido.fido2.api.common.TokenBinding tokenBinding = (com.google.android.gms.fido.fido2.api.common.TokenBinding) obj;
        return g4.AbstractC2000i.a(this.f16434a, tokenBinding.f16434a) && g4.AbstractC2000i.a(this.f16435b, tokenBinding.f16435b);
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{this.f16434a, this.f16435b});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 2, J2(), false);
        A3.b.w(parcel, 3, I2(), false);
        A3.b.b(parcel, a9);
    }
}
