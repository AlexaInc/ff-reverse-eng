package com.linecorp.linesdk;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineFriendProfile extends com.linecorp.linesdk.LineProfile {
    public static final android.os.Parcelable.Creator<com.linecorp.linesdk.LineFriendProfile> CREATOR = new com.linecorp.linesdk.LineFriendProfile.a();

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f22552e;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineFriendProfile createFromParcel(android.os.Parcel parcel) {
            return new com.linecorp.linesdk.LineFriendProfile(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.linecorp.linesdk.LineFriendProfile[] newArray(int i9) {
            return new com.linecorp.linesdk.LineFriendProfile[i9];
        }
    }

    public LineFriendProfile(java.lang.String str, java.lang.String str2, android.net.Uri uri, java.lang.String str3, java.lang.String str4) {
        super(str, str2, uri, str3);
        this.f22552e = str4;
    }

    @Override // com.linecorp.linesdk.LineProfile
    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.linecorp.linesdk.LineFriendProfile) || !super.equals(obj)) {
            return false;
        }
        com.linecorp.linesdk.LineFriendProfile lineFriendProfile = (com.linecorp.linesdk.LineFriendProfile) obj;
        java.lang.String str = this.f22552e;
        return str != null ? str.equals(lineFriendProfile.f22552e) : lineFriendProfile.f22552e == null;
    }

    @Override // com.linecorp.linesdk.LineProfile
    public int hashCode() {
        int hashCode = super.hashCode() * 31;
        java.lang.String str = this.f22552e;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // com.linecorp.linesdk.LineProfile
    public java.lang.String toString() {
        return "LineFriendProfile{userId='" + m() + "', displayName='" + k() + "', pictureUrl=" + i() + ", statusMessage='" + l() + "', overriddenDisplayName='" + this.f22552e + "'}";
    }

    @Override // com.linecorp.linesdk.LineProfile, android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        super.writeToParcel(parcel, i9);
        parcel.writeString(this.f22552e);
    }

    protected LineFriendProfile(android.os.Parcel parcel) {
        super(parcel);
        this.f22552e = parcel.readString();
    }
}
