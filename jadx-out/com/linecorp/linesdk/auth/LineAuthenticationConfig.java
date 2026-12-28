package com.linecorp.linesdk.auth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineAuthenticationConfig implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.auth.LineAuthenticationConfig> CREATOR = new com.linecorp.linesdk.auth.LineAuthenticationConfig.a();

    /* renamed from: g, reason: collision with root package name */
    private static int f22612g = 1;

    /* renamed from: h, reason: collision with root package name */
    private static int f22613h = 2;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22614a;

    /* renamed from: b, reason: collision with root package name */
    private final android.net.Uri f22615b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f22616c;

    /* renamed from: d, reason: collision with root package name */
    private final android.net.Uri f22617d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f22618e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f22619f;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.LineAuthenticationConfig createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.auth.LineAuthenticationConfig(parcel, (com.linecorp.linesdk.auth.LineAuthenticationConfig.a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.LineAuthenticationConfig[] newArray(int i9) {
            return new com.linecorp.linesdk.auth.LineAuthenticationConfig[i9];
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f22620a;

        /* renamed from: b, reason: collision with root package name */
        private android.net.Uri f22621b;

        /* renamed from: c, reason: collision with root package name */
        private android.net.Uri f22622c;

        /* renamed from: d, reason: collision with root package name */
        private android.net.Uri f22623d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f22624e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f22625f;

        public b(java.lang.String str, android.content.Context context) {
            this(str, context, new com.linecorp.linesdk.ManifestParser());
        }

        public com.linecorp.linesdk.auth.LineAuthenticationConfig g() {
            return new com.linecorp.linesdk.auth.LineAuthenticationConfig(this, (com.linecorp.linesdk.auth.LineAuthenticationConfig.a) null);
        }

        public com.linecorp.linesdk.auth.LineAuthenticationConfig.b h() {
            this.f22624e = true;
            return this;
        }

        b(java.lang.String str, android.content.Context context, com.linecorp.linesdk.ManifestParser manifestParser) {
            if (android.text.TextUtils.isEmpty(str)) {
                throw new java.lang.IllegalArgumentException("channelId is empty.");
            }
            this.f22620a = str;
            com.linecorp.linesdk.api.LineEnvConfig parse = context != null ? manifestParser.parse(context) : null;
            parse = parse == null ? new p6.C3121b() : parse;
            this.f22621b = android.net.Uri.parse(parse.getOpenIdDiscoveryDocumentUrl());
            this.f22622c = android.net.Uri.parse(parse.getApiServerBaseUri());
            this.f22623d = android.net.Uri.parse(parse.getWebLoginPageUrl());
        }
    }

    /* synthetic */ LineAuthenticationConfig(android.os.Parcel parcel, com.linecorp.linesdk.auth.LineAuthenticationConfig.a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.linecorp.linesdk.auth.LineAuthenticationConfig lineAuthenticationConfig = (com.linecorp.linesdk.auth.LineAuthenticationConfig) obj;
        if (this.f22618e == lineAuthenticationConfig.f22618e && this.f22619f == lineAuthenticationConfig.f22619f && this.f22614a.equals(lineAuthenticationConfig.f22614a) && this.f22615b.equals(lineAuthenticationConfig.f22615b) && this.f22616c.equals(lineAuthenticationConfig.f22616c)) {
            return this.f22617d.equals(lineAuthenticationConfig.f22617d);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.f22614a.hashCode() * 31) + this.f22615b.hashCode()) * 31) + this.f22616c.hashCode()) * 31) + this.f22617d.hashCode()) * 31) + (this.f22618e ? 1 : 0)) * 31) + (this.f22619f ? 1 : 0);
    }

    public android.net.Uri i() {
        return this.f22616c;
    }

    public java.lang.String l() {
        return this.f22614a;
    }

    public android.net.Uri m() {
        return this.f22615b;
    }

    public android.net.Uri n() {
        return this.f22617d;
    }

    public boolean o() {
        return this.f22619f;
    }

    public boolean p() {
        return this.f22618e;
    }

    public java.lang.String toString() {
        return "LineAuthenticationConfig{channelId='" + this.f22614a + "', openidDiscoveryDocumentUrl=" + this.f22615b + ", apiBaseUrl=" + this.f22616c + ", webLoginPageUrl=" + this.f22617d + ", isLineAppAuthenticationDisabled=" + this.f22618e + ", isEncryptorPreparationDisabled=" + this.f22619f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f22614a);
        parcel.writeParcelable(this.f22615b, i9);
        parcel.writeParcelable(this.f22616c, i9);
        parcel.writeParcelable(this.f22617d, i9);
        parcel.writeInt((this.f22618e ? f22612g : 0) | (this.f22619f ? f22613h : 0));
    }

    /* synthetic */ LineAuthenticationConfig(com.linecorp.linesdk.auth.LineAuthenticationConfig.b bVar, com.linecorp.linesdk.auth.LineAuthenticationConfig.a aVar) {
        this(bVar);
    }

    private LineAuthenticationConfig(com.linecorp.linesdk.auth.LineAuthenticationConfig.b bVar) {
        this.f22614a = bVar.f22620a;
        this.f22615b = bVar.f22621b;
        this.f22616c = bVar.f22622c;
        this.f22617d = bVar.f22623d;
        this.f22618e = bVar.f22624e;
        this.f22619f = bVar.f22625f;
    }

    private LineAuthenticationConfig(android.os.Parcel parcel) {
        this.f22614a = parcel.readString();
        this.f22615b = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        this.f22616c = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        this.f22617d = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        int readInt = parcel.readInt();
        this.f22618e = (f22612g & readInt) > 0;
        this.f22619f = (readInt & f22613h) > 0;
    }
}
