package com.linecorp.linesdk.auth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineAuthenticationParams implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.auth.LineAuthenticationParams> CREATOR = new com.linecorp.linesdk.auth.LineAuthenticationParams.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f22626a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22627b;

    /* renamed from: c, reason: collision with root package name */
    private final com.linecorp.linesdk.auth.LineAuthenticationParams.b f22628c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Locale f22629d;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.LineAuthenticationParams createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.auth.LineAuthenticationParams(parcel, (com.linecorp.linesdk.auth.LineAuthenticationParams.a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.auth.LineAuthenticationParams[] newArray(int i9) {
            return new com.linecorp.linesdk.auth.LineAuthenticationParams[i9];
        }
    }

    public enum b {
        normal,
        aggressive
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private java.util.List f22633a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f22634b;

        /* renamed from: c, reason: collision with root package name */
        private com.linecorp.linesdk.auth.LineAuthenticationParams.b f22635c;

        /* renamed from: d, reason: collision with root package name */
        private java.util.Locale f22636d;

        public com.linecorp.linesdk.auth.LineAuthenticationParams e() {
            return new com.linecorp.linesdk.auth.LineAuthenticationParams(this, (com.linecorp.linesdk.auth.LineAuthenticationParams.a) null);
        }

        public com.linecorp.linesdk.auth.LineAuthenticationParams.c f(java.util.List list) {
            this.f22633a = list;
            return this;
        }
    }

    /* synthetic */ LineAuthenticationParams(android.os.Parcel parcel, com.linecorp.linesdk.auth.LineAuthenticationParams.a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public com.linecorp.linesdk.auth.LineAuthenticationParams.b i() {
        return this.f22628c;
    }

    public java.lang.String l() {
        return this.f22627b;
    }

    public java.util.List m() {
        return this.f22626a;
    }

    public java.util.Locale n() {
        return this.f22629d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeStringList(o6.m.a(this.f22626a));
        parcel.writeString(this.f22627b);
        y6.AbstractC3485d.d(parcel, this.f22628c);
        parcel.writeSerializable(this.f22629d);
    }

    /* synthetic */ LineAuthenticationParams(com.linecorp.linesdk.auth.LineAuthenticationParams.c cVar, com.linecorp.linesdk.auth.LineAuthenticationParams.a aVar) {
        this(cVar);
    }

    private LineAuthenticationParams(com.linecorp.linesdk.auth.LineAuthenticationParams.c cVar) {
        this.f22626a = cVar.f22633a;
        this.f22627b = cVar.f22634b;
        this.f22628c = cVar.f22635c;
        this.f22629d = cVar.f22636d;
    }

    private LineAuthenticationParams(android.os.Parcel parcel) {
        this.f22626a = o6.m.b(parcel.createStringArrayList());
        this.f22627b = parcel.readString();
        this.f22628c = (com.linecorp.linesdk.auth.LineAuthenticationParams.b) y6.AbstractC3485d.b(parcel, com.linecorp.linesdk.auth.LineAuthenticationParams.b.class);
        this.f22629d = (java.util.Locale) parcel.readSerializable();
    }
}
