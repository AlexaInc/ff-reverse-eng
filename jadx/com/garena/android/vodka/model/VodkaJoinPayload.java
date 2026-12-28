package com.garena.android.vodka.model;

import Y0.u;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaJoinPayload {

    @SerializedName("account_id")
    @NotNull
    private final String accountId;

    @SerializedName("app_key")
    @NotNull
    private final String appKey;

    @SerializedName("channel_id")
    @NotNull
    private final String channelId;

    @SerializedName("join_ready_time_ms")
    private final long joinReadyTimeMs;

    @SerializedName("join_result")
    private final int joinResult;

    @SerializedName("region")
    @NotNull
    private final String region;

    public VodkaJoinPayload(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i5, long j5) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        this.accountId = str;
        this.channelId = str2;
        this.region = str3;
        this.appKey = str4;
        this.joinResult = i5;
        this.joinReadyTimeMs = j5;
    }

    public static /* synthetic */ VodkaJoinPayload copy$default(VodkaJoinPayload vodkaJoinPayload, String str, String str2, String str3, String str4, int i5, long j5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = vodkaJoinPayload.accountId;
        }
        if ((i6 & 2) != 0) {
            str2 = vodkaJoinPayload.channelId;
        }
        if ((i6 & 4) != 0) {
            str3 = vodkaJoinPayload.region;
        }
        if ((i6 & 8) != 0) {
            str4 = vodkaJoinPayload.appKey;
        }
        if ((i6 & 16) != 0) {
            i5 = vodkaJoinPayload.joinResult;
        }
        if ((i6 & 32) != 0) {
            j5 = vodkaJoinPayload.joinReadyTimeMs;
        }
        long j6 = j5;
        int i7 = i5;
        String str5 = str3;
        return vodkaJoinPayload.copy(str, str2, str5, str4, i7, j6);
    }

    @NotNull
    public final String component1() {
        return this.accountId;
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

    public final long component6() {
        return this.joinReadyTimeMs;
    }

    @NotNull
    public final VodkaJoinPayload copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i5, long j5) {
        Intrinsics.checkNotNullParameter(str, "accountId");
        Intrinsics.checkNotNullParameter(str2, "channelId");
        Intrinsics.checkNotNullParameter(str3, "region");
        Intrinsics.checkNotNullParameter(str4, "appKey");
        return new VodkaJoinPayload(str, str2, str3, str4, i5, j5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodkaJoinPayload)) {
            return false;
        }
        VodkaJoinPayload vodkaJoinPayload = (VodkaJoinPayload) obj;
        return Intrinsics.a(this.accountId, vodkaJoinPayload.accountId) && Intrinsics.a(this.channelId, vodkaJoinPayload.channelId) && Intrinsics.a(this.region, vodkaJoinPayload.region) && Intrinsics.a(this.appKey, vodkaJoinPayload.appKey) && this.joinResult == vodkaJoinPayload.joinResult && this.joinReadyTimeMs == vodkaJoinPayload.joinReadyTimeMs;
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

    public final long getJoinReadyTimeMs() {
        return this.joinReadyTimeMs;
    }

    public final int getJoinResult() {
        return this.joinResult;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return (((((((((this.accountId.hashCode() * 31) + this.channelId.hashCode()) * 31) + this.region.hashCode()) * 31) + this.appKey.hashCode()) * 31) + this.joinResult) * 31) + u.a(this.joinReadyTimeMs);
    }

    @NotNull
    public String toString() {
        return "VodkaJoinPayload(accountId=" + this.accountId + ", channelId=" + this.channelId + ", region=" + this.region + ", appKey=" + this.appKey + ", joinResult=" + this.joinResult + ", joinReadyTimeMs=" + this.joinReadyTimeMs + ")";
    }

    public /* synthetic */ VodkaJoinPayload(String str, String str2, String str3, String str4, int i5, long j5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, i5, (i6 & 32) != 0 ? 0L : j5);
    }
}
