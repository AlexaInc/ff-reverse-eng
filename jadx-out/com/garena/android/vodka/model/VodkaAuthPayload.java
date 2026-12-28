package com.garena.android.vodka.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaAuthPayload {

    @com.google.gson.annotations.SerializedName("account_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String accountId;

    @com.google.gson.annotations.SerializedName("app_key")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String appKey;

    @com.google.gson.annotations.SerializedName("auth_result")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String authResult;

    @com.google.gson.annotations.SerializedName("auth_time")
    private final long authTime;

    @com.google.gson.annotations.SerializedName("auth_url")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String authUrl;

    @com.google.gson.annotations.SerializedName("cpu_chip")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String cpuChip;

    @com.google.gson.annotations.SerializedName("cpu_core_count")
    private final int cpuCoreCount;

    @com.google.gson.annotations.SerializedName("device_model")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String deviceModel;

    @com.google.gson.annotations.SerializedName("os_type")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String osType;

    @com.google.gson.annotations.SerializedName("os_version")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String osVersion;

    @com.google.gson.annotations.SerializedName("region")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String region;

    @com.google.gson.annotations.SerializedName("sdk_version")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String sdkVersion;

    public VodkaAuthPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, @org.jetbrains.annotations.NotNull java.lang.String sdkVersion, @org.jetbrains.annotations.NotNull java.lang.String osType, @org.jetbrains.annotations.NotNull java.lang.String osVersion, @org.jetbrains.annotations.NotNull java.lang.String deviceModel, @org.jetbrains.annotations.NotNull java.lang.String authUrl, long j9, @org.jetbrains.annotations.NotNull java.lang.String authResult, @org.jetbrains.annotations.NotNull java.lang.String cpuChip, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(osType, "osType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authUrl, "authUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authResult, "authResult");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cpuChip, "cpuChip");
        this.accountId = accountId;
        this.region = region;
        this.appKey = appKey;
        this.sdkVersion = sdkVersion;
        this.osType = osType;
        this.osVersion = osVersion;
        this.deviceModel = deviceModel;
        this.authUrl = authUrl;
        this.authTime = j9;
        this.authResult = authResult;
        this.cpuChip = cpuChip;
        this.cpuCoreCount = i9;
    }

    public static /* synthetic */ com.garena.android.vodka.model.VodkaAuthPayload copy$default(com.garena.android.vodka.model.VodkaAuthPayload vodkaAuthPayload, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, java.lang.String str6, java.lang.String str7, java.lang.String str8, long j9, java.lang.String str9, java.lang.String str10, int i9, int i10, java.lang.Object obj) {
        if ((i10 & 1) != 0) {
            str = vodkaAuthPayload.accountId;
        }
        return vodkaAuthPayload.copy(str, (i10 & 2) != 0 ? vodkaAuthPayload.region : str2, (i10 & 4) != 0 ? vodkaAuthPayload.appKey : str3, (i10 & 8) != 0 ? vodkaAuthPayload.sdkVersion : str4, (i10 & 16) != 0 ? vodkaAuthPayload.osType : str5, (i10 & 32) != 0 ? vodkaAuthPayload.osVersion : str6, (i10 & 64) != 0 ? vodkaAuthPayload.deviceModel : str7, (i10 & 128) != 0 ? vodkaAuthPayload.authUrl : str8, (i10 & 256) != 0 ? vodkaAuthPayload.authTime : j9, (i10 & 512) != 0 ? vodkaAuthPayload.authResult : str9, (i10 & 1024) != 0 ? vodkaAuthPayload.cpuChip : str10, (i10 & 2048) != 0 ? vodkaAuthPayload.cpuCoreCount : i9);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
        return this.accountId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component10() {
        return this.authResult;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component11() {
        return this.cpuChip;
    }

    public final int component12() {
        return this.cpuCoreCount;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return this.region;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3() {
        return this.appKey;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component4() {
        return this.sdkVersion;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component5() {
        return this.osType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component6() {
        return this.osVersion;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component7() {
        return this.deviceModel;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component8() {
        return this.authUrl;
    }

    public final long component9() {
        return this.authTime;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.VodkaAuthPayload copy(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, @org.jetbrains.annotations.NotNull java.lang.String sdkVersion, @org.jetbrains.annotations.NotNull java.lang.String osType, @org.jetbrains.annotations.NotNull java.lang.String osVersion, @org.jetbrains.annotations.NotNull java.lang.String deviceModel, @org.jetbrains.annotations.NotNull java.lang.String authUrl, long j9, @org.jetbrains.annotations.NotNull java.lang.String authResult, @org.jetbrains.annotations.NotNull java.lang.String cpuChip, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(osType, "osType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authUrl, "authUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authResult, "authResult");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cpuChip, "cpuChip");
        return new com.garena.android.vodka.model.VodkaAuthPayload(accountId, region, appKey, sdkVersion, osType, osVersion, deviceModel, authUrl, j9, authResult, cpuChip, i9);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.VodkaAuthPayload)) {
            return false;
        }
        com.garena.android.vodka.model.VodkaAuthPayload vodkaAuthPayload = (com.garena.android.vodka.model.VodkaAuthPayload) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.accountId, vodkaAuthPayload.accountId) && kotlin.jvm.internal.Intrinsics.a(this.region, vodkaAuthPayload.region) && kotlin.jvm.internal.Intrinsics.a(this.appKey, vodkaAuthPayload.appKey) && kotlin.jvm.internal.Intrinsics.a(this.sdkVersion, vodkaAuthPayload.sdkVersion) && kotlin.jvm.internal.Intrinsics.a(this.osType, vodkaAuthPayload.osType) && kotlin.jvm.internal.Intrinsics.a(this.osVersion, vodkaAuthPayload.osVersion) && kotlin.jvm.internal.Intrinsics.a(this.deviceModel, vodkaAuthPayload.deviceModel) && kotlin.jvm.internal.Intrinsics.a(this.authUrl, vodkaAuthPayload.authUrl) && this.authTime == vodkaAuthPayload.authTime && kotlin.jvm.internal.Intrinsics.a(this.authResult, vodkaAuthPayload.authResult) && kotlin.jvm.internal.Intrinsics.a(this.cpuChip, vodkaAuthPayload.cpuChip) && this.cpuCoreCount == vodkaAuthPayload.cpuCoreCount;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAccountId() {
        return this.accountId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAppKey() {
        return this.appKey;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAuthResult() {
        return this.authResult;
    }

    public final long getAuthTime() {
        return this.authTime;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAuthUrl() {
        return this.authUrl;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCpuChip() {
        return this.cpuChip;
    }

    public final int getCpuCoreCount() {
        return this.cpuCoreCount;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getDeviceModel() {
        return this.deviceModel;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getOsType() {
        return this.osType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getOsVersion() {
        return this.osVersion;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRegion() {
        return this.region;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getSdkVersion() {
        return this.sdkVersion;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.accountId.hashCode() * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31) + this.osType.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + this.authUrl.hashCode()) * 31) + Y0.u.a(this.authTime)) * 31) + this.authResult.hashCode()) * 31) + this.cpuChip.hashCode()) * 31) + this.cpuCoreCount;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VodkaAuthPayload(accountId=" + this.accountId + ", region=" + this.region + ", appKey=" + this.appKey + ", sdkVersion=" + this.sdkVersion + ", osType=" + this.osType + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", authUrl=" + this.authUrl + ", authTime=" + this.authTime + ", authResult=" + this.authResult + ", cpuChip=" + this.cpuChip + ", cpuCoreCount=" + this.cpuCoreCount + ")";
    }
}
