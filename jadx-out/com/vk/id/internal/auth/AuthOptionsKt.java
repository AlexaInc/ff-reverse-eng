package com.vk.id.internal.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AuthOptionsKt {

    @kotlin.Metadata
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[com.vk.id.auth.VKIDAuthParams.Locale.values().length];
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.RUS.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.UKR.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.ENG.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.SPA.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.GERMAN.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.POL.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.FRA.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[com.vk.id.auth.VKIDAuthParams.Locale.TURKEY.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.vk.id.auth.VKIDAuthParams.Theme.values().length];
            try {
                iArr2[com.vk.id.auth.VKIDAuthParams.Theme.Light.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr2[com.vk.id.auth.VKIDAuthParams.Theme.Dark.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final android.net.Uri basicCodeFlowUri(@org.jetbrains.annotations.NotNull java.lang.String appPackage) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        return new android.net.Uri.Builder().scheme(appPackage).authority("vkcexternalauth-codeflow").build();
    }

    @org.jetbrains.annotations.NotNull
    public static final android.net.Uri toAuthUriBrowser(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.AuthOptions authOptions) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authOptions, "<this>");
        android.net.Uri.Builder appendQueryParameter = new android.net.Uri.Builder().appendQueryParameter("client_id", authOptions.getAppId()).appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", authOptions.getRedirectUriBrowser()).appendQueryParameter("code_challenge_method", "s256").appendQueryParameter("code_challenge", authOptions.getCodeChallenge()).appendQueryParameter("state", authOptions.getState()).appendQueryParameter("prompt", authOptions.getPrompt()).appendQueryParameter("stats_info", authOptions.getStatsInfo()).appendQueryParameter("sdk_type", "vkid").appendQueryParameter("v", authOptions.getSdkVersion());
        if (!authOptions.getScopes().isEmpty()) {
            appendQueryParameter.appendQueryParameter("scope", kotlin.collections.CollectionsKt.V(authOptions.getScopes(), " ", null, null, 0, null, null, 62, null));
        }
        if (authOptions.getOAuth() != null) {
            appendQueryParameter.appendQueryParameter("action", toQueryParam(authOptions.getOAuth()));
            appendQueryParameter.appendQueryParameter("provider", authOptions.getOAuth().getServerName$vkid_release());
        }
        if (authOptions.getLocale() != null) {
            appendQueryParameter.appendQueryParameter("lang_id", authOptions.getLocale());
        }
        if (authOptions.getTheme() != null) {
            appendQueryParameter.appendQueryParameter("scheme", authOptions.getTheme());
        }
        if (authOptions.getWebAuthPhoneScreen()) {
            appendQueryParameter.appendQueryParameter("screen", "phone");
        }
        android.net.Uri build = appendQueryParameter.scheme("https").authority("id.vk.ru").path("authorize").build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @org.jetbrains.annotations.NotNull
    public static final android.net.Uri toAuthUriCodeFlow(@org.jetbrains.annotations.NotNull com.vk.id.internal.auth.AuthOptions authOptions, @org.jetbrains.annotations.NotNull java.lang.String appPackage) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authOptions, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appPackage, "appPackage");
        android.net.Uri.Builder appendQueryParameter = new android.net.Uri.Builder().appendQueryParameter("app_id", authOptions.getAppId()).appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", authOptions.getRedirectUriCodeFlow()).appendQueryParameter("code_challenge_method", authOptions.getCodeChallengeMethod()).appendQueryParameter("code_challenge", authOptions.getCodeChallenge()).appendQueryParameter("state", authOptions.getState()).appendQueryParameter("uuid", authOptions.getState());
        if (authOptions.getOAuth() != null) {
            appendQueryParameter.appendQueryParameter("action", toQueryParam(authOptions.getOAuth()));
            appendQueryParameter.appendQueryParameter("provider", authOptions.getOAuth().getServerName$vkid_release());
        }
        if (authOptions.getLocale() != null) {
            appendQueryParameter.appendQueryParameter("lang_id", authOptions.getLocale());
        }
        if (authOptions.getTheme() != null) {
            appendQueryParameter.appendQueryParameter("scheme", authOptions.getTheme());
        }
        if (authOptions.getWebAuthPhoneScreen()) {
            appendQueryParameter.appendQueryParameter("screen", "phone");
        }
        android.net.Uri build = appendQueryParameter.scheme(appPackage).authority("vkcexternalauth-codeflow").build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String toQueryParam(@org.jetbrains.annotations.NotNull com.vk.id.auth.VKIDAuthParams.Locale locale) {
        int i9;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(locale, "<this>");
        switch (com.vk.id.internal.auth.AuthOptionsKt.WhenMappings.$EnumSwitchMapping$0[locale.ordinal()]) {
            case 1:
                i9 = 0;
                break;
            case 2:
                i9 = 1;
                break;
            case 3:
                i9 = 3;
                break;
            case 4:
                i9 = 4;
                break;
            case 5:
                i9 = 6;
                break;
            case 6:
                i9 = 15;
                break;
            case 7:
                i9 = 16;
                break;
            case 8:
                i9 = 82;
                break;
            default:
                throw new s7.C3241n();
        }
        return java.lang.String.valueOf(i9);
    }

    @org.jetbrains.annotations.NotNull
    public static final java.lang.String toQueryParam(@org.jetbrains.annotations.NotNull com.vk.id.auth.VKIDAuthParams.Theme theme) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(theme, "<this>");
        int i9 = com.vk.id.internal.auth.AuthOptionsKt.WhenMappings.$EnumSwitchMapping$1[theme.ordinal()];
        if (i9 == 1) {
            return "bright_light";
        }
        if (i9 == 2) {
            return "space_gray";
        }
        throw new s7.C3241n();
    }

    private static final java.lang.String toQueryParam(com.vk.id.OAuth oAuth) {
        java.lang.String encodeToString = android.util.Base64.encodeToString(kotlin.text.StringsKt.v("{\"name\":\"sdk_oauth\",\"params\":{\"oauth\":\"" + oAuth.getServerName$vkid_release() + "\"}}"), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = encodeToString.length();
        for (int i9 = 0; i9 < length; i9++) {
            char charAt = encodeToString.charAt(i9);
            if (charAt != '\n') {
                sb.append(charAt);
            }
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
