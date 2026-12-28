package com.garena.android.vodka.model;

import Y0.u;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaVoiceConnectPayload {

    @SerializedName("account_id")
    @NotNull
    private final String accountId;

    @SerializedName("app_key")
    @NotNull
    private final String appKey;

    @SerializedName("channel_id")
    @NotNull
    private final String channelId;

    @SerializedName("connect_result")
    private final int connectResult;

    @SerializedName("connect_time")
    private final long connectTime;

    @SerializedName("is_reconnect")
    private final int isReconnect;

    @SerializedName("join_result")
    private final int joinResult;

    @SerializedName("network_typ")
    @NotNull
    private final String networkType;

    @SerializedName("region")
    @NotNull
    private final String region;

    @SerializedName("retry_count")
    private final int retryCount;

    @SerializedName("voice_server_ip")
    @NotNull
    private final String voiceServerIp;

    @SerializedName("voice_server_port")
    private final int voiceServerPort;

    public VodkaVoiceConnectPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i5, @NotNull String str5, int i6, @NotNull String str6, int i7, int i8, long j5, int i9) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "voiceServerIp");
        Intrinsics.checkNotNullParameter(str6, "networkType");
        this.accountId = str;
        this.channelId = str2;
        this.region = str3;
        this.appKey = str4;
        this.joinResult = i5;
        this.voiceServerIp = str5;
        this.voiceServerPort = i6;
        this.networkType = str6;
        this.isReconnect = i7;
        this.retryCount = i8;
        this.connectTime = j5;
        this.connectResult = i9;
    }

    public static /* synthetic */ VodkaVoiceConnectPayload copy$default(VodkaVoiceConnectPayload vodkaVoiceConnectPayload, String str, String str2, String str3, String str4, int i5, String str5, int i6, String str6, int i7, int i8, long j5, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = vodkaVoiceConnectPayload.accountId;
        }
        return vodkaVoiceConnectPayload.copy(str, (i10 & 2) != 0 ? vodkaVoiceConnectPayload.channelId : str2, (i10 & 4) != 0 ? vodkaVoiceConnectPayload.region : str3, (i10 & 8) != 0 ? vodkaVoiceConnectPayload.appKey : str4, (i10 & 16) != 0 ? vodkaVoiceConnectPayload.joinResult : i5, (i10 & 32) != 0 ? vodkaVoiceConnectPayload.voiceServerIp : str5, (i10 & 64) != 0 ? vodkaVoiceConnectPayload.voiceServerPort : i6, (i10 & 128) != 0 ? vodkaVoiceConnectPayload.networkType : str6, (i10 & 256) != 0 ? vodkaVoiceConnectPayload.isReconnect : i7, (i10 & 512) != 0 ? vodkaVoiceConnectPayload.retryCount : i8, (i10 & 1024) != 0 ? vodkaVoiceConnectPayload.connectTime : j5, (i10 & 2048) != 0 ? vodkaVoiceConnectPayload.connectResult : i9);
    }

    @NotNull
    public final String component1() {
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

    @NotNull
    public final String component2() {
        return this.channelId;
    }

    @NotNull
    public final String component3() {
        return this.region;
    }

    @NotNull
    public final String component4() {
        return this.appKey;
    }

    public final int component5() {
        return this.joinResult;
    }

    @NotNull
    public final String component6() {
        return this.voiceServerIp;
    }

    public final int component7() {
        return this.voiceServerPort;
    }

    @NotNull
    public final String component8() {
        return this.networkType;
    }

    public final int component9() {
        return this.isReconnect;
    }

    @NotNull
    public final VodkaVoiceConnectPayload copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i5, @NotNull String str5, int i6, @NotNull String str6, int i7, int i8, long j5, int i9) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "voiceServerIp");
        Intrinsics.checkNotNullParameter(str6, "networkType");
        return new VodkaVoiceConnectPayload(str, str2, str3, str4, i5, str5, i6, str6, i7, i8, j5, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodkaVoiceConnectPayload)) {
            return false;
        }
        VodkaVoiceConnectPayload vodkaVoiceConnectPayload = (VodkaVoiceConnectPayload) obj;
        return Intrinsics.a(this.accountId, vodkaVoiceConnectPayload.accountId) && Intrinsics.a(this.channelId, vodkaVoiceConnectPayload.channelId) && Intrinsics.a(this.region, vodkaVoiceConnectPayload.region) && Intrinsics.a(this.appKey, vodkaVoiceConnectPayload.appKey) && this.joinResult == vodkaVoiceConnectPayload.joinResult && Intrinsics.a(this.voiceServerIp, vodkaVoiceConnectPayload.voiceServerIp) && this.voiceServerPort == vodkaVoiceConnectPayload.voiceServerPort && Intrinsics.a(this.networkType, vodkaVoiceConnectPayload.networkType) && this.isReconnect == vodkaVoiceConnectPayload.isReconnect && this.retryCount == vodkaVoiceConnectPayload.retryCount && this.connectTime == vodkaVoiceConnectPayload.connectTime && this.connectResult == vodkaVoiceConnectPayload.connectResult;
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
    public final String getChannelId() {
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

    @NotNull
    public final String getNetworkType() {
        return this.networkType;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    @NotNull
    public final String getVoiceServerIp() {
        return this.voiceServerIp;
    }

    public final int getVoiceServerPort() {
        return this.voiceServerPort;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.joinResult) * 31) + this.voiceServerIp.hashCode()) * 31) + this.voiceServerPort) * 31) + this.networkType.hashCode()) * 31) + this.isReconnect) * 31) + this.retryCount) * 31) + u.a(this.connectTime)) * 31) + this.connectResult;
    }

    public final int isReconnect() {
        return this.isReconnect;
    }

    @NotNull
    public String toString() {
        return "VodkaVoiceConnectPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", joinResult=" + this.joinResult + ", voiceServerIp=" + this.voiceServerIp + ", voiceServerPort=" + this.voiceServerPort + ", networkType=" + this.networkType + ", isReconnect=" + this.isReconnect + ", retryCount=" + this.retryCount + ", connectTime=" + this.connectTime + ", connectResult=" + this.connectResult + ")";
    }
}
