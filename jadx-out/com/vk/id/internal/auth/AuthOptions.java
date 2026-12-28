package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class AuthOptions {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String appId;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String codeChallenge;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String codeChallengeMethod;
    private final java.lang.String locale;
    private final com.vk.id.OAuth oAuth;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String prompt;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String redirectUriBrowser;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String redirectUriCodeFlow;

    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.String> scopes;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String sdkVersion;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String state;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String statsInfo;
    private final java.lang.String theme;
    private final boolean webAuthPhoneScreen;

    public AuthOptions(@org.jetbrains.annotations.NotNull java.lang.String appId, @org.jetbrains.annotations.NotNull java.lang.String codeChallenge, @org.jetbrains.annotations.NotNull java.lang.String codeChallengeMethod, @org.jetbrains.annotations.NotNull java.lang.String redirectUriCodeFlow, @org.jetbrains.annotations.NotNull java.lang.String redirectUriBrowser, @org.jetbrains.annotations.NotNull java.lang.String state, java.lang.String str, java.lang.String str2, boolean z9, com.vk.id.OAuth oAuth, @org.jetbrains.annotations.NotNull java.lang.String prompt, @org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> scopes, @org.jetbrains.annotations.NotNull java.lang.String statsInfo, @org.jetbrains.annotations.NotNull java.lang.String sdkVersion) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appId, "appId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codeChallenge, "codeChallenge");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codeChallengeMethod, "codeChallengeMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(redirectUriCodeFlow, "redirectUriCodeFlow");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(redirectUriBrowser, "redirectUriBrowser");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(state, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prompt, "prompt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scopes, "scopes");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statsInfo, "statsInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.appId = appId;
        this.codeChallenge = codeChallenge;
        this.codeChallengeMethod = codeChallengeMethod;
        this.redirectUriCodeFlow = redirectUriCodeFlow;
        this.redirectUriBrowser = redirectUriBrowser;
        this.state = state;
        this.locale = str;
        this.theme = str2;
        this.webAuthPhoneScreen = z9;
        this.oAuth = oAuth;
        this.prompt = prompt;
        this.scopes = scopes;
        this.statsInfo = statsInfo;
        this.sdkVersion = sdkVersion;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.internal.auth.AuthOptions)) {
            return false;
        }
        com.vk.id.internal.auth.AuthOptions authOptions = (com.vk.id.internal.auth.AuthOptions) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.appId, authOptions.appId) && kotlin.jvm.internal.Intrinsics.a(this.codeChallenge, authOptions.codeChallenge) && kotlin.jvm.internal.Intrinsics.a(this.codeChallengeMethod, authOptions.codeChallengeMethod) && kotlin.jvm.internal.Intrinsics.a(this.redirectUriCodeFlow, authOptions.redirectUriCodeFlow) && kotlin.jvm.internal.Intrinsics.a(this.redirectUriBrowser, authOptions.redirectUriBrowser) && kotlin.jvm.internal.Intrinsics.a(this.state, authOptions.state) && kotlin.jvm.internal.Intrinsics.a(this.locale, authOptions.locale) && kotlin.jvm.internal.Intrinsics.a(this.theme, authOptions.theme) && this.webAuthPhoneScreen == authOptions.webAuthPhoneScreen && this.oAuth == authOptions.oAuth && kotlin.jvm.internal.Intrinsics.a(this.prompt, authOptions.prompt) && kotlin.jvm.internal.Intrinsics.a(this.scopes, authOptions.scopes) && kotlin.jvm.internal.Intrinsics.a(this.statsInfo, authOptions.statsInfo) && kotlin.jvm.internal.Intrinsics.a(this.sdkVersion, authOptions.sdkVersion);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getAppId() {
        return this.appId;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCodeChallenge() {
        return this.codeChallenge;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCodeChallengeMethod() {
        return this.codeChallengeMethod;
    }

    public final java.lang.String getLocale() {
        return this.locale;
    }

    public final com.vk.id.OAuth getOAuth() {
        return this.oAuth;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getPrompt() {
        return this.prompt;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRedirectUriBrowser() {
        return this.redirectUriBrowser;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRedirectUriCodeFlow() {
        return this.redirectUriCodeFlow;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Set<java.lang.String> getScopes() {
        return this.scopes;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getSdkVersion() {
        return this.sdkVersion;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getState() {
        return this.state;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getStatsInfo() {
        return this.statsInfo;
    }

    public final java.lang.String getTheme() {
        return this.theme;
    }

    public final boolean getWebAuthPhoneScreen() {
        return this.webAuthPhoneScreen;
    }

    public int hashCode() {
        int hashCode = ((((((((((this.appId.hashCode() * 31) + this.codeChallenge.hashCode()) * 31) + this.codeChallengeMethod.hashCode()) * 31) + this.redirectUriCodeFlow.hashCode()) * 31) + this.redirectUriBrowser.hashCode()) * 31) + this.state.hashCode()) * 31;
        java.lang.String str = this.locale;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.String str2 = this.theme;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + P0.AbstractC0566e.a(this.webAuthPhoneScreen)) * 31;
        com.vk.id.OAuth oAuth = this.oAuth;
        return ((((((((hashCode3 + (oAuth != null ? oAuth.hashCode() : 0)) * 31) + this.prompt.hashCode()) * 31) + this.scopes.hashCode()) * 31) + this.statsInfo.hashCode()) * 31) + this.sdkVersion.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "AuthOptions(appId=" + this.appId + ", codeChallenge=" + this.codeChallenge + ", codeChallengeMethod=" + this.codeChallengeMethod + ", redirectUriCodeFlow=" + this.redirectUriCodeFlow + ", redirectUriBrowser=" + this.redirectUriBrowser + ", state=" + this.state + ", locale=" + this.locale + ", theme=" + this.theme + ", webAuthPhoneScreen=" + this.webAuthPhoneScreen + ", oAuth=" + this.oAuth + ", prompt=" + this.prompt + ", scopes=" + this.scopes + ", statsInfo=" + this.statsInfo + ", sdkVersion=" + this.sdkVersion + ")";
    }
}
