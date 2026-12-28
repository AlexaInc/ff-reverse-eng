package com.linecorp.linesdk.auth.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
class LineAuthenticationStatus implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.auth.internal.LineAuthenticationStatus> CREATOR = new com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.a();

    /* renamed from: a, reason: collision with root package name */
    private com.linecorp.linesdk.internal.pkce.PKCECode f22654a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f22655b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f22656c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f22657d;

    /* renamed from: e, reason: collision with root package name */
    private com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b f22658e;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.internal.LineAuthenticationStatus createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.auth.internal.LineAuthenticationStatus(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.internal.LineAuthenticationStatus[] newArray(int i9) {
            return new com.linecorp.linesdk.auth.internal.LineAuthenticationStatus[i9];
        }
    }

    enum b {
        INIT,
        STARTED,
        INTENT_RECEIVED,
        INTENT_HANDLED
    }

    /* synthetic */ LineAuthenticationStatus(android.os.Parcel parcel, com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    void i() {
        this.f22658e = com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.INTENT_HANDLED;
    }

    void l() {
        this.f22658e = com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.INTENT_RECEIVED;
    }

    public void m() {
        this.f22658e = com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.STARTED;
    }

    public java.lang.String n() {
        return this.f22656c;
    }

    public java.lang.String o() {
        return this.f22657d;
    }

    com.linecorp.linesdk.internal.pkce.PKCECode p() {
        return this.f22654a;
    }

    java.lang.String q() {
        return this.f22655b;
    }

    public com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b r() {
        return this.f22658e;
    }

    public void v(java.lang.String str) {
        this.f22656c = str;
    }

    public void w(java.lang.String str) {
        this.f22657d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeParcelable(this.f22654a, i9);
        parcel.writeString(this.f22655b);
        parcel.writeByte((byte) this.f22658e.ordinal());
        parcel.writeString(this.f22656c);
        parcel.writeString(this.f22657d);
    }

    void y(com.linecorp.linesdk.internal.pkce.PKCECode pKCECode) {
        this.f22654a = pKCECode;
    }

    void z(java.lang.String str) {
        this.f22655b = str;
    }

    LineAuthenticationStatus() {
        this.f22658e = com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.INIT;
    }

    private LineAuthenticationStatus(android.os.Parcel parcel) {
        this.f22658e = com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.INIT;
        this.f22654a = (com.linecorp.linesdk.internal.pkce.PKCECode) parcel.readParcelable(com.linecorp.linesdk.internal.pkce.PKCECode.class.getClassLoader());
        this.f22655b = parcel.readString();
        this.f22658e = com.linecorp.linesdk.auth.internal.LineAuthenticationStatus.b.values()[parcel.readByte()];
        this.f22656c = parcel.readString();
        this.f22657d = parcel.readString();
    }
}
