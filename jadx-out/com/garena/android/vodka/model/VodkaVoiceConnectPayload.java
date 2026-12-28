package com.garena.android.vodka.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaVoiceConnectPayload {

    @com.google.gson.annotations.SerializedName("account_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String accountId;

    @com.google.gson.annotations.SerializedName("app_key")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String appKey;

    @com.google.gson.annotations.SerializedName("channel_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String channelId;

    @com.google.gson.annotations.SerializedName("connect_result")
    private final int connectResult;

    @com.google.gson.annotations.SerializedName("connect_time")
    private final long connectTime;

    @com.google.gson.annotations.SerializedName("is_reconnect")
    private final int isReconnect;

    @com.google.gson.annotations.SerializedName("join_result")
    private final int joinResult;

    @com.google.gson.annotations.SerializedName("network_typ")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String networkType;

    @com.google.gson.annotations.SerializedName("region")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String region;

    @com.google.gson.annotations.SerializedName("retry_count")
    private final int retryCount;

    @com.google.gson.annotations.SerializedName("voice_server_ip")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String voiceServerIp;

    @com.google.gson.annotations.SerializedName("voice_server_port")
    private final int voiceServerPort;

    public VodkaVoiceConnectPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, int i9, @org.jetbrains.annotations.NotNull java.lang.String voiceServerIp, int i10, @org.jetbrains.annotations.NotNull java.lang.String networkType, int i11, int i12, long j9, int i13) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(voiceServerIp, "voiceServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.accountId = accountId;
        this.channelId = channelId;
        this.region = region;
        this.appKey = appKey;
        this.joinResult = i9;
        this.voiceServerIp = voiceServerIp;
        this.voiceServerPort = i10;
        this.networkType = networkType;
        this.isReconnect = i11;
        this.retryCount = i12;
        this.connectTime = j9;
        this.connectResult = i13;
    }

    public static /* synthetic */ com.garena.android.vodka.model.VodkaVoiceConnectPayload copy$default(com.garena.android.vodka.model.VodkaVoiceConnectPayload vodkaVoiceConnectPayload, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i9, java.lang.String str5, int i10, java.lang.String str6, int i11, int i12, long j9, int i13, int i14, java.lang.Object obj) {
        if ((i14 & 1) != 0) {
            str = vodkaVoiceConnectPayload.accountId;
        }
        return vodkaVoiceConnectPayload.copy(str, (i14 & 2) != 0 ? vodkaVoiceConnectPayload.channelId : str2, (i14 & 4) != 0 ? vodkaVoiceConnectPayload.region : str3, (i14 & 8) != 0 ? vodkaVoiceConnectPayload.appKey : str4, (i14 & 16) != 0 ? vodkaVoiceConnectPayload.joinResult : i9, (i14 & 32) != 0 ? vodkaVoiceConnectPayload.voiceServerIp : str5, (i14 & 64) != 0 ? vodkaVoiceConnectPayload.voiceServerPort : i10, (i14 & 128) != 0 ? vodkaVoiceConnectPayload.networkType : str6, (i14 & 256) != 0 ? vodkaVoiceConnectPayload.isReconnect : i11, (i14 & 512) != 0 ? vodkaVoiceConnectPayload.retryCount : i12, (i14 & 1024) != 0 ? vodkaVoiceConnectPayload.connectTime : j9, (i14 & 2048) != 0 ? vodkaVoiceConnectPayload.connectResult : i13);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
        return this.accountId;
    }

    public final int component10() {
        return this.retryCount;
    }

    public final long component11() {
        return this.connectTime;
    }

    public final int component12() {
        return this.connectResult;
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

    public final int component5() {
        return this.joinResult;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component6() {
        return this.voiceServerIp;
    }

    public final int component7() {
        return this.voiceServerPort;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component8() {
        return this.networkType;
    }

    public final int component9() {
        return this.isReconnect;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.VodkaVoiceConnectPayload copy(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, int i9, @org.jetbrains.annotations.NotNull java.lang.String voiceServerIp, int i10, @org.jetbrains.annotations.NotNull java.lang.String networkType, int i11, int i12, long j9, int i13) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(voiceServerIp, "voiceServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkType, "networkType");
        return new com.garena.android.vodka.model.VodkaVoiceConnectPayload(accountId, channelId, region, appKey, i9, voiceServerIp, i10, networkType, i11, i12, j9, i13);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.VodkaVoiceConnectPayload)) {
            return false;
        }
        com.garena.android.vodka.model.VodkaVoiceConnectPayload vodkaVoiceConnectPayload = (com.garena.android.vodka.model.VodkaVoiceConnectPayload) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.accountId, vodkaVoiceConnectPayload.accountId) && kotlin.jvm.internal.Intrinsics.a(this.channelId, vodkaVoiceConnectPayload.channelId) && kotlin.jvm.internal.Intrinsics.a(this.region, vodkaVoiceConnectPayload.region) && kotlin.jvm.internal.Intrinsics.a(this.appKey, vodkaVoiceConnectPayload.appKey) && this.joinResult == vodkaVoiceConnectPayload.joinResult && kotlin.jvm.internal.Intrinsics.a(this.voiceServerIp, vodkaVoiceConnectPayload.voiceServerIp) && this.voiceServerPort == vodkaVoiceConnectPayload.voiceServerPort && kotlin.jvm.internal.Intrinsics.a(this.networkType, vodkaVoiceConnectPayload.networkType) && this.isReconnect == vodkaVoiceConnectPayload.isReconnect && this.retryCount == vodkaVoiceConnectPayload.retryCount && this.connectTime == vodkaVoiceConnectPayload.connectTime && this.connectResult == vodkaVoiceConnectPayload.connectResult;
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

    public final int getConnectResult() {
        return this.connectResult;
    }

    public final long getConnectTime() {
        return this.connectTime;
    }

    public final int getJoinResult() {
        return this.joinResult;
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
    public final java.lang.String getVoiceServerIp() {
        return this.voiceServerIp;
    }

    public final int getVoiceServerPort() {
        return this.voiceServerPort;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.joinResult) * 31) + this.voiceServerIp.hashCode()) * 31) + this.voiceServerPort) * 31) + this.networkType.hashCode()) * 31) + this.isReconnect) * 31) + this.retryCount) * 31) + Y0.u.a(this.connectTime)) * 31) + this.connectResult;
    }

    public final int isReconnect() {
        return this.isReconnect;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VodkaVoiceConnectPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", joinResult=" + this.joinResult + ", voiceServerIp=" + this.voiceServerIp + ", voiceServerPort=" + this.voiceServerPort + ", networkType=" + this.networkType + ", isReconnect=" + this.isReconnect + ", retryCount=" + this.retryCount + ", connectTime=" + this.connectTime + ", connectResult=" + this.connectResult + ")";
    }
}
