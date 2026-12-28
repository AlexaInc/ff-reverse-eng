package com.linecorp.linesdk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineProfile implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineProfile> CREATOR = new com.linecorp.linesdk.LineProfile.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22608a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22609b;

    /* renamed from: c, reason: collision with root package name */
    private final android.net.Uri f22610c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f22611d;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineProfile createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.LineProfile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineProfile[] newArray(int i9) {
            return new com.linecorp.linesdk.LineProfile[i9];
        }
    }

    public LineProfile(java.lang.String str, java.lang.String str2, android.net.Uri uri, java.lang.String str3) {
        this.f22608a = str;
        this.f22609b = str2;
        this.f22610c = uri;
        this.f22611d = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            com.linecorp.linesdk.LineProfile lineProfile = (com.linecorp.linesdk.LineProfile) obj;
            if (!this.f22608a.equals(lineProfile.f22608a) || !this.f22609b.equals(lineProfile.f22609b)) {
                return false;
            }
            android.net.Uri uri = this.f22610c;
            if (uri == null ? lineProfile.f22610c != null : !uri.equals(lineProfile.f22610c)) {
                return false;
            }
            java.lang.String str = this.f22611d;
            java.lang.String str2 = lineProfile.f22611d;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((this.f22608a.hashCode() * 31) + this.f22609b.hashCode()) * 31;
        android.net.Uri uri = this.f22610c;
        int hashCode2 = (hashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        java.lang.String str = this.f22611d;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public android.net.Uri i() {
        return this.f22610c;
    }

    public java.lang.String k() {
        return this.f22609b;
    }

    public java.lang.String l() {
        return this.f22611d;
    }

    public java.lang.String m() {
        return this.f22608a;
    }

    public java.lang.String toString() {
        return "LineProfile{userId='" + this.f22608a + "', displayName='" + this.f22609b + "', pictureUrl=" + this.f22610c + ", statusMessage='" + this.f22611d + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f22608a);
        parcel.writeString(this.f22609b);
        parcel.writeParcelable(this.f22610c, i9);
        parcel.writeString(this.f22611d);
    }

    protected LineProfile(android.os.Parcel parcel) {
        this.f22608a = parcel.readString();
        this.f22609b = parcel.readString();
        this.f22610c = (android.net.Uri) parcel.readParcelable(android.net.Uri.class.getClassLoader());
        this.f22611d = parcel.readString();
    }
}
