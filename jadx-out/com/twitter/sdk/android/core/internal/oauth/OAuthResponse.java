package com.twitter.sdk.android.core.internal.oauth;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class OAuthResponse implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.twitter.sdk.android.core.internal.oauth.OAuthResponse> CREATOR = new com.twitter.sdk.android.core.internal.oauth.OAuthResponse.a();

    /* renamed from: a, reason: collision with root package name */
    public final com.twitter.sdk.android.core.TwitterAuthToken f22779a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f22780b;

    /* renamed from: c, reason: collision with root package name */
    public final long f22781c;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.internal.oauth.OAuthResponse createFromParcel(android.os.Parcel parcel) {
            return new com.twitter.sdk.android.core.internal.oauth.OAuthResponse(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.internal.oauth.OAuthResponse[] newArray(int i9) {
            return new com.twitter.sdk.android.core.internal.oauth.OAuthResponse[i9];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String toString() {
        return "authToken=" + this.f22779a + ",userName=" + this.f22780b + ",userId=" + this.f22781c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeParcelable(this.f22779a, i9);
        parcel.writeString(this.f22780b);
        parcel.writeLong(this.f22781c);
    }

    public OAuthResponse(com.twitter.sdk.android.core.TwitterAuthToken twitterAuthToken, java.lang.String str, long j9) {
        this.f22779a = twitterAuthToken;
        this.f22780b = str;
        this.f22781c = j9;
    }

    private OAuthResponse(android.os.Parcel parcel) {
        this.f22779a = (com.twitter.sdk.android.core.TwitterAuthToken) parcel.readParcelable(com.twitter.sdk.android.core.TwitterAuthToken.class.getClassLoader());
        this.f22780b = parcel.readString();
        this.f22781c = parcel.readLong();
    }
}
