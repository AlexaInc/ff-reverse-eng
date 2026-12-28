package com.garena.android.vodka.model;

import Y0.u;
import com.appff.haptic.base.Utils;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaVoiceQualityPayload {

    @SerializedName("account_id")
    @NotNull
    private final String accountId;

    @SerializedName("app_key")
    @NotNull
    private final String appKey;

    @SerializedName("audio_route")
    @NotNull
    private final String audioRoute;

    @SerializedName("audio_route_detail")
    @NotNull
    private final String audioRouteDetail;

    @SerializedName("bb_delay")
    private final double bbDelay;

    @SerializedName("channel_id")
    @NotNull
    private final String channelId;

    @SerializedName("current_round_trip_time")
    private final double currentRoundTripTime;

    @SerializedName("jitter")
    private final double jitter;

    @SerializedName("jitter_buffer_delay")
    private final double jitterBufferDelay;

    @SerializedName("network_typ")
    @NotNull
    private final String networkType;

    @SerializedName("packet_loss_rate")
    private final float packetLossRate;

    @SerializedName("ping")
    private final double ping;

    @SerializedName("region")
    @NotNull
    private final String region;

    @SerializedName("rtp_packet_resent")
    private final long rtpPacketResent;

    @SerializedName("rtp_packet_sent")
    private final long rtpPacketSent;

    @SerializedName("total_packet_send_delay")
    private final double totalPacketSendDelay;

    @SerializedName("total_playout_delay")
    private final double totalPlayoutDelay;

    @SerializedName("total_round_trip_time")
    private final double totalRoundTripTime;

    @SerializedName("voice_server_ip")
    @NotNull
    private final String voiceServerIp;

    @SerializedName("voice_server_port")
    private final int voiceServerPort;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodkaVoiceQualityPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j5, long j6, float f5, @NotNull String str5, int i5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12) {
        this(str, str2, str3, str4, j5, j6, f5, str5, i5, d5, d6, d7, d8, d9, d10, d11, d12, null, null, null, 917504, null);
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "voiceServerIp");
    }

    public static /* synthetic */ VodkaVoiceQualityPayload copy$default(VodkaVoiceQualityPayload vodkaVoiceQualityPayload, String str, String str2, String str3, String str4, long j5, long j6, float f5, String str5, int i5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, String str6, String str7, String str8, int i6, Object obj) {
        String str9;
        double d13;
        double d14;
        double d15;
        double d16;
        double d17;
        double d18;
        double d19;
        String str10;
        String str11;
        String str12;
        long j7;
        long j8;
        float f6;
        String str13;
        int i7;
        double d20;
        String str14;
        String str15 = (i6 & 1) != 0 ? vodkaVoiceQualityPayload.accountId : str;
        String str16 = (i6 & 2) != 0 ? vodkaVoiceQualityPayload.channelId : str2;
        String str17 = (i6 & 4) != 0 ? vodkaVoiceQualityPayload.region : str3;
        String str18 = (i6 & 8) != 0 ? vodkaVoiceQualityPayload.appKey : str4;
        long j9 = (i6 & 16) != 0 ? vodkaVoiceQualityPayload.rtpPacketResent : j5;
        long j10 = (i6 & 32) != 0 ? vodkaVoiceQualityPayload.rtpPacketSent : j6;
        float f7 = (i6 & 64) != 0 ? vodkaVoiceQualityPayload.packetLossRate : f5;
        String str19 = (i6 & 128) != 0 ? vodkaVoiceQualityPayload.voiceServerIp : str5;
        int i8 = (i6 & 256) != 0 ? vodkaVoiceQualityPayload.voiceServerPort : i5;
        double d21 = (i6 & 512) != 0 ? vodkaVoiceQualityPayload.totalPacketSendDelay : d5;
        String str20 = str15;
        String str21 = str16;
        double d22 = (i6 & 1024) != 0 ? vodkaVoiceQualityPayload.jitter : d6;
        double d23 = (i6 & 2048) != 0 ? vodkaVoiceQualityPayload.totalPlayoutDelay : d7;
        double d24 = (i6 & Utils.CONTINUOUS_EVENT) != 0 ? vodkaVoiceQualityPayload.jitterBufferDelay : d8;
        double d25 = (i6 & 8192) != 0 ? vodkaVoiceQualityPayload.currentRoundTripTime : d9;
        double d26 = (i6 & 16384) != 0 ? vodkaVoiceQualityPayload.totalRoundTripTime : d10;
        double d27 = (i6 & 32768) != 0 ? vodkaVoiceQualityPayload.bbDelay : d11;
        double d28 = (i6 & 65536) != 0 ? vodkaVoiceQualityPayload.ping : d12;
        String str22 = (i6 & 131072) != 0 ? vodkaVoiceQualityPayload.audioRoute : str6;
        String str23 = (i6 & 262144) != 0 ? vodkaVoiceQualityPayload.audioRouteDetail : str7;
        if ((i6 & 524288) != 0) {
            d13 = d28;
            str9 = vodkaVoiceQualityPayload.networkType;
            d15 = d23;
            d16 = d24;
            d17 = d25;
            d18 = d26;
            d19 = d27;
            str10 = str22;
            str12 = str18;
            j7 = j9;
            j8 = j10;
            f6 = f7;
            str13 = str19;
            i7 = i8;
            d20 = d21;
            str14 = str23;
            d14 = d22;
            str11 = str17;
        } else {
            str9 = str8;
            d13 = d28;
            d14 = d22;
            d15 = d23;
            d16 = d24;
            d17 = d25;
            d18 = d26;
            d19 = d27;
            str10 = str22;
            str11 = str17;
            str12 = str18;
            j7 = j9;
            j8 = j10;
            f6 = f7;
            str13 = str19;
            i7 = i8;
            d20 = d21;
            str14 = str23;
        }
        return vodkaVoiceQualityPayload.copy(str20, str21, str11, str12, j7, j8, f6, str13, i7, d20, d14, d15, d16, d17, d18, d19, d13, str10, str14, str9);
    }

    @NotNull
    public final String component1() {
        return this.accountId;
    }

    public final double component10() {
        return this.totalPacketSendDelay;
    }

    public final double component11() {
        return this.jitter;
    }

    public final double component12() {
        return this.totalPlayoutDelay;
    }

    public final double component13() {
        return this.jitterBufferDelay;
    }

    public final double component14() {
        return this.currentRoundTripTime;
    }

    public final double component15() {
        return this.totalRoundTripTime;
    }

    public final double component16() {
        return this.bbDelay;
    }

    public final double component17() {
        return this.ping;
    }

    @NotNull
    public final String component18() {
        return this.audioRoute;
    }

    @NotNull
    public final String component19() {
        return this.audioRouteDetail;
    }

    @NotNull
    public final String component2() {
        return this.channelId;
    }

    @NotNull
    public final String component20() {
        return this.networkType;
    }

    @NotNull
    public final String component3() {
        return this.region;
    }

    @NotNull
    public final String component4() {
        return this.appKey;
    }

    public final long component5() {
        return this.rtpPacketResent;
    }

    public final long component6() {
        return this.rtpPacketSent;
    }

    public final float component7() {
        return this.packetLossRate;
    }

    @NotNull
    public final String component8() {
        return this.voiceServerIp;
    }

    public final int component9() {
        return this.voiceServerPort;
    }

    @NotNull
    public final VodkaVoiceQualityPayload copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j5, long j6, float f5, @NotNull String str5, int i5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "voiceServerIp");
        Intrinsics.checkNotNullParameter(str6, "audioRoute");
        Intrinsics.checkNotNullParameter(str7, "audioRouteDetail");
        Intrinsics.checkNotNullParameter(str8, "networkType");
        return new VodkaVoiceQualityPayload(str, str2, str3, str4, j5, j6, f5, str5, i5, d5, d6, d7, d8, d9, d10, d11, d12, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodkaVoiceQualityPayload)) {
            return false;
        }
        VodkaVoiceQualityPayload vodkaVoiceQualityPayload = (VodkaVoiceQualityPayload) obj;
        return Intrinsics.a(this.accountId, vodkaVoiceQualityPayload.accountId) && Intrinsics.a(this.channelId, vodkaVoiceQualityPayload.channelId) && Intrinsics.a(this.region, vodkaVoiceQualityPayload.region) && Intrinsics.a(this.appKey, vodkaVoiceQualityPayload.appKey) && this.rtpPacketResent == vodkaVoiceQualityPayload.rtpPacketResent && this.rtpPacketSent == vodkaVoiceQualityPayload.rtpPacketSent && Float.compare(this.packetLossRate, vodkaVoiceQualityPayload.packetLossRate) == 0 && Intrinsics.a(this.voiceServerIp, vodkaVoiceQualityPayload.voiceServerIp) && this.voiceServerPort == vodkaVoiceQualityPayload.voiceServerPort && Double.compare(this.totalPacketSendDelay, vodkaVoiceQualityPayload.totalPacketSendDelay) == 0 && Double.compare(this.jitter, vodkaVoiceQualityPayload.jitter) == 0 && Double.compare(this.totalPlayoutDelay, vodkaVoiceQualityPayload.totalPlayoutDelay) == 0 && Double.compare(this.jitterBufferDelay, vodkaVoiceQualityPayload.jitterBufferDelay) == 0 && Double.compare(this.currentRoundTripTime, vodkaVoiceQualityPayload.currentRoundTripTime) == 0 && Double.compare(this.totalRoundTripTime, vodkaVoiceQualityPayload.totalRoundTripTime) == 0 && Double.compare(this.bbDelay, vodkaVoiceQualityPayload.bbDelay) == 0 && Double.compare(this.ping, vodkaVoiceQualityPayload.ping) == 0 && Intrinsics.a(this.audioRoute, vodkaVoiceQualityPayload.audioRoute) && Intrinsics.a(this.audioRouteDetail, vodkaVoiceQualityPayload.audioRouteDetail) && Intrinsics.a(this.networkType, vodkaVoiceQualityPayload.networkType);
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
    public final String getAudioRoute() {
        return this.audioRoute;
    }

    @NotNull
    public final String getAudioRouteDetail() {
        return this.audioRouteDetail;
    }

    public final double getBbDelay() {
        return this.bbDelay;
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    public final double getCurrentRoundTripTime() {
        return this.currentRoundTripTime;
    }

    public final double getJitter() {
        return this.jitter;
    }

    public final double getJitterBufferDelay() {
        return this.jitterBufferDelay;
    }

    @NotNull
    public final String getNetworkType() {
        return this.networkType;
    }

    public final float getPacketLossRate() {
        return this.packetLossRate;
    }

    public final double getPing() {
        return this.ping;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    public final long getRtpPacketResent() {
        return this.rtpPacketResent;
    }

    public final long getRtpPacketSent() {
        return this.rtpPacketSent;
    }

    public final double getTotalPacketSendDelay() {
        return this.totalPacketSendDelay;
    }

    public final double getTotalPlayoutDelay() {
        return this.totalPlayoutDelay;
    }

    public final double getTotalRoundTripTime() {
        return this.totalRoundTripTime;
    }

    @NotNull
    public final String getVoiceServerIp() {
        return this.voiceServerIp;
    }

    public final int getVoiceServerPort() {
        return this.voiceServerPort;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + u.a(this.rtpPacketResent)) * 31) + u.a(this.rtpPacketSent)) * 31) + Float.floatToIntBits(this.packetLossRate)) * 31) + this.voiceServerIp.hashCode()) * 31) + this.voiceServerPort) * 31) + com.appsflyer.a.a(this.totalPacketSendDelay)) * 31) + com.appsflyer.a.a(this.jitter)) * 31) + com.appsflyer.a.a(this.totalPlayoutDelay)) * 31) + com.appsflyer.a.a(this.jitterBufferDelay)) * 31) + com.appsflyer.a.a(this.currentRoundTripTime)) * 31) + com.appsflyer.a.a(this.totalRoundTripTime)) * 31) + com.appsflyer.a.a(this.bbDelay)) * 31) + com.appsflyer.a.a(this.ping)) * 31) + this.audioRoute.hashCode()) * 31) + this.audioRouteDetail.hashCode()) * 31) + this.networkType.hashCode();
    }

    @NotNull
    public String toString() {
        return "VodkaVoiceQualityPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", rtpPacketResent=" + this.rtpPacketResent + ", rtpPacketSent=" + this.rtpPacketSent + ", packetLossRate=" + this.packetLossRate + ", voiceServerIp=" + this.voiceServerIp + ", voiceServerPort=" + this.voiceServerPort + ", totalPacketSendDelay=" + this.totalPacketSendDelay + ", jitter=" + this.jitter + ", totalPlayoutDelay=" + this.totalPlayoutDelay + ", jitterBufferDelay=" + this.jitterBufferDelay + ", currentRoundTripTime=" + this.currentRoundTripTime + ", totalRoundTripTime=" + this.totalRoundTripTime + ", bbDelay=" + this.bbDelay + ", ping=" + this.ping + ", audioRoute=" + this.audioRoute + ", audioRouteDetail=" + this.audioRouteDetail + ", networkType=" + this.networkType + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodkaVoiceQualityPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j5, long j6, float f5, @NotNull String str5, int i5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, @NotNull String str6) {
        this(str, str2, str3, str4, j5, j6, f5, str5, i5, d5, d6, d7, d8, d9, d10, d11, d12, str6, null, null, 786432, null);
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "voiceServerIp");
        Intrinsics.checkNotNullParameter(str6, "audioRoute");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodkaVoiceQualityPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j5, long j6, float f5, @NotNull String str5, int i5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, @NotNull String str6, @NotNull String str7) {
        this(str, str2, str3, str4, j5, j6, f5, str5, i5, d5, d6, d7, d8, d9, d10, d11, d12, str6, str7, null, 524288, null);
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "voiceServerIp");
        Intrinsics.checkNotNullParameter(str6, "audioRoute");
        Intrinsics.checkNotNullParameter(str7, "audioRouteDetail");
    }

    public VodkaVoiceQualityPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j5, long j6, float f5, @NotNull String str5, int i5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, @NotNull String str6, @NotNull String str7, @NotNull String str8) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        Intrinsics.checkNotNullParameter(str5, "voiceServerIp");
        Intrinsics.checkNotNullParameter(str6, "audioRoute");
        Intrinsics.checkNotNullParameter(str7, "audioRouteDetail");
        Intrinsics.checkNotNullParameter(str8, "networkType");
        this.accountId = str;
        this.channelId = str2;
        this.region = str3;
        this.appKey = str4;
        this.rtpPacketResent = j5;
        this.rtpPacketSent = j6;
        this.packetLossRate = f5;
        this.voiceServerIp = str5;
        this.voiceServerPort = i5;
        this.totalPacketSendDelay = d5;
        this.jitter = d6;
        this.totalPlayoutDelay = d7;
        this.jitterBufferDelay = d8;
        this.currentRoundTripTime = d9;
        this.totalRoundTripTime = d10;
        this.bbDelay = d11;
        this.ping = d12;
        this.audioRoute = str6;
        this.audioRouteDetail = str7;
        this.networkType = str8;
    }

    public /* synthetic */ VodkaVoiceQualityPayload(String str, String str2, String str3, String str4, long j5, long j6, float f5, String str5, int i5, double d5, double d6, double d7, double d8, double d9, double d10, double d11, double d12, String str6, String str7, String str8, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j5, j6, f5, str5, i5, d5, d6, d7, d8, d9, d10, d11, d12, (i6 & 131072) != 0 ? "unknown" : str6, (i6 & 262144) != 0 ? "unknown" : str7, (i6 & 524288) != 0 ? "OTHER" : str8);
    }
}
