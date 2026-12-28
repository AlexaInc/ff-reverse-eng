package com.garena.android.vodka.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaSignalingLoginPayload {

    @com.google.gson.annotations.SerializedName("account_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String accountId;

    @com.google.gson.annotations.SerializedName("app_key")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String appKey;

    @com.google.gson.annotations.SerializedName("channel_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String channelId;

    @com.google.gson.annotations.SerializedName("is_reconnect")
    private final int isReconnect;

    @com.google.gson.annotations.SerializedName("login_result")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String loginResult;

    @com.google.gson.annotations.SerializedName("login_time")
    private final long loginTime;

    @com.google.gson.annotations.SerializedName("network_typ")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String networkType;

    @com.google.gson.annotations.SerializedName("region")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String region;

    @com.google.gson.annotations.SerializedName("retry_count")
    private final int retryCount;

    @com.google.gson.annotations.SerializedName("signaling_server_ip")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String signalingServerIp;

    @com.google.gson.annotations.SerializedName("signaling_server_port")
    private final int signalingServerPort;

    public VodkaSignalingLoginPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, @org.jetbrains.annotations.NotNull java.lang.String signalingServerIp, int i9, @org.jetbrains.annotations.NotNull java.lang.String networkType, int i10, int i11, long j9, @org.jetbrains.annotations.NotNull java.lang.String loginResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signalingServerIp, "signalingServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkType, "networkType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(loginResult, "loginResult");
        this.accountId = accountId;
        this.channelId = channelId;
        this.region = region;
        this.appKey = appKey;
        this.signalingServerIp = signalingServerIp;
        this.signalingServerPort = i9;
        this.networkType = networkType;
        this.isReconnect = i10;
        this.retryCount = i11;
        this.loginTime = j9;
        this.loginResult = loginResult;
    }

    public static /* synthetic */ com.garena.android.vodka.model.VodkaSignalingLoginPayload copy$default(com.garena.android.vodka.model.VodkaSignalingLoginPayload vodkaSignalingLoginPayload, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, int i9, java.lang.String str6, int i10, int i11, long j9, java.lang.String str7, int i12, java.lang.Object obj) {
        if ((i12 & 1) != 0) {
            str = vodkaSignalingLoginPayload.accountId;
        }
        if ((i12 & 2) != 0) {
            str2 = vodkaSignalingLoginPayload.channelId;
        }
        if ((i12 & 4) != 0) {
            str3 = vodkaSignalingLoginPayload.region;
        }
        if ((i12 & 8) != 0) {
            str4 = vodkaSignalingLoginPayload.appKey;
        }
        if ((i12 & 16) != 0) {
            str5 = vodkaSignalingLoginPayload.signalingServerIp;
        }
        if ((i12 & 32) != 0) {
            i9 = vodkaSignalingLoginPayload.signalingServerPort;
        }
        if ((i12 & 64) != 0) {
            str6 = vodkaSignalingLoginPayload.networkType;
        }
        if ((i12 & 128) != 0) {
            i10 = vodkaSignalingLoginPayload.isReconnect;
        }
        if ((i12 & 256) != 0) {
            i11 = vodkaSignalingLoginPayload.retryCount;
        }
        if ((i12 & 512) != 0) {
            j9 = vodkaSignalingLoginPayload.loginTime;
        }
        if ((i12 & 1024) != 0) {
            str7 = vodkaSignalingLoginPayload.loginResult;
        }
        java.lang.String str8 = str7;
        long j10 = j9;
        int i13 = i10;
        int i14 = i11;
        int i15 = i9;
        java.lang.String str9 = str6;
        java.lang.String str10 = str5;
        java.lang.String str11 = str3;
        return vodkaSignalingLoginPayload.copy(str, str2, str11, str4, str10, i15, str9, i13, i14, j10, str8);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
        return this.accountId;
    }

    public final long component10() {
        return this.loginTime;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component11() {
        return this.loginResult;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return this.channelId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3() {
        return this.region;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component4() {
        return this.appKey;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component5() {
        return this.signalingServerIp;
    }

    public final int component6() {
        return this.signalingServerPort;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component7() {
        return this.networkType;
    }

    public final int component8() {
        return this.isReconnect;
    }

    public final int component9() {
        return this.retryCount;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.VodkaSignalingLoginPayload copy(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, @org.jetbrains.annotations.NotNull java.lang.String signalingServerIp, int i9, @org.jetbrains.annotations.NotNull java.lang.String networkType, int i10, int i11, long j9, @org.jetbrains.annotations.NotNull java.lang.String loginResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(signalingServerIp, "signalingServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkType, "networkType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(loginResult, "loginResult");
        return new com.garena.android.vodka.model.VodkaSignalingLoginPayload(accountId, channelId, region, appKey, signalingServerIp, i9, networkType, i10, i11, j9, loginResult);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.VodkaSignalingLoginPayload)) {
            return false;
        }
        com.garena.android.vodka.model.VodkaSignalingLoginPayload vodkaSignalingLoginPayload = (com.garena.android.vodka.model.VodkaSignalingLoginPayload) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.accountId, vodkaSignalingLoginPayload.accountId) && kotlin.jvm.internal.Intrinsics.a(this.channelId, vodkaSignalingLoginPayload.channelId) && kotlin.jvm.internal.Intrinsics.a(this.region, vodkaSignalingLoginPayload.region) && kotlin.jvm.internal.Intrinsics.a(this.appKey, vodkaSignalingLoginPayload.appKey) && kotlin.jvm.internal.Intrinsics.a(this.signalingServerIp, vodkaSignalingLoginPayload.signalingServerIp) && this.signalingServerPort == vodkaSignalingLoginPayload.signalingServerPort && kotlin.jvm.internal.Intrinsics.a(this.networkType, vodkaSignalingLoginPayload.networkType) && this.isReconnect == vodkaSignalingLoginPayload.isReconnect && this.retryCount == vodkaSignalingLoginPayload.retryCount && this.loginTime == vodkaSignalingLoginPayload.loginTime && kotlin.jvm.internal.Intrinsics.a(this.loginResult, vodkaSignalingLoginPayload.loginResult);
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
    public final java.lang.String getChannelId() {
        return this.channelId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getLoginResult() {
        return this.loginResult;
    }

    public final long getLoginTime() {
        return this.loginTime;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getNetworkType() {
        return this.networkType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRegion() {
        return this.region;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getSignalingServerIp() {
        return this.signalingServerIp;
    }

    public final int getSignalingServerPort() {
        return this.signalingServerPort;
    }

    public int hashCode() {
        return (((((((((((((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.signalingServerIp.hashCode()) * 31) + this.signalingServerPort) * 31) + this.networkType.hashCode()) * 31) + this.isReconnect) * 31) + this.retryCount) * 31) + Y0.u.a(this.loginTime)) * 31) + this.loginResult.hashCode();
    }

    public final int isReconnect() {
        return this.isReconnect;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VodkaSignalingLoginPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", signalingServerIp=" + this.signalingServerIp + ", signalingServerPort=" + this.signalingServerPort + ", networkType=" + this.networkType + ", isReconnect=" + this.isReconnect + ", retryCount=" + this.retryCount + ", loginTime=" + this.loginTime + ", loginResult=" + this.loginResult + ")";
    }
}
