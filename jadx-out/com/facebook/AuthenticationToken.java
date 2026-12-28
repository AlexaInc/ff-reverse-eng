package com.facebook;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AuthenticationToken implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14048a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f14049b;

    /* renamed from: c, reason: collision with root package name */
    private final com.facebook.AuthenticationTokenHeader f14050c;

    /* renamed from: d, reason: collision with root package name */
    private final com.facebook.AuthenticationTokenClaims f14051d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f14052e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.facebook.AuthenticationToken.b f14047f = new com.facebook.AuthenticationToken.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.AuthenticationToken> CREATOR = new com.facebook.AuthenticationToken.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.AuthenticationToken createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.AuthenticationToken(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.AuthenticationToken[] newArray(int i9) {
            return new com.facebook.AuthenticationToken[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(com.facebook.AuthenticationToken authenticationToken) {
            com.facebook.AuthenticationTokenManager.f14078d.a().e(authenticationToken);
        }

        private b() {
        }
    }

    public AuthenticationToken(java.lang.String token, java.lang.String expectedNonce) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(expectedNonce, "expectedNonce");
        n2.X.j(token, "token");
        n2.X.j(expectedNonce, "expectedNonce");
        java.util.List split$default = kotlin.text.StringsKt.split$default(token, new java.lang.String[]{"."}, false, 0, 6, null);
        if (split$default.size() != 3) {
            throw new java.lang.IllegalArgumentException("Invalid IdToken string");
        }
        java.lang.String str = (java.lang.String) split$default.get(0);
        java.lang.String str2 = (java.lang.String) split$default.get(1);
        java.lang.String str3 = (java.lang.String) split$default.get(2);
        this.f14048a = token;
        this.f14049b = expectedNonce;
        com.facebook.AuthenticationTokenHeader authenticationTokenHeader = new com.facebook.AuthenticationTokenHeader(str);
        this.f14050c = authenticationTokenHeader;
        this.f14051d = new com.facebook.AuthenticationTokenClaims(str2, expectedNonce);
        if (!i(str, str2, str3, authenticationTokenHeader.i())) {
            throw new java.lang.IllegalArgumentException("Invalid Signature");
        }
        this.f14052e = str3;
    }

    private final boolean i(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        try {
            java.lang.String c9 = w2.C3359c.c(str4);
            if (c9 == null) {
                return false;
            }
            return w2.C3359c.e(w2.C3359c.b(c9), str + "." + str2, str3);
        } catch (java.io.IOException | java.security.spec.InvalidKeySpecException unused) {
            return false;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.facebook.AuthenticationToken)) {
            return false;
        }
        com.facebook.AuthenticationToken authenticationToken = (com.facebook.AuthenticationToken) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f14048a, authenticationToken.f14048a) && kotlin.jvm.internal.Intrinsics.a(this.f14049b, authenticationToken.f14049b) && kotlin.jvm.internal.Intrinsics.a(this.f14050c, authenticationToken.f14050c) && kotlin.jvm.internal.Intrinsics.a(this.f14051d, authenticationToken.f14051d) && kotlin.jvm.internal.Intrinsics.a(this.f14052e, authenticationToken.f14052e);
    }

    public int hashCode() {
        return ((((((((527 + this.f14048a.hashCode()) * 31) + this.f14049b.hashCode()) * 31) + this.f14050c.hashCode()) * 31) + this.f14051d.hashCode()) * 31) + this.f14052e.hashCode();
    }

    public final org.json.JSONObject l() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put("token_string", this.f14048a);
        jSONObject.put("expected_nonce", this.f14049b);
        jSONObject.put("header", this.f14050c.m());
        jSONObject.put("claims", this.f14051d.l());
        jSONObject.put("signature", this.f14052e);
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f14048a);
        dest.writeString(this.f14049b);
        dest.writeParcelable(this.f14050c, i9);
        dest.writeParcelable(this.f14051d, i9);
        dest.writeString(this.f14052e);
    }

    public AuthenticationToken(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14048a = n2.X.n(parcel.readString(), "token");
        this.f14049b = n2.X.n(parcel.readString(), "expectedNonce");
        android.os.Parcelable readParcelable = parcel.readParcelable(com.facebook.AuthenticationTokenHeader.class.getClassLoader());
        if (readParcelable != null) {
            this.f14050c = (com.facebook.AuthenticationTokenHeader) readParcelable;
            android.os.Parcelable readParcelable2 = parcel.readParcelable(com.facebook.AuthenticationTokenClaims.class.getClassLoader());
            if (readParcelable2 != null) {
                this.f14051d = (com.facebook.AuthenticationTokenClaims) readParcelable2;
                this.f14052e = n2.X.n(parcel.readString(), "signature");
                return;
            }
            throw new java.lang.IllegalStateException("Required value was null.");
        }
        throw new java.lang.IllegalStateException("Required value was null.");
    }
}
