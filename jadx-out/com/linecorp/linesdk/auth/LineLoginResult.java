package com.linecorp.linesdk.auth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineLoginResult implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.auth.LineLoginResult> CREATOR = new com.linecorp.linesdk.auth.LineLoginResult.a();

    /* renamed from: a, reason: collision with root package name */
    private final o6.d f22637a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22638b;

    /* renamed from: c, reason: collision with root package name */
    private final com.linecorp.linesdk.LineProfile f22639c;

    /* renamed from: d, reason: collision with root package name */
    private final com.linecorp.linesdk.LineIdToken f22640d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.Boolean f22641e;

    /* renamed from: f, reason: collision with root package name */
    private final com.linecorp.linesdk.LineCredential f22642f;

    /* renamed from: g, reason: collision with root package name */
    private final com.linecorp.linesdk.LineApiError f22643g;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.LineLoginResult createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.auth.LineLoginResult(parcel, (com.linecorp.linesdk.auth.LineLoginResult.a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.LineLoginResult[] newArray(int i9) {
            return new com.linecorp.linesdk.auth.LineLoginResult[i9];
        }
    }

    public static final class b {

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f22645b;

        /* renamed from: c, reason: collision with root package name */
        private com.linecorp.linesdk.LineProfile f22646c;

        /* renamed from: d, reason: collision with root package name */
        private com.linecorp.linesdk.LineIdToken f22647d;

        /* renamed from: e, reason: collision with root package name */
        private java.lang.Boolean f22648e;

        /* renamed from: f, reason: collision with root package name */
        private com.linecorp.linesdk.LineCredential f22649f;

        /* renamed from: a, reason: collision with root package name */
        private o6.d f22644a = o6.d.SUCCESS;

        /* renamed from: g, reason: collision with root package name */
        private com.linecorp.linesdk.LineApiError f22650g = com.linecorp.linesdk.LineApiError.f22542d;

        public com.linecorp.linesdk.auth.LineLoginResult h() {
            return new com.linecorp.linesdk.auth.LineLoginResult(this, (com.linecorp.linesdk.auth.LineLoginResult.a) null);
        }

        public com.linecorp.linesdk.auth.LineLoginResult.b i(com.linecorp.linesdk.LineApiError lineApiError) {
            this.f22650g = lineApiError;
            return this;
        }

        public com.linecorp.linesdk.auth.LineLoginResult.b j(java.lang.Boolean bool) {
            this.f22648e = bool;
            return this;
        }

        public com.linecorp.linesdk.auth.LineLoginResult.b k(com.linecorp.linesdk.LineCredential lineCredential) {
            this.f22649f = lineCredential;
            return this;
        }

        public com.linecorp.linesdk.auth.LineLoginResult.b l(com.linecorp.linesdk.LineIdToken lineIdToken) {
            this.f22647d = lineIdToken;
            return this;
        }

        public com.linecorp.linesdk.auth.LineLoginResult.b m(com.linecorp.linesdk.LineProfile lineProfile) {
            this.f22646c = lineProfile;
            return this;
        }

        public com.linecorp.linesdk.auth.LineLoginResult.b n(java.lang.String str) {
            this.f22645b = str;
            return this;
        }

        public com.linecorp.linesdk.auth.LineLoginResult.b o(o6.d dVar) {
            this.f22644a = dVar;
            return this;
        }
    }

    /* synthetic */ LineLoginResult(android.os.Parcel parcel, com.linecorp.linesdk.auth.LineLoginResult.a aVar) {
        this(parcel);
    }

    public static com.linecorp.linesdk.auth.LineLoginResult B(java.lang.String str) {
        return z(new com.linecorp.linesdk.LineApiError(str));
    }

    public static com.linecorp.linesdk.auth.LineLoginResult i(com.linecorp.linesdk.LineApiError lineApiError) {
        return n(o6.d.AUTHENTICATION_AGENT_ERROR, lineApiError);
    }

    public static com.linecorp.linesdk.auth.LineLoginResult l() {
        return n(o6.d.CANCEL, com.linecorp.linesdk.LineApiError.f22542d);
    }

    public static com.linecorp.linesdk.auth.LineLoginResult m(o6.c cVar) {
        return n(cVar.d(), cVar.c());
    }

    public static com.linecorp.linesdk.auth.LineLoginResult n(o6.d dVar, com.linecorp.linesdk.LineApiError lineApiError) {
        return new com.linecorp.linesdk.auth.LineLoginResult.b().o(dVar).i(lineApiError).h();
    }

    public static com.linecorp.linesdk.auth.LineLoginResult z(com.linecorp.linesdk.LineApiError lineApiError) {
        return n(o6.d.INTERNAL_ERROR, lineApiError);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.linecorp.linesdk.auth.LineLoginResult)) {
            return false;
        }
        com.linecorp.linesdk.auth.LineLoginResult lineLoginResult = (com.linecorp.linesdk.auth.LineLoginResult) obj;
        return y() == lineLoginResult.y() && j$.util.Objects.equals(w(), lineLoginResult.w()) && j$.util.Objects.equals(v(), lineLoginResult.v()) && j$.util.Objects.equals(r(), lineLoginResult.r()) && j$.util.Objects.equals(p(), lineLoginResult.p()) && j$.util.Objects.equals(q(), lineLoginResult.q()) && o().equals(lineLoginResult.o());
    }

    public int hashCode() {
        return j$.util.Objects.hash(y(), w(), v(), r(), p(), q(), o());
    }

    public com.linecorp.linesdk.LineApiError o() {
        return this.f22643g;
    }

    public java.lang.Boolean p() {
        java.lang.Boolean bool = this.f22641e;
        return bool == null ? java.lang.Boolean.FALSE : bool;
    }

    public com.linecorp.linesdk.LineCredential q() {
        return this.f22642f;
    }

    public com.linecorp.linesdk.LineIdToken r() {
        return this.f22640d;
    }

    public java.lang.String toString() {
        return "LineLoginResult{responseCode=" + this.f22637a + ", nonce='" + this.f22638b + "', lineProfile=" + this.f22639c + ", lineIdToken=" + this.f22640d + ", friendshipStatusChanged=" + this.f22641e + ", lineCredential=" + this.f22642f + ", errorData=" + this.f22643g + '}';
    }

    public com.linecorp.linesdk.LineProfile v() {
        return this.f22639c;
    }

    public java.lang.String w() {
        return this.f22638b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        y6.AbstractC3485d.d(parcel, this.f22637a);
        parcel.writeString(this.f22638b);
        parcel.writeParcelable(this.f22639c, i9);
        parcel.writeParcelable(this.f22640d, i9);
        parcel.writeValue(this.f22641e);
        parcel.writeParcelable(this.f22642f, i9);
        parcel.writeParcelable(this.f22643g, i9);
    }

    public o6.d y() {
        return this.f22637a;
    }

    /* synthetic */ LineLoginResult(com.linecorp.linesdk.auth.LineLoginResult.b bVar, com.linecorp.linesdk.auth.LineLoginResult.a aVar) {
        this(bVar);
    }

    private LineLoginResult(com.linecorp.linesdk.auth.LineLoginResult.b bVar) {
        this.f22637a = bVar.f22644a;
        this.f22638b = bVar.f22645b;
        this.f22639c = bVar.f22646c;
        this.f22640d = bVar.f22647d;
        this.f22641e = bVar.f22648e;
        this.f22642f = bVar.f22649f;
        this.f22643g = bVar.f22650g;
    }

    private LineLoginResult(android.os.Parcel parcel) {
        this.f22637a = (o6.d) y6.AbstractC3485d.b(parcel, o6.d.class);
        this.f22638b = parcel.readString();
        this.f22639c = (com.linecorp.linesdk.LineProfile) parcel.readParcelable(com.linecorp.linesdk.LineProfile.class.getClassLoader());
        this.f22640d = (com.linecorp.linesdk.LineIdToken) parcel.readParcelable(com.linecorp.linesdk.LineIdToken.class.getClassLoader());
        this.f22641e = (java.lang.Boolean) parcel.readValue(java.lang.Boolean.class.getClassLoader());
        this.f22642f = (com.linecorp.linesdk.LineCredential) parcel.readParcelable(com.linecorp.linesdk.LineCredential.class.getClassLoader());
        this.f22643g = (com.linecorp.linesdk.LineApiError) parcel.readParcelable(com.linecorp.linesdk.LineApiError.class.getClassLoader());
    }
}
