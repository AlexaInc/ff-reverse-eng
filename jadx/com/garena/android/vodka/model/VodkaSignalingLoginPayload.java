package com.garena.android.vodka.model;

import Y0.u;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaSignalingLoginPayload {

    @SerializedName("account_id")
    @NotNull
    private final String accountId;

    @SerializedName("app_key")
    @NotNull
    private final String appKey;

    @SerializedName("channel_id")
    @NotNull
    private final String channelId;

    @SerializedName("is_reconnect")
    private final int isReconnect;

    @SerializedName("login_result")
    @NotNull
    private final String loginResult;

    @SerializedName("login_time")
    private final long loginTime;

    @SerializedName("network_typ")
    @NotNull
    private final String networkType;

    @SerializedName("region")
    @NotNull
    private final String region;

    @SerializedName("retry_count")
    private final int retryCount;

    @SerializedName("signaling_server_ip")
    @NotNull
    private final String signalingServerIp;

    @SerializedName("signaling_server_port")
    private final int signalingServerPort;

    public VodkaSignalingLoginPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i5, @NotNull String str6, int i6, int i7, long j5, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "signalingServerIp");
        Intrinsics.checkNotNullParameter(str6, "networkType");
        Intrinsics.checkNotNullParameter(str7, "loginResult");
        this.accountId = str;
        this.channelId = str2;
        this.region = str3;
        this.appKey = str4;
        this.signalingServerIp = str5;
        this.signalingServerPort = i5;
        this.networkType = str6;
        this.isReconnect = i6;
        this.retryCount = i7;
        this.loginTime = j5;
        this.loginResult = str7;
    }

    public static /* synthetic */ VodkaSignalingLoginPayload copy$default(VodkaSignalingLoginPayload vodkaSignalingLoginPayload, String str, String str2, String str3, String str4, String str5, int i5, String str6, int i6, int i7, long j5, String str7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = vodkaSignalingLoginPayload.accountId;
        }
        if ((i8 & 2) != 0) {
            str2 = vodkaSignalingLoginPayload.channelId;
        }
        if ((i8 & 4) != 0) {
            str3 = vodkaSignalingLoginPayload.region;
        }
        if ((i8 & 8) != 0) {
            str4 = vodkaSignalingLoginPayload.appKey;
        }
        if ((i8 & 16) != 0) {
            str5 = vodkaSignalingLoginPayload.signalingServerIp;
        }
        if ((i8 & 32) != 0) {
            i5 = vodkaSignalingLoginPayload.signalingServerPort;
        }
        if ((i8 & 64) != 0) {
            str6 = vodkaSignalingLoginPayload.networkType;
        }
        if ((i8 & 128) != 0) {
            i6 = vodkaSignalingLoginPayload.isReconnect;
        }
        if ((i8 & 256) != 0) {
            i7 = vodkaSignalingLoginPayload.retryCount;
        }
        if ((i8 & 512) != 0) {
            j5 = vodkaSignalingLoginPayload.loginTime;
        }
        if ((i8 & 1024) != 0) {
            str7 = vodkaSignalingLoginPayload.loginResult;
        }
        String str8 = str7;
        long j6 = j5;
        int i9 = i6;
        int i10 = i7;
        int i11 = i5;
        String str9 = str6;
        String str10 = str5;
        String str11 = str3;
        return vodkaSignalingLoginPayload.copy(str, str2, str11, str4, str10, i11, str9, i9, i10, j6, str8);
    }

    @NotNull
    public final String component1() {
        return this.accountId;
    }

    public final long component10() {
        return this.loginTime;
    }

    @NotNull
    public final String component11() {
        return this.loginResult;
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

    @NotNull
    public final String component5() {
        return this.signalingServerIp;
    }

    public final int component6() {
        return this.signalingServerPort;
    }

    @NotNull
    public final String component7() {
        return this.networkType;
    }

    public final int component8() {
        return this.isReconnect;
    }

    public final int component9() {
        return this.retryCount;
    }

    @NotNull
    public final VodkaSignalingLoginPayload copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i5, @NotNull String str6, int i6, int i7, long j5, @NotNull String str7) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "signalingServerIp");
        Intrinsics.checkNotNullParameter(str6, "networkType");
        Intrinsics.checkNotNullParameter(str7, "loginResult");
        return new VodkaSignalingLoginPayload(str, str2, str3, str4, str5, i5, str6, i6, i7, j5, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodkaSignalingLoginPayload)) {
            return false;
        }
        VodkaSignalingLoginPayload vodkaSignalingLoginPayload = (VodkaSignalingLoginPayload) obj;
        return Intrinsics.a(this.accountId, vodkaSignalingLoginPayload.accountId) && Intrinsics.a(this.channelId, vodkaSignalingLoginPayload.channelId) && Intrinsics.a(this.region, vodkaSignalingLoginPayload.region) && Intrinsics.a(this.appKey, vodkaSignalingLoginPayload.appKey) && Intrinsics.a(this.signalingServerIp, vodkaSignalingLoginPayload.signalingServerIp) && this.signalingServerPort == vodkaSignalingLoginPayload.signalingServerPort && Intrinsics.a(this.networkType, vodkaSignalingLoginPayload.networkType) && this.isReconnect == vodkaSignalingLoginPayload.isReconnect && this.retryCount == vodkaSignalingLoginPayload.retryCount && this.loginTime == vodkaSignalingLoginPayload.loginTime && Intrinsics.a(this.loginResult, vodkaSignalingLoginPayload.loginResult);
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

    @NotNull
    public final String getLoginResult() {
        return this.loginResult;
    }

    public final long getLoginTime() {
        return this.loginTime;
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
    public final String getSignalingServerIp() {
        return this.signalingServerIp;
    }

    public final int getSignalingServerPort() {
        return this.signalingServerPort;
    }

    public int hashCode() {
        return (((((((((((((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.signalingServerIp.hashCode()) * 31) + this.signalingServerPort) * 31) + this.networkType.hashCode()) * 31) + this.isReconnect) * 31) + this.retryCount) * 31) + u.a(this.loginTime)) * 31) + this.loginResult.hashCode();
    }

    public final int isReconnect() {
        return this.isReconnect;
    }

    @NotNull
    public String toString() {
        return "VodkaSignalingLoginPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", signalingServerIp=" + this.signalingServerIp + ", signalingServerPort=" + this.signalingServerPort + ", networkType=" + this.networkType + ", isReconnect=" + this.isReconnect + ", retryCount=" + this.retryCount + ", loginTime=" + this.loginTime + ", loginResult=" + this.loginResult + ")";
    }
}
