package com.linecorp.linesdk.api;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class LineEnvConfig {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String apiServerBaseUri = "https://api.line.me/";

    @org.jetbrains.annotations.NotNull
    private final java.lang.String openIdDiscoveryDocumentUrl = "https://access.line.me/.well-known/openid-configuration";

    @org.jetbrains.annotations.NotNull
    private final java.lang.String webLoginPageUrl = "https://access.line.me/oauth2/v2.1/login";

    @org.jetbrains.annotations.NotNull
    public java.lang.String getApiServerBaseUri() {
        return this.apiServerBaseUri;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String getOpenIdDiscoveryDocumentUrl() {
        return this.openIdDiscoveryDocumentUrl;
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String getWebLoginPageUrl() {
        return this.webLoginPageUrl;
    }
}
