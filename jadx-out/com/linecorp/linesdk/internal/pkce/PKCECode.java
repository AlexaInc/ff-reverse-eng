package com.linecorp.linesdk.internal.pkce;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class PKCECode implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.internal.pkce.PKCECode> CREATOR = new com.linecorp.linesdk.internal.pkce.PKCECode.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22695a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22696b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.internal.pkce.PKCECode createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.internal.pkce.PKCECode(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.internal.pkce.PKCECode[] newArray(int i9) {
            return new com.linecorp.linesdk.internal.pkce.PKCECode[i9];
        }
    }

    /* synthetic */ PKCECode(android.os.Parcel parcel, com.linecorp.linesdk.internal.pkce.PKCECode.a aVar) {
        this(parcel);
    }

    private static java.lang.String i(java.lang.String str) {
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            return android.util.Base64.encodeToString(messageDigest.digest(), 11);
        } catch (java.security.NoSuchAlgorithmException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    private static java.lang.String l() {
        return y6.AbstractC3486e.a(64);
    }

    public static com.linecorp.linesdk.internal.pkce.PKCECode o() {
        return new com.linecorp.linesdk.internal.pkce.PKCECode(l());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.linecorp.linesdk.internal.pkce.PKCECode)) {
            return false;
        }
        com.linecorp.linesdk.internal.pkce.PKCECode pKCECode = (com.linecorp.linesdk.internal.pkce.PKCECode) obj;
        if (this.f22695a.equals(pKCECode.f22695a)) {
            return this.f22696b.equals(pKCECode.f22696b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f22695a.hashCode() * 31) + this.f22696b.hashCode();
    }

    public java.lang.String m() {
        return this.f22696b;
    }

    public java.lang.String n() {
        return this.f22695a;
    }

    public java.lang.String toString() {
        return "PKCECode{verifier='" + this.f22695a + "', challenge='" + this.f22696b + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f22695a);
    }

    private PKCECode(java.lang.String str) {
        this.f22695a = str;
        this.f22696b = i(str);
    }

    private PKCECode(android.os.Parcel parcel) {
        java.lang.String readString = parcel.readString();
        this.f22695a = readString;
        this.f22696b = i(readString);
    }
}
