package com.garena.android.vodka.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaVoiceQualityPayload {

    @com.google.gson.annotations.SerializedName("account_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String accountId;

    @com.google.gson.annotations.SerializedName("app_key")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String appKey;

    @com.google.gson.annotations.SerializedName("audio_route")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String audioRoute;

    @com.google.gson.annotations.SerializedName("audio_route_detail")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String audioRouteDetail;

    @com.google.gson.annotations.SerializedName("bb_delay")
    private final double bbDelay;

    @com.google.gson.annotations.SerializedName("channel_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String channelId;

    @com.google.gson.annotations.SerializedName("current_round_trip_time")
    private final double currentRoundTripTime;

    @com.google.gson.annotations.SerializedName("jitter")
    private final double jitter;

    @com.google.gson.annotations.SerializedName("jitter_buffer_delay")
    private final double jitterBufferDelay;

    @com.google.gson.annotations.SerializedName("network_typ")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String networkType;

    @com.google.gson.annotations.SerializedName("packet_loss_rate")
    private final float packetLossRate;

    @com.google.gson.annotations.SerializedName("ping")
    private final double ping;

    @com.google.gson.annotations.SerializedName("region")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String region;

    @com.google.gson.annotations.SerializedName("rtp_packet_resent")
    private final long rtpPacketResent;

    @com.google.gson.annotations.SerializedName("rtp_packet_sent")
    private final long rtpPacketSent;

    @com.google.gson.annotations.SerializedName("total_packet_send_delay")
    private final double totalPacketSendDelay;

    @com.google.gson.annotations.SerializedName("total_playout_delay")
    private final double totalPlayoutDelay;

    @com.google.gson.annotations.SerializedName("total_round_trip_time")
    private final double totalRoundTripTime;

    @com.google.gson.annotations.SerializedName("voice_server_ip")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String voiceServerIp;

    @com.google.gson.annotations.SerializedName("voice_server_port")
    private final int voiceServerPort;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodkaVoiceQualityPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, long j9, long j10, float f9, @org.jetbrains.annotations.NotNull java.lang.String voiceServerIp, int i9, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this(accountId, channelId, region, appKey, j9, j10, f9, voiceServerIp, i9, d9, d10, d11, d12, d13, d14, d15, d16, null, null, null, 917504, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(voiceServerIp, "voiceServerIp");
    }

    public static /* synthetic */ com.garena.android.vodka.model.VodkaVoiceQualityPayload copy$default(com.garena.android.vodka.model.VodkaVoiceQualityPayload vodkaVoiceQualityPayload, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9, long j10, float f9, java.lang.String str5, int i9, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, java.lang.String str6, java.lang.String str7, java.lang.String str8, int i10, java.lang.Object obj) {
        java.lang.String str9;
        double d17;
        double d18;
        double d19;
        double d20;
        double d21;
        double d22;
        double d23;
        java.lang.String str10;
        java.lang.String str11;
        java.lang.String str12;
        long j11;
        long j12;
        float f10;
        java.lang.String str13;
        int i11;
        double d24;
        java.lang.String str14;
        java.lang.String str15 = (i10 & 1) != 0 ? vodkaVoiceQualityPayload.accountId : str;
        java.lang.String str16 = (i10 & 2) != 0 ? vodkaVoiceQualityPayload.channelId : str2;
        java.lang.String str17 = (i10 & 4) != 0 ? vodkaVoiceQualityPayload.region : str3;
        java.lang.String str18 = (i10 & 8) != 0 ? vodkaVoiceQualityPayload.appKey : str4;
        long j13 = (i10 & 16) != 0 ? vodkaVoiceQualityPayload.rtpPacketResent : j9;
        long j14 = (i10 & 32) != 0 ? vodkaVoiceQualityPayload.rtpPacketSent : j10;
        float f11 = (i10 & 64) != 0 ? vodkaVoiceQualityPayload.packetLossRate : f9;
        java.lang.String str19 = (i10 & 128) != 0 ? vodkaVoiceQualityPayload.voiceServerIp : str5;
        int i12 = (i10 & 256) != 0 ? vodkaVoiceQualityPayload.voiceServerPort : i9;
        double d25 = (i10 & 512) != 0 ? vodkaVoiceQualityPayload.totalPacketSendDelay : d9;
        java.lang.String str20 = str15;
        java.lang.String str21 = str16;
        double d26 = (i10 & 1024) != 0 ? vodkaVoiceQualityPayload.jitter : d10;
        double d27 = (i10 & 2048) != 0 ? vodkaVoiceQualityPayload.totalPlayoutDelay : d11;
        double d28 = (i10 & 4096) != 0 ? vodkaVoiceQualityPayload.jitterBufferDelay : d12;
        double d29 = (i10 & 8192) != 0 ? vodkaVoiceQualityPayload.currentRoundTripTime : d13;
        double d30 = (i10 & 16384) != 0 ? vodkaVoiceQualityPayload.totalRoundTripTime : d14;
        double d31 = (i10 & org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS) != 0 ? vodkaVoiceQualityPayload.bbDelay : d15;
        double d32 = (i10 & 65536) != 0 ? vodkaVoiceQualityPayload.ping : d16;
        java.lang.String str22 = (i10 & 131072) != 0 ? vodkaVoiceQualityPayload.audioRoute : str6;
        java.lang.String str23 = (i10 & 262144) != 0 ? vodkaVoiceQualityPayload.audioRouteDetail : str7;
        if ((i10 & 524288) != 0) {
            d17 = d32;
            str9 = vodkaVoiceQualityPayload.networkType;
            d19 = d27;
            d20 = d28;
            d21 = d29;
            d22 = d30;
            d23 = d31;
            str10 = str22;
            str12 = str18;
            j11 = j13;
            j12 = j14;
            f10 = f11;
            str13 = str19;
            i11 = i12;
            d24 = d25;
            str14 = str23;
            d18 = d26;
            str11 = str17;
        } else {
            str9 = str8;
            d17 = d32;
            d18 = d26;
            d19 = d27;
            d20 = d28;
            d21 = d29;
            d22 = d30;
            d23 = d31;
            str10 = str22;
            str11 = str17;
            str12 = str18;
            j11 = j13;
            j12 = j14;
            f10 = f11;
            str13 = str19;
            i11 = i12;
            d24 = d25;
            str14 = str23;
        }
        return vodkaVoiceQualityPayload.copy(str20, str21, str11, str12, j11, j12, f10, str13, i11, d24, d18, d19, d20, d21, d22, d23, d17, str10, str14, str9);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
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

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component18() {
        return this.audioRoute;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component19() {
        return this.audioRouteDetail;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return this.channelId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component20() {
        return this.networkType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component3() {
        return this.region;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component4() {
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

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component8() {
        return this.voiceServerIp;
    }

    public final int component9() {
        return this.voiceServerPort;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.VodkaVoiceQualityPayload copy(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, long j9, long j10, float f9, @org.jetbrains.annotations.NotNull java.lang.String voiceServerIp, int i9, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, @org.jetbrains.annotations.NotNull java.lang.String audioRoute, @org.jetbrains.annotations.NotNull java.lang.String audioRouteDetail, @org.jetbrains.annotations.NotNull java.lang.String networkType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(voiceServerIp, "voiceServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioRoute, "audioRoute");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioRouteDetail, "audioRouteDetail");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkType, "networkType");
        return new com.garena.android.vodka.model.VodkaVoiceQualityPayload(accountId, channelId, region, appKey, j9, j10, f9, voiceServerIp, i9, d9, d10, d11, d12, d13, d14, d15, d16, audioRoute, audioRouteDetail, networkType);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.VodkaVoiceQualityPayload)) {
            return false;
        }
        com.garena.android.vodka.model.VodkaVoiceQualityPayload vodkaVoiceQualityPayload = (com.garena.android.vodka.model.VodkaVoiceQualityPayload) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.accountId, vodkaVoiceQualityPayload.accountId) && kotlin.jvm.internal.Intrinsics.a(this.channelId, vodkaVoiceQualityPayload.channelId) && kotlin.jvm.internal.Intrinsics.a(this.region, vodkaVoiceQualityPayload.region) && kotlin.jvm.internal.Intrinsics.a(this.appKey, vodkaVoiceQualityPayload.appKey) && this.rtpPacketResent == vodkaVoiceQualityPayload.rtpPacketResent && this.rtpPacketSent == vodkaVoiceQualityPayload.rtpPacketSent && java.lang.Float.compare(this.packetLossRate, vodkaVoiceQualityPayload.packetLossRate) == 0 && kotlin.jvm.internal.Intrinsics.a(this.voiceServerIp, vodkaVoiceQualityPayload.voiceServerIp) && this.voiceServerPort == vodkaVoiceQualityPayload.voiceServerPort && java.lang.Double.compare(this.totalPacketSendDelay, vodkaVoiceQualityPayload.totalPacketSendDelay) == 0 && java.lang.Double.compare(this.jitter, vodkaVoiceQualityPayload.jitter) == 0 && java.lang.Double.compare(this.totalPlayoutDelay, vodkaVoiceQualityPayload.totalPlayoutDelay) == 0 && java.lang.Double.compare(this.jitterBufferDelay, vodkaVoiceQualityPayload.jitterBufferDelay) == 0 && java.lang.Double.compare(this.currentRoundTripTime, vodkaVoiceQualityPayload.currentRoundTripTime) == 0 && java.lang.Double.compare(this.totalRoundTripTime, vodkaVoiceQualityPayload.totalRoundTripTime) == 0 && java.lang.Double.compare(this.bbDelay, vodkaVoiceQualityPayload.bbDelay) == 0 && java.lang.Double.compare(this.ping, vodkaVoiceQualityPayload.ping) == 0 && kotlin.jvm.internal.Intrinsics.a(this.audioRoute, vodkaVoiceQualityPayload.audioRoute) && kotlin.jvm.internal.Intrinsics.a(this.audioRouteDetail, vodkaVoiceQualityPayload.audioRouteDetail) && kotlin.jvm.internal.Intrinsics.a(this.networkType, vodkaVoiceQualityPayload.networkType);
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
    public final java.lang.String getAudioRoute() {
        return this.audioRoute;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAudioRouteDetail() {
        return this.audioRouteDetail;
    }

    public final double getBbDelay() {
        return this.bbDelay;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getChannelId() {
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

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getNetworkType() {
        return this.networkType;
    }

    public final float getPacketLossRate() {
        return this.packetLossRate;
    }

    public final double getPing() {
        return this.ping;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRegion() {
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

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getVoiceServerIp() {
        return this.voiceServerIp;
    }

    public final int getVoiceServerPort() {
        return this.voiceServerPort;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + Y0.u.a(this.rtpPacketResent)) * 31) + Y0.u.a(this.rtpPacketSent)) * 31) + java.lang.Float.floatToIntBits(this.packetLossRate)) * 31) + this.voiceServerIp.hashCode()) * 31) + this.voiceServerPort) * 31) + com.appsflyer.a.a(this.totalPacketSendDelay)) * 31) + com.appsflyer.a.a(this.jitter)) * 31) + com.appsflyer.a.a(this.totalPlayoutDelay)) * 31) + com.appsflyer.a.a(this.jitterBufferDelay)) * 31) + com.appsflyer.a.a(this.currentRoundTripTime)) * 31) + com.appsflyer.a.a(this.totalRoundTripTime)) * 31) + com.appsflyer.a.a(this.bbDelay)) * 31) + com.appsflyer.a.a(this.ping)) * 31) + this.audioRoute.hashCode()) * 31) + this.audioRouteDetail.hashCode()) * 31) + this.networkType.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VodkaVoiceQualityPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", rtpPacketResent=" + this.rtpPacketResent + ", rtpPacketSent=" + this.rtpPacketSent + ", packetLossRate=" + this.packetLossRate + ", voiceServerIp=" + this.voiceServerIp + ", voiceServerPort=" + this.voiceServerPort + ", totalPacketSendDelay=" + this.totalPacketSendDelay + ", jitter=" + this.jitter + ", totalPlayoutDelay=" + this.totalPlayoutDelay + ", jitterBufferDelay=" + this.jitterBufferDelay + ", currentRoundTripTime=" + this.currentRoundTripTime + ", totalRoundTripTime=" + this.totalRoundTripTime + ", bbDelay=" + this.bbDelay + ", ping=" + this.ping + ", audioRoute=" + this.audioRoute + ", audioRouteDetail=" + this.audioRouteDetail + ", networkType=" + this.networkType + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodkaVoiceQualityPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, long j9, long j10, float f9, @org.jetbrains.annotations.NotNull java.lang.String voiceServerIp, int i9, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, @org.jetbrains.annotations.NotNull java.lang.String audioRoute) {
        this(accountId, channelId, region, appKey, j9, j10, f9, voiceServerIp, i9, d9, d10, d11, d12, d13, d14, d15, d16, audioRoute, null, null, 786432, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(voiceServerIp, "voiceServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioRoute, "audioRoute");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VodkaVoiceQualityPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, long j9, long j10, float f9, @org.jetbrains.annotations.NotNull java.lang.String voiceServerIp, int i9, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, @org.jetbrains.annotations.NotNull java.lang.String audioRoute, @org.jetbrains.annotations.NotNull java.lang.String audioRouteDetail) {
        this(accountId, channelId, region, appKey, j9, j10, f9, voiceServerIp, i9, d9, d10, d11, d12, d13, d14, d15, d16, audioRoute, audioRouteDetail, null, 524288, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(voiceServerIp, "voiceServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioRoute, "audioRoute");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioRouteDetail, "audioRouteDetail");
    }

    public VodkaVoiceQualityPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, long j9, long j10, float f9, @org.jetbrains.annotations.NotNull java.lang.String voiceServerIp, int i9, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, @org.jetbrains.annotations.NotNull java.lang.String audioRoute, @org.jetbrains.annotations.NotNull java.lang.String audioRouteDetail, @org.jetbrains.annotations.NotNull java.lang.String networkType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(voiceServerIp, "voiceServerIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioRoute, "audioRoute");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioRouteDetail, "audioRouteDetail");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.accountId = accountId;
        this.channelId = channelId;
        this.region = region;
        this.appKey = appKey;
        this.rtpPacketResent = j9;
        this.rtpPacketSent = j10;
        this.packetLossRate = f9;
        this.voiceServerIp = voiceServerIp;
        this.voiceServerPort = i9;
        this.totalPacketSendDelay = d9;
        this.jitter = d10;
        this.totalPlayoutDelay = d11;
        this.jitterBufferDelay = d12;
        this.currentRoundTripTime = d13;
        this.totalRoundTripTime = d14;
        this.bbDelay = d15;
        this.ping = d16;
        this.audioRoute = audioRoute;
        this.audioRouteDetail = audioRouteDetail;
        this.networkType = networkType;
    }

    public /* synthetic */ VodkaVoiceQualityPayload(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9, long j10, float f9, java.lang.String str5, int i9, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, java.lang.String str6, java.lang.String str7, java.lang.String str8, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j9, j10, f9, str5, i9, d9, d10, d11, d12, d13, d14, d15, d16, (i10 & 131072) != 0 ? "unknown" : str6, (i10 & 262144) != 0 ? "unknown" : str7, (i10 & 524288) != 0 ? "OTHER" : str8);
    }
}
