package com.twitter.sdk.android.core.internal.oauth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class OAuth2Token extends com.twitter.sdk.android.core.a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.twitter.sdk.android.core.internal.oauth.OAuth2Token> CREATOR = new com.twitter.sdk.android.core.internal.oauth.OAuth2Token.a();

    @com.google.gson.annotations.SerializedName("access_token")
    private final java.lang.String accessToken;

    @com.google.gson.annotations.SerializedName("token_type")
    private final java.lang.String tokenType;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.internal.oauth.OAuth2Token createFromParcel(android.os.Parcel parcel) {
            return new com.twitter.sdk.android.core.internal.oauth.OAuth2Token(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.internal.oauth.OAuth2Token[] newArray(int i9) {
            return new com.twitter.sdk.android.core.internal.oauth.OAuth2Token[i9];
        }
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
        com.twitter.sdk.android.core.internal.oauth.OAuth2Token oAuth2Token = (com.twitter.sdk.android.core.internal.oauth.OAuth2Token) obj;
        if (j$.util.Objects.equals(this.accessToken, oAuth2Token.accessToken)) {
            return j$.util.Objects.equals(this.tokenType, oAuth2Token.tokenType);
        }
        return false;
    }

    public int hashCode() {
        java.lang.String str = this.tokenType;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        java.lang.String str2 = this.accessToken;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.tokenType);
        parcel.writeString(this.accessToken);
    }

    private OAuth2Token(android.os.Parcel parcel) {
        this.tokenType = parcel.readString();
        this.accessToken = parcel.readString();
    }
}
