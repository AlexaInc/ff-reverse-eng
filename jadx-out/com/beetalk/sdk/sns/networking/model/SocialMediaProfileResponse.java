package com.beetalk.sdk.sns.networking.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SocialMediaProfileResponse implements android.os.Parcelable {

    @org.jetbrains.annotations.NotNull
    public static final android.os.Parcelable.Creator<com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse> CREATOR = new com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse.a();

    @com.google.gson.annotations.SerializedName("android_url")
    @org.jetbrains.annotations.NotNull
    private java.lang.String androidUrl;

    @com.google.gson.annotations.SerializedName("icon")
    @org.jetbrains.annotations.NotNull
    private java.lang.String icon;

    @com.google.gson.annotations.SerializedName("is_valid")
    private boolean isTokenValid;

    @com.google.gson.annotations.SerializedName("name")
    @org.jetbrains.annotations.NotNull
    private java.lang.String name;

    @com.google.gson.annotations.SerializedName("platform")
    private int platform;

    @com.google.gson.annotations.SerializedName("platform_uid")
    @org.jetbrains.annotations.NotNull
    private java.lang.String platformUID;

    @com.google.gson.annotations.SerializedName("update_time")
    private long updateTime;

    @com.google.gson.annotations.SerializedName("web_url")
    @org.jetbrains.annotations.NotNull
    private java.lang.String webUrl;

    @kotlin.Metadata
    public static final class a implements android.os.Parcelable.Creator<com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse createFromParcel(android.os.Parcel parcel) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse[] newArray(int i9) {
            return new com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse[i9];
        }
    }

    public SocialMediaProfileResponse() {
        this(null, null, 0, null, null, null, 0L, false, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse)) {
            return false;
        }
        com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse socialMediaProfileResponse = (com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.name, socialMediaProfileResponse.name) && kotlin.jvm.internal.Intrinsics.a(this.platformUID, socialMediaProfileResponse.platformUID) && this.platform == socialMediaProfileResponse.platform && kotlin.jvm.internal.Intrinsics.a(this.icon, socialMediaProfileResponse.icon) && kotlin.jvm.internal.Intrinsics.a(this.webUrl, socialMediaProfileResponse.webUrl) && kotlin.jvm.internal.Intrinsics.a(this.androidUrl, socialMediaProfileResponse.androidUrl) && this.updateTime == socialMediaProfileResponse.updateTime && this.isTokenValid == socialMediaProfileResponse.isTokenValid;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((this.name.hashCode() * 31) + this.platformUID.hashCode()) * 31) + this.platform) * 31) + this.icon.hashCode()) * 31) + this.webUrl.hashCode()) * 31) + this.androidUrl.hashCode()) * 31) + Y0.u.a(this.updateTime)) * 31;
        boolean z9 = this.isTokenValid;
        int i9 = z9;
        if (z9 != 0) {
            i9 = 1;
        }
        return hashCode + i9;
    }

    public final java.lang.String i() {
        return this.androidUrl;
    }

    public final java.lang.String l() {
        return this.icon;
    }

    public final int m() {
        return this.platform;
    }

    public final java.lang.String n() {
        return this.platformUID;
    }

    public final long o() {
        return this.updateTime;
    }

    public final java.lang.String p() {
        return this.webUrl;
    }

    public final boolean q() {
        return this.isTokenValid;
    }

    public java.lang.String toString() {
        return "SocialMediaProfileResponse(name=" + this.name + ", platformUID=" + this.platformUID + ", platform=" + this.platform + ", icon=" + this.icon + ", webUrl=" + this.webUrl + ", androidUrl=" + this.androidUrl + ", updateTime=" + this.updateTime + ", isTokenValid=" + this.isTokenValid + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.name);
        out.writeString(this.platformUID);
        out.writeInt(this.platform);
        out.writeString(this.icon);
        out.writeString(this.webUrl);
        out.writeString(this.androidUrl);
        out.writeLong(this.updateTime);
        out.writeInt(this.isTokenValid ? 1 : 0);
    }

    public SocialMediaProfileResponse(@org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull java.lang.String platformUID, int i9, @org.jetbrains.annotations.NotNull java.lang.String icon, @org.jetbrains.annotations.NotNull java.lang.String webUrl, @org.jetbrains.annotations.NotNull java.lang.String androidUrl, long j9, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(platformUID, "platformUID");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(icon, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(androidUrl, "androidUrl");
        this.name = name;
        this.platformUID = platformUID;
        this.platform = i9;
        this.icon = icon;
        this.webUrl = webUrl;
        this.androidUrl = androidUrl;
        this.updateTime = j9;
        this.isTokenValid = z9;
    }

    public /* synthetic */ SocialMediaProfileResponse(java.lang.String str, java.lang.String str2, int i9, java.lang.String str3, java.lang.String str4, java.lang.String str5, long j9, boolean z9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? 0 : i9, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? "" : str4, (i10 & 32) != 0 ? "" : str5, (i10 & 64) != 0 ? 0L : j9, (i10 & 128) != 0 ? false : z9);
    }
}
