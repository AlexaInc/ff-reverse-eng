package com.beetalk.sdk.sns.networking.model;

import Y0.u;
import android.os.Parcel;
import android.os.Parcelable;
import com.appff.haptic.base.Utils;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SocialMediaProfileResponse implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SocialMediaProfileResponse> CREATOR = new a();

    @SerializedName("android_url")
    @NotNull
    private String androidUrl;

    @SerializedName("icon")
    @NotNull
    private String icon;

    @SerializedName("is_valid")
    private boolean isTokenValid;

    @SerializedName("name")
    @NotNull
    private String name;

    @SerializedName("platform")
    private int platform;

    @SerializedName("platform_uid")
    @NotNull
    private String platformUID;

    @SerializedName("update_time")
    private long updateTime;

    @SerializedName("web_url")
    @NotNull
    private String webUrl;

    @Metadata
    public static final class a implements Parcelable.Creator<SocialMediaProfileResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SocialMediaProfileResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SocialMediaProfileResponse(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SocialMediaProfileResponse[] newArray(int i5) {
            return new SocialMediaProfileResponse[i5];
        }
    }

    public SocialMediaProfileResponse() {
        this(null, null, 0, null, null, null, 0L, false, Utils.MAX_STRENGTH_VALUE, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SocialMediaProfileResponse)) {
            return false;
        }
        SocialMediaProfileResponse socialMediaProfileResponse = (SocialMediaProfileResponse) obj;
        return Intrinsics.a(this.name, socialMediaProfileResponse.name) && Intrinsics.a(this.platformUID, socialMediaProfileResponse.platformUID) && this.platform == socialMediaProfileResponse.platform && Intrinsics.a(this.icon, socialMediaProfileResponse.icon) && Intrinsics.a(this.webUrl, socialMediaProfileResponse.webUrl) && Intrinsics.a(this.androidUrl, socialMediaProfileResponse.androidUrl) && this.updateTime == socialMediaProfileResponse.updateTime && this.isTokenValid == socialMediaProfileResponse.isTokenValid;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((((((this.name.hashCode() * 31) + this.platformUID.hashCode()) * 31) + this.platform) * 31) + this.icon.hashCode()) * 31) + this.webUrl.hashCode()) * 31) + this.androidUrl.hashCode()) * 31) + u.a(this.updateTime)) * 31;
        boolean z5 = this.isTokenValid;
        int i5 = z5;
        if (z5 != 0) {
            i5 = 1;
        }
        return hashCode + i5;
    }

    public final String i() {
        return this.androidUrl;
    }

    public final String l() {
        return this.icon;
    }

    public final int m() {
        return this.platform;
    }

    public final String n() {
        return this.platformUID;
    }

    public final long o() {
        return this.updateTime;
    }

    public final String p() {
        return this.webUrl;
    }

    public final boolean q() {
        return this.isTokenValid;
    }

    public String toString() {
        return "SocialMediaProfileResponse(name=" + this.name + ", platformUID=" + this.platformUID + ", platform=" + this.platform + ", icon=" + this.icon + ", webUrl=" + this.webUrl + ", androidUrl=" + this.androidUrl + ", updateTime=" + this.updateTime + ", isTokenValid=" + this.isTokenValid + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.name);
        parcel.writeString(this.platformUID);
        parcel.writeInt(this.platform);
        parcel.writeString(this.icon);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.androidUrl);
        parcel.writeLong(this.updateTime);
        parcel.writeInt(this.isTokenValid ? 1 : 0);
    }

    public SocialMediaProfileResponse(@NotNull String str, @NotNull String str2, int i5, @NotNull String str3, @NotNull String str4, @NotNull String str5, long j5, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "platformUID");
        Intrinsics.checkNotNullParameter(str3, "icon");
        Intrinsics.checkNotNullParameter(str4, "webUrl");
        Intrinsics.checkNotNullParameter(str5, "androidUrl");
        this.name = str;
        this.platformUID = str2;
        this.platform = i5;
        this.icon = str3;
        this.webUrl = str4;
        this.androidUrl = str5;
        this.updateTime = j5;
        this.isTokenValid = z5;
    }

    public /* synthetic */ SocialMediaProfileResponse(String str, String str2, int i5, String str3, String str4, String str5, long j5, boolean z5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? "" : str2, (i6 & 4) != 0 ? 0 : i5, (i6 & 8) != 0 ? "" : str3, (i6 & 16) != 0 ? "" : str4, (i6 & 32) != 0 ? "" : str5, (i6 & 64) != 0 ? 0L : j5, (i6 & 128) != 0 ? false : z5);
    }
}
