package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class TwitterAuthToken extends com.twitter.sdk.android.core.a implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.twitter.sdk.android.core.TwitterAuthToken> CREATOR = new com.twitter.sdk.android.core.TwitterAuthToken.a();

    @com.google.gson.annotations.SerializedName("secret")
    public final java.lang.String secret;

    @com.google.gson.annotations.SerializedName("token")
    public final java.lang.String token;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.TwitterAuthToken createFromParcel(android.os.Parcel parcel) {
            return new com.twitter.sdk.android.core.TwitterAuthToken(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.TwitterAuthToken[] newArray(int i9) {
            return new com.twitter.sdk.android.core.TwitterAuthToken[i9];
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
        if (!(obj instanceof com.twitter.sdk.android.core.TwitterAuthToken)) {
            return false;
        }
        com.twitter.sdk.android.core.TwitterAuthToken twitterAuthToken = (com.twitter.sdk.android.core.TwitterAuthToken) obj;
        if (j$.util.Objects.equals(this.secret, twitterAuthToken.secret)) {
            return j$.util.Objects.equals(this.token, twitterAuthToken.token);
        }
        return false;
    }

    public int hashCode() {
        java.lang.String str = this.token;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        java.lang.String str2 = this.secret;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "token=" + this.token + ",secret=" + this.secret;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.token);
        parcel.writeString(this.secret);
    }

    public TwitterAuthToken(java.lang.String str, java.lang.String str2) {
        this.token = str;
        this.secret = str2;
    }

    private TwitterAuthToken(android.os.Parcel parcel) {
        this.token = parcel.readString();
        this.secret = parcel.readString();
    }
}
