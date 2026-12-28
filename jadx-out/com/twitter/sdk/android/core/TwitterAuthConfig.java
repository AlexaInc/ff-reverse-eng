package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class TwitterAuthConfig implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.twitter.sdk.android.core.TwitterAuthConfig> CREATOR = new com.twitter.sdk.android.core.TwitterAuthConfig.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22747a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22748b;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.TwitterAuthConfig createFromParcel(android.os.Parcel parcel) {
            return new com.twitter.sdk.android.core.TwitterAuthConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.twitter.sdk.android.core.TwitterAuthConfig[] newArray(int i9) {
            return new com.twitter.sdk.android.core.TwitterAuthConfig[i9];
        }
    }

    static java.lang.String n(java.lang.String str) {
        if (str != null) {
            return str.trim();
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String i() {
        return this.f22747a;
    }

    public java.lang.String l() {
        return this.f22748b;
    }

    public int m() {
        return 140;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f22747a);
        parcel.writeString(this.f22748b);
    }

    public TwitterAuthConfig(java.lang.String str, java.lang.String str2) {
        if (str == null || str2 == null) {
            throw new java.lang.IllegalArgumentException("TwitterAuthConfig must not be created with null consumer key or secret.");
        }
        this.f22747a = n(str);
        this.f22748b = n(str2);
    }

    private TwitterAuthConfig(android.os.Parcel parcel) {
        this.f22747a = parcel.readString();
        this.f22748b = parcel.readString();
    }
}
