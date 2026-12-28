package com.linecorp.linesdk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineAccessToken implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineAccessToken> CREATOR = new com.linecorp.linesdk.LineAccessToken.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22539a;

    /* renamed from: b, reason: collision with root package name */
    private final long f22540b;

    /* renamed from: c, reason: collision with root package name */
    private final long f22541c;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineAccessToken createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.LineAccessToken(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineAccessToken[] newArray(int i9) {
            return new com.linecorp.linesdk.LineAccessToken[i9];
        }
    }

    /* synthetic */ LineAccessToken(android.os.Parcel parcel, com.linecorp.linesdk.LineAccessToken.a aVar) {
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
        com.linecorp.linesdk.LineAccessToken lineAccessToken = (com.linecorp.linesdk.LineAccessToken) obj;
        if (this.f22540b == lineAccessToken.f22540b && this.f22541c == lineAccessToken.f22541c) {
            return this.f22539a.equals(lineAccessToken.f22539a);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f22539a.hashCode() * 31;
        long j9 = this.f22540b;
        int i9 = (hashCode + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f22541c;
        return i9 + ((int) (j10 ^ (j10 >>> 32)));
    }

    public java.lang.String i() {
        return this.f22539a;
    }

    public java.lang.String toString() {
        return "LineAccessToken{accessToken='" + y6.AbstractC3482a.a(this.f22539a) + "', expiresInMillis=" + this.f22540b + ", issuedClientTimeMillis=" + this.f22541c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f22539a);
        parcel.writeLong(this.f22540b);
        parcel.writeLong(this.f22541c);
    }

    public LineAccessToken(java.lang.String str, long j9, long j10) {
        this.f22539a = str;
        this.f22540b = j9;
        this.f22541c = j10;
    }

    private LineAccessToken(android.os.Parcel parcel) {
        this.f22539a = parcel.readString();
        this.f22540b = parcel.readLong();
        this.f22541c = parcel.readLong();
    }
}
