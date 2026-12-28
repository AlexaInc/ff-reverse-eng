package com.google.android.gms.auth.api.identity;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public final class BeginSignInRequest extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.BeginSignInRequest> CREATOR = new com.google.android.gms.auth.api.identity.b();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions f15563a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions f15564b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15565c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f15566d;

    /* renamed from: e, reason: collision with root package name */
    private final int f15567e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions f15568f;

    /* renamed from: g, reason: collision with root package name */
    private final com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions f15569g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f15570h;

    @java.lang.Deprecated
    public static final class GoogleIdTokenRequestOptions extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions> CREATOR = new com.google.android.gms.auth.api.identity.e();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f15571a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f15572b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f15573c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f15574d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f15575e;

        /* renamed from: f, reason: collision with root package name */
        private final java.util.List f15576f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f15577g;

        GoogleIdTokenRequestOptions(boolean z9, java.lang.String str, java.lang.String str2, boolean z10, java.lang.String str3, java.util.List list, boolean z11) {
            boolean z12 = true;
            if (z10 && z11) {
                z12 = false;
            }
            z3.AbstractC3519k.b(z12, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.f15571a = z9;
            if (z9) {
                z3.AbstractC3519k.m(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.f15572b = str;
            this.f15573c = str2;
            this.f15574d = z10;
            android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.BeginSignInRequest> creator = com.google.android.gms.auth.api.identity.BeginSignInRequest.CREATOR;
            java.util.ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new java.util.ArrayList(list);
                java.util.Collections.sort(arrayList);
            }
            this.f15576f = arrayList;
            this.f15575e = str3;
            this.f15577g = z11;
        }

        public boolean I2() {
            return this.f15574d;
        }

        public java.util.List J2() {
            return this.f15576f;
        }

        public java.lang.String K2() {
            return this.f15575e;
        }

        public java.lang.String L2() {
            return this.f15573c;
        }

        public java.lang.String M2() {
            return this.f15572b;
        }

        public boolean N2() {
            return this.f15571a;
        }

        public boolean O2() {
            return this.f15577g;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions)) {
                return false;
            }
            com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions) obj;
            return this.f15571a == googleIdTokenRequestOptions.f15571a && z3.AbstractC3517i.a(this.f15572b, googleIdTokenRequestOptions.f15572b) && z3.AbstractC3517i.a(this.f15573c, googleIdTokenRequestOptions.f15573c) && this.f15574d == googleIdTokenRequestOptions.f15574d && z3.AbstractC3517i.a(this.f15575e, googleIdTokenRequestOptions.f15575e) && z3.AbstractC3517i.a(this.f15576f, googleIdTokenRequestOptions.f15576f) && this.f15577g == googleIdTokenRequestOptions.f15577g;
        }

        public int hashCode() {
            return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f15571a), this.f15572b, this.f15573c, java.lang.Boolean.valueOf(this.f15574d), this.f15575e, this.f15576f, java.lang.Boolean.valueOf(this.f15577g));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            int a9 = A3.b.a(parcel);
            A3.b.c(parcel, 1, N2());
            A3.b.w(parcel, 2, M2(), false);
            A3.b.w(parcel, 3, L2(), false);
            A3.b.c(parcel, 4, I2());
            A3.b.w(parcel, 5, K2(), false);
            A3.b.y(parcel, 6, J2(), false);
            A3.b.c(parcel, 7, O2());
            A3.b.b(parcel, a9);
        }
    }

    @java.lang.Deprecated
    public static final class PasskeyJsonRequestOptions extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions> CREATOR = new com.google.android.gms.auth.api.identity.f();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f15578a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f15579b;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f15580a = false;

            /* renamed from: b, reason: collision with root package name */
            private java.lang.String f15581b;

            public com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions a() {
                return new com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions(this.f15580a, this.f15581b);
            }

            public com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions.a b(boolean z9) {
                this.f15580a = z9;
                return this;
            }
        }

        PasskeyJsonRequestOptions(boolean z9, java.lang.String str) {
            if (z9) {
                z3.AbstractC3519k.l(str);
            }
            this.f15578a = z9;
            this.f15579b = str;
        }

        public static com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions.a I2() {
            return new com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions.a();
        }

        public java.lang.String J2() {
            return this.f15579b;
        }

        public boolean K2() {
            return this.f15578a;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions)) {
                return false;
            }
            com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = (com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions) obj;
            return this.f15578a == passkeyJsonRequestOptions.f15578a && z3.AbstractC3517i.a(this.f15579b, passkeyJsonRequestOptions.f15579b);
        }

        public int hashCode() {
            return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f15578a), this.f15579b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            int a9 = A3.b.a(parcel);
            A3.b.c(parcel, 1, K2());
            A3.b.w(parcel, 2, J2(), false);
            A3.b.b(parcel, a9);
        }
    }

    @java.lang.Deprecated
    public static final class PasskeysRequestOptions extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions> CREATOR = new com.google.android.gms.auth.api.identity.g();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f15582a;

        /* renamed from: b, reason: collision with root package name */
        private final byte[] f15583b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f15584c;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private boolean f15585a = false;

            /* renamed from: b, reason: collision with root package name */
            private byte[] f15586b;

            /* renamed from: c, reason: collision with root package name */
            private java.lang.String f15587c;

            public com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions a() {
                return new com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions(this.f15585a, this.f15586b, this.f15587c);
            }

            public com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions.a b(boolean z9) {
                this.f15585a = z9;
                return this;
            }
        }

        PasskeysRequestOptions(boolean z9, byte[] bArr, java.lang.String str) {
            if (z9) {
                z3.AbstractC3519k.l(bArr);
                z3.AbstractC3519k.l(str);
            }
            this.f15582a = z9;
            this.f15583b = bArr;
            this.f15584c = str;
        }

        public static com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions.a I2() {
            return new com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions.a();
        }

        public byte[] J2() {
            return this.f15583b;
        }

        public java.lang.String K2() {
            return this.f15584c;
        }

        public boolean L2() {
            return this.f15582a;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions)) {
                return false;
            }
            com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = (com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions) obj;
            return this.f15582a == passkeysRequestOptions.f15582a && java.util.Arrays.equals(this.f15583b, passkeysRequestOptions.f15583b) && j$.util.Objects.equals(this.f15584c, passkeysRequestOptions.f15584c);
        }

        public int hashCode() {
            return (j$.util.Objects.hash(java.lang.Boolean.valueOf(this.f15582a), this.f15584c) * 31) + java.util.Arrays.hashCode(this.f15583b);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            int a9 = A3.b.a(parcel);
            A3.b.c(parcel, 1, L2());
            A3.b.g(parcel, 2, J2(), false);
            A3.b.w(parcel, 3, K2(), false);
            A3.b.b(parcel, a9);
        }
    }

    @java.lang.Deprecated
    public static final class PasswordRequestOptions extends com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable {

        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions> CREATOR = new com.google.android.gms.auth.api.identity.h();

        /* renamed from: a, reason: collision with root package name */
        private final boolean f15588a;

        PasswordRequestOptions(boolean z9) {
            this.f15588a = z9;
        }

        public boolean I2() {
            return this.f15588a;
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions) && this.f15588a == ((com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions) obj).f15588a;
        }

        public int hashCode() {
            return z3.AbstractC3517i.b(java.lang.Boolean.valueOf(this.f15588a));
        }

        @Override // android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            int a9 = A3.b.a(parcel);
            A3.b.c(parcel, 1, I2());
            A3.b.b(parcel, a9);
        }
    }

    BeginSignInRequest(com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions passwordRequestOptions, com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions, java.lang.String str, boolean z9, int i9, com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions, com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions, boolean z10) {
        this.f15563a = (com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions) z3.AbstractC3519k.l(passwordRequestOptions);
        this.f15564b = (com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions) z3.AbstractC3519k.l(googleIdTokenRequestOptions);
        this.f15565c = str;
        this.f15566d = z9;
        this.f15567e = i9;
        if (passkeysRequestOptions == null) {
            com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions.a I22 = com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions.I2();
            I22.b(false);
            passkeysRequestOptions = I22.a();
        }
        this.f15568f = passkeysRequestOptions;
        if (passkeyJsonRequestOptions == null) {
            com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions.a I23 = com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions.I2();
            I23.b(false);
            passkeyJsonRequestOptions = I23.a();
        }
        this.f15569g = passkeyJsonRequestOptions;
        this.f15570h = z10;
    }

    public com.google.android.gms.auth.api.identity.BeginSignInRequest.GoogleIdTokenRequestOptions I2() {
        return this.f15564b;
    }

    public com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeyJsonRequestOptions J2() {
        return this.f15569g;
    }

    public com.google.android.gms.auth.api.identity.BeginSignInRequest.PasskeysRequestOptions K2() {
        return this.f15568f;
    }

    public com.google.android.gms.auth.api.identity.BeginSignInRequest.PasswordRequestOptions L2() {
        return this.f15563a;
    }

    public boolean M2() {
        return this.f15570h;
    }

    public boolean N2() {
        return this.f15566d;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.auth.api.identity.BeginSignInRequest)) {
            return false;
        }
        com.google.android.gms.auth.api.identity.BeginSignInRequest beginSignInRequest = (com.google.android.gms.auth.api.identity.BeginSignInRequest) obj;
        return z3.AbstractC3517i.a(this.f15563a, beginSignInRequest.f15563a) && z3.AbstractC3517i.a(this.f15564b, beginSignInRequest.f15564b) && z3.AbstractC3517i.a(this.f15568f, beginSignInRequest.f15568f) && z3.AbstractC3517i.a(this.f15569g, beginSignInRequest.f15569g) && z3.AbstractC3517i.a(this.f15565c, beginSignInRequest.f15565c) && this.f15566d == beginSignInRequest.f15566d && this.f15567e == beginSignInRequest.f15567e && this.f15570h == beginSignInRequest.f15570h;
    }

    public int hashCode() {
        return z3.AbstractC3517i.b(this.f15563a, this.f15564b, this.f15568f, this.f15569g, this.f15565c, java.lang.Boolean.valueOf(this.f15566d), java.lang.Integer.valueOf(this.f15567e), java.lang.Boolean.valueOf(this.f15570h));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, L2(), i9, false);
        A3.b.u(parcel, 2, I2(), i9, false);
        A3.b.w(parcel, 3, this.f15565c, false);
        A3.b.c(parcel, 4, N2());
        A3.b.n(parcel, 5, this.f15567e);
        A3.b.u(parcel, 6, K2(), i9, false);
        A3.b.u(parcel, 7, J2(), i9, false);
        A3.b.c(parcel, 8, M2());
        A3.b.b(parcel, a9);
    }
}
