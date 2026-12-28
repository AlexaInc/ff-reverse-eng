package com.garena.android.vodka.model;

import Y0.u;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaAuthPayload {

    @SerializedName("account_id")
    @NotNull
    private final String accountId;

    @SerializedName("app_key")
    @NotNull
    private final String appKey;

    @SerializedName("auth_result")
    @NotNull
    private final String authResult;

    @SerializedName("auth_time")
    private final long authTime;

    @SerializedName("auth_url")
    @NotNull
    private final String authUrl;

    @SerializedName("cpu_chip")
    @NotNull
    private final String cpuChip;

    @SerializedName("cpu_core_count")
    private final int cpuCoreCount;

    @SerializedName("device_model")
    @NotNull
    private final String deviceModel;

    @SerializedName("os_type")
    @NotNull
    private final String osType;

    @SerializedName("os_version")
    @NotNull
    private final String osVersion;

    @SerializedName("region")
    @NotNull
    private final String region;

    @SerializedName("sdk_version")
    @NotNull
    private final String sdkVersion;

    public VodkaAuthPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, long j5, @NotNull String str9, @NotNull String str10, int i5) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "region");
        Intrinsics.checkNotNullParameter(str3, "appKey");
        Intrinsics.checkNotNullParameter(str4, "sdkVersion");
        Intrinsics.checkNotNullParameter(str5, "osType");
        Intrinsics.checkNotNullParameter(str6, "osVersion");
        Intrinsics.checkNotNullParameter(str7, "deviceModel");
        Intrinsics.checkNotNullParameter(str8, "authUrl");
        Intrinsics.checkNotNullParameter(str9, "authResult");
        Intrinsics.checkNotNullParameter(str10, "cpuChip");
        this.accountId = str;
        this.region = str2;
        this.appKey = str3;
        this.sdkVersion = str4;
        this.osType = str5;
        this.osVersion = str6;
        this.deviceModel = str7;
        this.authUrl = str8;
        this.authTime = j5;
        this.authResult = str9;
        this.cpuChip = str10;
        this.cpuCoreCount = i5;
    }

    public static /* synthetic */ VodkaAuthPayload copy$default(VodkaAuthPayload vodkaAuthPayload, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j5, String str9, String str10, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = vodkaAuthPayload.accountId;
        }
        return vodkaAuthPayload.copy(str, (i6 & 2) != 0 ? vodkaAuthPayload.region : str2, (i6 & 4) != 0 ? vodkaAuthPayload.appKey : str3, (i6 & 8) != 0 ? vodkaAuthPayload.sdkVersion : str4, (i6 & 16) != 0 ? vodkaAuthPayload.osType : str5, (i6 & 32) != 0 ? vodkaAuthPayload.osVersion : str6, (i6 & 64) != 0 ? vodkaAuthPayload.deviceModel : str7, (i6 & 128) != 0 ? vodkaAuthPayload.authUrl : str8, (i6 & 256) != 0 ? vodkaAuthPayload.authTime : j5, (i6 & 512) != 0 ? vodkaAuthPayload.authResult : str9, (i6 & 1024) != 0 ? vodkaAuthPayload.cpuChip : str10, (i6 & 2048) != 0 ? vodkaAuthPayload.cpuCoreCount : i5);
    }

    @NotNull
    public final String component1() {
        return this.accountId;
    }

    @NotNull
    public final String component10() {
        return this.authResult;
    }

    @NotNull
    public final String component11() {
        return this.cpuChip;
    }

    public final int component12() {
        return this.cpuCoreCount;
    }

    @NotNull
    public final String component2() {
        return this.region;
    }

    @NotNull
    public final String component3() {
        return this.appKey;
    }

    @NotNull
    public final String component4() {
        return this.sdkVersion;
    }

    @NotNull
    public final String component5() {
        return this.osType;
    }

    @NotNull
    public final String component6() {
        return this.osVersion;
    }

    @NotNull
    public final String component7() {
        return this.deviceModel;
    }

    @NotNull
    public final String component8() {
        return this.authUrl;
    }

    public final long component9() {
        return this.authTime;
    }

    @NotNull
    public final VodkaAuthPayload copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, long j5, @NotNull String str9, @NotNull String str10, int i5) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "region");
        Intrinsics.checkNotNullParameter(str3, "appKey");
        Intrinsics.checkNotNullParameter(str4, "sdkVersion");
        Intrinsics.checkNotNullParameter(str5, "osType");
        Intrinsics.checkNotNullParameter(str6, "osVersion");
        Intrinsics.checkNotNullParameter(str7, "deviceModel");
        Intrinsics.checkNotNullParameter(str8, "authUrl");
        Intrinsics.checkNotNullParameter(str9, "authResult");
        Intrinsics.checkNotNullParameter(str10, "cpuChip");
        return new VodkaAuthPayload(str, str2, str3, str4, str5, str6, str7, str8, j5, str9, str10, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodkaAuthPayload)) {
            return false;
        }
        VodkaAuthPayload vodkaAuthPayload = (VodkaAuthPayload) obj;
        return Intrinsics.a(this.accountId, vodkaAuthPayload.accountId) && Intrinsics.a(this.region, vodkaAuthPayload.region) && Intrinsics.a(this.appKey, vodkaAuthPayload.appKey) && Intrinsics.a(this.sdkVersion, vodkaAuthPayload.sdkVersion) && Intrinsics.a(this.osType, vodkaAuthPayload.osType) && Intrinsics.a(this.osVersion, vodkaAuthPayload.osVersion) && Intrinsics.a(this.deviceModel, vodkaAuthPayload.deviceModel) && Intrinsics.a(this.authUrl, vodkaAuthPayload.authUrl) && this.authTime == vodkaAuthPayload.authTime && Intrinsics.a(this.authResult, vodkaAuthPayload.authResult) && Intrinsics.a(this.cpuChip, vodkaAuthPayload.cpuChip) && this.cpuCoreCount == vodkaAuthPayload.cpuCoreCount;
    }

    @NotNull
    public final String getAccountId() {
        return this.accountId;
    }

    @NotNull
    public final String getAppKey() {
        return this.appKey;
    }

    @NotNull
    public final String getAuthResult() {
        return this.authResult;
    }

    public final long getAuthTime() {
        return this.authTime;
    }

    @NotNull
    public final String getAuthUrl() {
        return this.authUrl;
    }

    @NotNull
    public final String getCpuChip() {
        return this.cpuChip;
    }

    public final int getCpuCoreCount() {
        return this.cpuCoreCount;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    public final String getOsType() {
        return this.osType;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    @NotNull
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.accountId.hashCode() * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31) + this.osType.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.authUrl.hashCode()) * 31) + u.a(this.authTime)) * 31) + this.authResult.hashCode()) * 31) + this.cpuChip.hashCode()) * 31) + this.cpuCoreCount;
    }

    @NotNull
    public String toString() {
        return "VodkaAuthPayload(accountId=" + this.accountId + ", region=" + this.region + ", appKey=" + this.appKey + ", sdkVersion=" + this.sdkVersion + ", osType=" + this.osType + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", authUrl=" + this.authUrl + ", authTime=" + this.authTime + ", authResult=" + this.authResult + ", cpuChip=" + this.cpuChip + ", cpuCoreCount=" + this.cpuCoreCount + ")";
    }
}
