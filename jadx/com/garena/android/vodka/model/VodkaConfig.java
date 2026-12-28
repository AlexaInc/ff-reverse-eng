package com.garena.android.vodka.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaConfig {

    @NotNull
    private final String appKey;

    @NotNull
    private final String appSecret;

    @NotNull
    private final String cachePath;
    private final int graphicQuality;

    @NotNull
    private final String httpServer;
    private final boolean isDebug;
    private final int logLevel;

    @NotNull
    private final String region;
    private final int serverId;

    @Metadata
    public static final class Builder {
        private int graphicQuality;
        private boolean isDebug;
        private int serverId;
        private int logLevel = VodkaLogLevel.Warning.getValue();

        @NotNull
        private String httpServer = VodkaConst.SIGNALING_SERVER_ADDRESS;

        @NotNull
        private String cachePath = "";

        @NotNull
        private String region = "";

        @NotNull
        private String appKey = "";

        @NotNull
        private String appSecret = "";

        @NotNull
        public final VodkaConfig build() {
            String str = this.appKey;
            String str2 = this.appSecret;
            return new VodkaConfig(this.httpServer, this.serverId, str, str2, this.logLevel, this.cachePath, this.region, this.isDebug, this.graphicQuality);
        }

        @NotNull
        public final Builder setAppKey(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "appKey");
            this.appKey = str;
            return this;
        }

        @NotNull
        public final Builder setAppSecret(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "appSecret");
            this.appSecret = str;
            return this;
        }

        @NotNull
        public final Builder setCachePath(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "cachePath");
            this.cachePath = str;
            return this;
        }

        @NotNull
        public final Builder setGraphicQuality(int i5) {
            this.graphicQuality = i5;
            return this;
        }

        @NotNull
        public final Builder setHttpServer(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "httpServer");
            this.httpServer = str;
            return this;
        }

        @NotNull
        public final Builder setIsDebug(boolean z5) {
            this.isDebug = z5;
            return this;
        }

        @NotNull
        public final Builder setLogLevel(int i5) {
            this.logLevel = i5;
            return this;
        }

        @NotNull
        public final Builder setRegion(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "region");
            this.region = str;
            return this;
        }

        @NotNull
        public final Builder setServerId(int i5) {
            this.serverId = i5;
            return this;
        }
    }

    public VodkaConfig() {
        this(null, 0, null, null, 0, null, null, false, 0, 511, null);
    }

    @NotNull
    public final String getAppKey() {
        return this.appKey;
    }

    @NotNull
    public final String getAppSecret() {
        return this.appSecret;
    }

    @NotNull
    public final String getCachePath() {
        return this.cachePath;
    }

    public final int getGraphicQuality() {
        return this.graphicQuality;
    }

    @NotNull
    public final String getHttpServer() {
        return this.httpServer;
    }

    public final int getLogLevel() {
        return this.logLevel;
    }

    @NotNull
    public final String getRegion() {
        return this.region;
    }

    public final int getServerId() {
        return this.serverId;
    }

    @NotNull
    public final String getServerUrl() {
        return this.httpServer + VodkaConst.SIGNALING_SERVER_PATH;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public VodkaConfig(@NotNull String str, int i5, @NotNull String str2, @NotNull String str3, int i6, @NotNull String str4, @NotNull String str5, boolean z5, int i7) {
        Intrinsics.checkNotNullParameter(str, "httpServer");
        Intrinsics.checkNotNullParameter(str2, "appKey");
        Intrinsics.checkNotNullParameter(str3, "appSecret");
        Intrinsics.checkNotNullParameter(str4, "cachePath");
        Intrinsics.checkNotNullParameter(str5, "region");
        this.httpServer = str;
        this.serverId = i5;
        this.appKey = str2;
        this.appSecret = str3;
        this.logLevel = i6;
        this.cachePath = str4;
        this.region = str5;
        this.isDebug = z5;
        this.graphicQuality = i7;
    }

    public /* synthetic */ VodkaConfig(String str, int i5, String str2, String str3, int i6, String str4, String str5, boolean z5, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "" : str, (i8 & 2) != 0 ? 0 : i5, (i8 & 4) != 0 ? "" : str2, (i8 & 8) != 0 ? "" : str3, (i8 & 16) != 0 ? VodkaLogLevel.Warning.getValue() : i6, (i8 & 32) != 0 ? "" : str4, (i8 & 64) != 0 ? "" : str5, (i8 & 128) != 0 ? false : z5, (i8 & 256) != 0 ? 0 : i7);
    }
}
