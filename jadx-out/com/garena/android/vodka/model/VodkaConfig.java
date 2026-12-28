package com.garena.android.vodka.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaConfig {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String appKey;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String appSecret;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String cachePath;
    private final int graphicQuality;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String httpServer;
    private final boolean isDebug;
    private final int logLevel;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String region;
    private final int serverId;

    @kotlin.Metadata
    public static final class Builder {
        private int graphicQuality;
        private boolean isDebug;
        private int serverId;
        private int logLevel = com.garena.android.vodka.model.VodkaLogLevel.Warning.getValue();

        @org.jetbrains.annotations.NotNull
        private java.lang.String httpServer = com.garena.android.vodka.model.VodkaConst.SIGNALING_SERVER_ADDRESS;

        @org.jetbrains.annotations.NotNull
        private java.lang.String cachePath = "";

        @org.jetbrains.annotations.NotNull
        private java.lang.String region = "";

        @org.jetbrains.annotations.NotNull
        private java.lang.String appKey = "";

        @org.jetbrains.annotations.NotNull
        private java.lang.String appSecret = "";

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig build() {
            java.lang.String str = this.appKey;
            java.lang.String str2 = this.appSecret;
            return new com.garena.android.vodka.model.VodkaConfig(this.httpServer, this.serverId, str, str2, this.logLevel, this.cachePath, this.region, this.isDebug, this.graphicQuality);
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setAppKey(@org.jetbrains.annotations.NotNull java.lang.String appKey) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
            this.appKey = appKey;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setAppSecret(@org.jetbrains.annotations.NotNull java.lang.String appSecret) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appSecret, "appSecret");
            this.appSecret = appSecret;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setCachePath(@org.jetbrains.annotations.NotNull java.lang.String cachePath) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cachePath, "cachePath");
            this.cachePath = cachePath;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setGraphicQuality(int i9) {
            this.graphicQuality = i9;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setHttpServer(@org.jetbrains.annotations.NotNull java.lang.String httpServer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(httpServer, "httpServer");
            this.httpServer = httpServer;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setIsDebug(boolean z9) {
            this.isDebug = z9;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setLogLevel(int i9) {
            this.logLevel = i9;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setRegion(@org.jetbrains.annotations.NotNull java.lang.String region) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
            this.region = region;
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.VodkaConfig.Builder setServerId(int i9) {
            this.serverId = i9;
            return this;
        }
    }

    public VodkaConfig() {
        this(null, 0, null, null, 0, null, null, false, 0, 511, null);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAppKey() {
        return this.appKey;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAppSecret() {
        return this.appSecret;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCachePath() {
        return this.cachePath;
    }

    public final int getGraphicQuality() {
        return this.graphicQuality;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getHttpServer() {
        return this.httpServer;
    }

    public final int getLogLevel() {
        return this.logLevel;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRegion() {
        return this.region;
    }

    public final int getServerId() {
        return this.serverId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getServerUrl() {
        return this.httpServer + com.garena.android.vodka.model.VodkaConst.SIGNALING_SERVER_PATH;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public VodkaConfig(@org.jetbrains.annotations.NotNull java.lang.String httpServer, int i9, @org.jetbrains.annotations.NotNull java.lang.String appKey, @org.jetbrains.annotations.NotNull java.lang.String appSecret, int i10, @org.jetbrains.annotations.NotNull java.lang.String cachePath, @org.jetbrains.annotations.NotNull java.lang.String region, boolean z9, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(httpServer, "httpServer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appKey, "appKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appSecret, "appSecret");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(region, "region");
        this.httpServer = httpServer;
        this.serverId = i9;
        this.appKey = appKey;
        this.appSecret = appSecret;
        this.logLevel = i10;
        this.cachePath = cachePath;
        this.region = region;
        this.isDebug = z9;
        this.graphicQuality = i11;
    }

    public /* synthetic */ VodkaConfig(java.lang.String str, int i9, java.lang.String str2, java.lang.String str3, int i10, java.lang.String str4, java.lang.String str5, boolean z9, int i11, int i12, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 0 : i9, (i12 & 4) != 0 ? "" : str2, (i12 & 8) != 0 ? "" : str3, (i12 & 16) != 0 ? com.garena.android.vodka.model.VodkaLogLevel.Warning.getValue() : i10, (i12 & 32) != 0 ? "" : str4, (i12 & 64) != 0 ? "" : str5, (i12 & 128) != 0 ? false : z9, (i12 & 256) != 0 ? 0 : i11);
    }
}
