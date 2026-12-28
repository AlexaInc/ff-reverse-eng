package com.linecorp.linesdk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineCredential implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineCredential> CREATOR = new com.linecorp.linesdk.LineCredential.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.linecorp.linesdk.LineAccessToken f22550a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.List f22551b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineCredential createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.LineCredential(parcel, (com.linecorp.linesdk.LineCredential.a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineCredential[] newArray(int i9) {
            return new com.linecorp.linesdk.LineCredential[i9];
        }
    }

    /* synthetic */ LineCredential(android.os.Parcel parcel, com.linecorp.linesdk.LineCredential.a aVar) {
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
        com.linecorp.linesdk.LineCredential lineCredential = (com.linecorp.linesdk.LineCredential) obj;
        if (this.f22550a.equals(lineCredential.f22550a)) {
            return this.f22551b.equals(lineCredential.f22551b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f22550a.hashCode() * 31) + this.f22551b.hashCode();
    }

    public com.linecorp.linesdk.LineAccessToken i() {
        return this.f22550a;
    }

    public java.lang.String toString() {
        return "LineCredential{accessToken=" + y6.AbstractC3482a.a(this.f22550a) + ", scopes=" + this.f22551b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeParcelable(this.f22550a, i9);
        parcel.writeStringList(o6.m.a(this.f22551b));
    }

    public LineCredential(com.linecorp.linesdk.LineAccessToken lineAccessToken, java.util.List list) {
        this.f22550a = lineAccessToken;
        this.f22551b = list;
    }

    private LineCredential(android.os.Parcel parcel) {
        this.f22550a = (com.linecorp.linesdk.LineAccessToken) parcel.readParcelable(com.linecorp.linesdk.LineAccessToken.class.getClassLoader());
        java.util.ArrayList arrayList = new java.util.ArrayList(8);
        parcel.readStringList(arrayList);
        this.f22551b = o6.m.b(arrayList);
    }
}
