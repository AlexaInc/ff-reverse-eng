package com.linecorp.linesdk.api;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class LineApiClientBuilder {

    @androidx.annotation.NonNull
    private android.net.Uri apiBaseUri;

    @androidx.annotation.NonNull
    private final java.lang.String channelId;

    @androidx.annotation.NonNull
    private final android.content.Context context;
    private boolean isEncryptorPreparationDisabled;
    private boolean isTokenAutoRefreshDisabled;

    @androidx.annotation.NonNull
    private android.net.Uri openidDiscoveryDocumentUrl;

    public LineApiClientBuilder(@androidx.annotation.NonNull android.content.Context context, @androidx.annotation.NonNull java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            throw new java.lang.IllegalArgumentException("channel id is empty");
        }
        this.context = context.getApplicationContext();
        this.channelId = str;
        com.linecorp.linesdk.api.LineEnvConfig parse = new com.linecorp.linesdk.ManifestParser().parse(context);
        parse = parse == null ? new p6.C3121b() : parse;
        this.openidDiscoveryDocumentUrl = android.net.Uri.parse(parse.getOpenIdDiscoveryDocumentUrl());
        this.apiBaseUri = android.net.Uri.parse(parse.getApiServerBaseUri());
    }

    @androidx.annotation.NonNull
    @java.lang.Deprecated
    public com.linecorp.linesdk.api.LineApiClientBuilder apiBaseUri(android.net.Uri uri) {
        if (uri != null) {
            this.apiBaseUri = uri;
        }
        return this;
    }

    @androidx.annotation.NonNull
    public p6.InterfaceC3120a build() {
        if (!this.isEncryptorPreparationDisabled) {
            s6.AbstractC3221c.c(this.context);
        }
        q6.e eVar = new q6.e(this.channelId, new t6.e(this.context, this.openidDiscoveryDocumentUrl, this.apiBaseUri), new t6.i(this.context, this.apiBaseUri), new s6.C3219a(this.context, this.channelId));
        return this.isTokenAutoRefreshDisabled ? eVar : q6.AbstractC3147a.a(eVar);
    }

    @androidx.annotation.NonNull
    public com.linecorp.linesdk.api.LineApiClientBuilder disableEncryptorPreparation() {
        this.isEncryptorPreparationDisabled = true;
        return this;
    }

    @androidx.annotation.NonNull
    public com.linecorp.linesdk.api.LineApiClientBuilder disableTokenAutoRefresh() {
        this.isTokenAutoRefreshDisabled = true;
        return this;
    }

    @androidx.annotation.NonNull
    @java.lang.Deprecated
    public com.linecorp.linesdk.api.LineApiClientBuilder openidDiscoveryDocumentUrl(android.net.Uri uri) {
        if (uri != null) {
            this.openidDiscoveryDocumentUrl = uri;
        }
        return this;
    }
}
