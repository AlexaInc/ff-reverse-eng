package com.garena.android.vodka.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaJoinPayload {

    @com.google.gson.annotations.SerializedName("account_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String accountId;

    @com.google.gson.annotations.SerializedName("app_key")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String appKey;

    @com.google.gson.annotations.SerializedName("channel_id")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String channelId;

    @com.google.gson.annotations.SerializedName("join_ready_time_ms")
    private final long joinReadyTimeMs;

    @com.google.gson.annotations.SerializedName("join_result")
    private final int joinResult;

    @com.google.gson.annotations.SerializedName("region")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String region;

    public VodkaJoinPayload(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, int i9, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        this.accountId = accountId;
        this.channelId = channelId;
        this.region = region;
        this.appKey = appKey;
        this.joinResult = i9;
        this.joinReadyTimeMs = j9;
    }

    public static /* synthetic */ com.garena.android.vodka.model.VodkaJoinPayload copy$default(com.garena.android.vodka.model.VodkaJoinPayload vodkaJoinPayload, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i9, long j9, int i10, java.lang.Object obj) {
        if ((i10 & 1) != 0) {
            str = vodkaJoinPayload.accountId;
        }
        if ((i10 & 2) != 0) {
            str2 = vodkaJoinPayload.channelId;
        }
        if ((i10 & 4) != 0) {
            str3 = vodkaJoinPayload.region;
        }
        if ((i10 & 8) != 0) {
            str4 = vodkaJoinPayload.appKey;
        }
        if ((i10 & 16) != 0) {
            i9 = vodkaJoinPayload.joinResult;
        }
        if ((i10 & 32) != 0) {
            j9 = vodkaJoinPayload.joinReadyTimeMs;
        }
        long j10 = j9;
        int i11 = i9;
        java.lang.String str5 = str3;
        return vodkaJoinPayload.copy(str, str2, str5, str4, i11, j10);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component1() {
        return this.accountId;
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

    public final long component6() {
        return this.joinReadyTimeMs;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.VodkaJoinPayload copy(@org.jetbrains.annotations.NotNull java.lang.String accountId, @org.jetbrains.annotations.NotNull java.lang.String channelId, @org.jetbrains.annotations.NotNull java.lang.String region, @org.jetbrains.annotations.NotNull java.lang.String appKey, int i9, long j9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(accountId, "accountId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(channelId, "channelId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        return new com.garena.android.vodka.model.VodkaJoinPayload(accountId, channelId, region, appKey, i9, j9);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.VodkaJoinPayload)) {
            return false;
        }
        com.garena.android.vodka.model.VodkaJoinPayload vodkaJoinPayload = (com.garena.android.vodka.model.VodkaJoinPayload) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.accountId, vodkaJoinPayload.accountId) && kotlin.jvm.internal.Intrinsics.a(this.channelId, vodkaJoinPayload.channelId) && kotlin.jvm.internal.Intrinsics.a(this.region, vodkaJoinPayload.region) && kotlin.jvm.internal.Intrinsics.a(this.appKey, vodkaJoinPayload.appKey) && this.joinResult == vodkaJoinPayload.joinResult && this.joinReadyTimeMs == vodkaJoinPayload.joinReadyTimeMs;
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

    public final long getJoinReadyTimeMs() {
        return this.joinReadyTimeMs;
    }

    public final int getJoinResult() {
        return this.joinResult;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return (((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.joinResult) * 31) + Y0.u.a(this.joinReadyTimeMs);
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VodkaJoinPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", joinResult=" + this.joinResult + ", joinReadyTimeMs=" + this.joinReadyTimeMs + ")";
    }

    public /* synthetic */ VodkaJoinPayload(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i9, long j9, int i10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i9, (i10 & 32) != 0 ? 0L : j9);
    }
}
