package com.facebook;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class AuthenticationTokenHeader implements android.os.Parcelable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14075a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f14076b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f14077c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.facebook.AuthenticationTokenHeader.b f14074d = new com.facebook.AuthenticationTokenHeader.b(null);

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.facebook.AuthenticationTokenHeader> CREATOR = new com.facebook.AuthenticationTokenHeader.a();

    public static final class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.AuthenticationTokenHeader createFromParcel(android.os.Parcel source) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
            return new com.facebook.AuthenticationTokenHeader(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.facebook.AuthenticationTokenHeader[] newArray(int i9) {
            return new com.facebook.AuthenticationTokenHeader[i9];
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public AuthenticationTokenHeader(java.lang.String encodedHeaderString) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(encodedHeaderString, "encodedHeaderString");
        if (!l(encodedHeaderString)) {
            throw new java.lang.IllegalArgumentException("Invalid Header");
        }
        byte[] decode = android.util.Base64.decode(encodedHeaderString, 0);
        kotlin.jvm.internal.Intrinsics.c(decode);
        org.json.JSONObject jSONObject = new org.json.JSONObject(new java.lang.String(decode, kotlin.text.Charsets.UTF_8));
        java.lang.String string = jSONObject.getString(io.jsonwebtoken.JwsHeader.ALGORITHM);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f14075a = string;
        java.lang.String string2 = jSONObject.getString(io.jsonwebtoken.Header.TYPE);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.f14076b = string2;
        java.lang.String string3 = jSONObject.getString(io.jsonwebtoken.JwsHeader.KEY_ID);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.f14077c = string3;
    }

    private final boolean l(java.lang.String str) {
        boolean z9;
        boolean z10;
        java.lang.String optString;
        n2.X.j(str, "encodedHeaderString");
        byte[] decode = android.util.Base64.decode(str, 0);
        kotlin.jvm.internal.Intrinsics.c(decode);
        try {
            org.json.JSONObject jSONObject = new org.json.JSONObject(new java.lang.String(decode, kotlin.text.Charsets.UTF_8));
            java.lang.String optString2 = jSONObject.optString(io.jsonwebtoken.JwsHeader.ALGORITHM);
            kotlin.jvm.internal.Intrinsics.c(optString2);
            z9 = optString2.length() > 0 && kotlin.jvm.internal.Intrinsics.a(optString2, "RS256");
            java.lang.String optString3 = jSONObject.optString(io.jsonwebtoken.JwsHeader.KEY_ID);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString3, "optString(...)");
            z10 = optString3.length() > 0;
            optString = jSONObject.optString(io.jsonwebtoken.Header.TYPE);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
        } catch (org.json.JSONException unused) {
        }
        return z9 && z10 && (optString.length() > 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.facebook.AuthenticationTokenHeader)) {
            return false;
        }
        com.facebook.AuthenticationTokenHeader authenticationTokenHeader = (com.facebook.AuthenticationTokenHeader) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f14075a, authenticationTokenHeader.f14075a) && kotlin.jvm.internal.Intrinsics.a(this.f14076b, authenticationTokenHeader.f14076b) && kotlin.jvm.internal.Intrinsics.a(this.f14077c, authenticationTokenHeader.f14077c);
    }

    public int hashCode() {
        return ((((527 + this.f14075a.hashCode()) * 31) + this.f14076b.hashCode()) * 31) + this.f14077c.hashCode();
    }

    public final java.lang.String i() {
        return this.f14077c;
    }

    public final org.json.JSONObject m() {
        org.json.JSONObject jSONObject = new org.json.JSONObject();
        jSONObject.put(io.jsonwebtoken.JwsHeader.ALGORITHM, this.f14075a);
        jSONObject.put(io.jsonwebtoken.Header.TYPE, this.f14076b);
        jSONObject.put(io.jsonwebtoken.JwsHeader.KEY_ID, this.f14077c);
        return jSONObject;
    }

    public java.lang.String toString() {
        java.lang.String jSONObject = m().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel dest, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f14075a);
        dest.writeString(this.f14076b);
        dest.writeString(this.f14077c);
    }

    public AuthenticationTokenHeader(android.os.Parcel parcel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f14075a = n2.X.n(parcel.readString(), io.jsonwebtoken.JwsHeader.ALGORITHM);
        this.f14076b = n2.X.n(parcel.readString(), io.jsonwebtoken.Header.TYPE);
        this.f14077c = n2.X.n(parcel.readString(), io.jsonwebtoken.JwsHeader.KEY_ID);
    }
}
