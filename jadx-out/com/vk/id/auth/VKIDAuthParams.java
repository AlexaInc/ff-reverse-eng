package com.vk.id.auth;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKIDAuthParams {
    private final java.lang.String codeChallenge;
    private final java.util.Map<java.lang.String, java.lang.String> extraParams;
    private final boolean internalUse;
    private final com.vk.id.auth.VKIDAuthParams.Locale locale;
    private final com.vk.id.OAuth oAuth;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.auth.Prompt prompt;

    @org.jetbrains.annotations.NotNull
    private final java.util.Set<java.lang.String> scopes;
    private final java.lang.String state;
    private final com.vk.id.auth.VKIDAuthParams.Theme theme;
    private final boolean useOAuthProviderIfPossible;

    @kotlin.Metadata
    public static final class Builder {
        private java.lang.String codeChallenge;
        private java.util.Map<java.lang.String, java.lang.String> extraParams;
        private boolean internalUse;
        private com.vk.id.auth.VKIDAuthParams.Locale locale;
        private com.vk.id.OAuth oAuth;
        private java.lang.String state;
        private com.vk.id.auth.VKIDAuthParams.Theme theme;
        private boolean useOAuthProviderIfPossible = true;

        @org.jetbrains.annotations.NotNull
        private com.vk.id.auth.Prompt prompt = com.vk.id.auth.Prompt.BLANK;

        @org.jetbrains.annotations.NotNull
        private java.util.Set<java.lang.String> scopes = kotlin.collections.L.e();

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.auth.VKIDAuthParams build() {
            return new com.vk.id.auth.VKIDAuthParams(this.locale, this.theme, this.useOAuthProviderIfPossible, this.oAuth, this.prompt, this.state, this.codeChallenge, this.scopes, this.extraParams, this.internalUse, null);
        }

        public final void setCodeChallenge(java.lang.String str) {
            this.codeChallenge = str;
        }

        public final void setExtraParams(java.util.Map<java.lang.String, java.lang.String> map) {
            this.extraParams = map;
        }

        public final void setInternalUse(boolean z9) {
            this.internalUse = z9;
        }

        public final void setLocale(com.vk.id.auth.VKIDAuthParams.Locale locale) {
            this.locale = locale;
        }

        public final void setOAuth(com.vk.id.OAuth oAuth) {
            this.oAuth = oAuth;
        }

        public final void setPrompt(@org.jetbrains.annotations.NotNull com.vk.id.auth.Prompt prompt) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prompt, "<set-?>");
            this.prompt = prompt;
        }

        public final void setScopes(@org.jetbrains.annotations.NotNull java.util.Set<java.lang.String> set) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.scopes = set;
        }

        public final void setState(java.lang.String str) {
            this.state = str;
        }

        public final void setTheme(com.vk.id.auth.VKIDAuthParams.Theme theme) {
            this.theme = theme;
        }

        public final void setUseOAuthProviderIfPossible(boolean z9) {
            this.useOAuthProviderIfPossible = z9;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @kotlin.Metadata
    public static final class Locale {
        private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
        private static final /* synthetic */ com.vk.id.auth.VKIDAuthParams.Locale[] $VALUES;

        @org.jetbrains.annotations.NotNull
        public static final com.vk.id.auth.VKIDAuthParams.Locale.Companion Companion;
        public static final com.vk.id.auth.VKIDAuthParams.Locale RUS = new com.vk.id.auth.VKIDAuthParams.Locale("RUS", 0);
        public static final com.vk.id.auth.VKIDAuthParams.Locale UKR = new com.vk.id.auth.VKIDAuthParams.Locale("UKR", 1);
        public static final com.vk.id.auth.VKIDAuthParams.Locale ENG = new com.vk.id.auth.VKIDAuthParams.Locale("ENG", 2);
        public static final com.vk.id.auth.VKIDAuthParams.Locale SPA = new com.vk.id.auth.VKIDAuthParams.Locale("SPA", 3);
        public static final com.vk.id.auth.VKIDAuthParams.Locale GERMAN = new com.vk.id.auth.VKIDAuthParams.Locale("GERMAN", 4);
        public static final com.vk.id.auth.VKIDAuthParams.Locale POL = new com.vk.id.auth.VKIDAuthParams.Locale("POL", 5);
        public static final com.vk.id.auth.VKIDAuthParams.Locale FRA = new com.vk.id.auth.VKIDAuthParams.Locale("FRA", 6);
        public static final com.vk.id.auth.VKIDAuthParams.Locale TURKEY = new com.vk.id.auth.VKIDAuthParams.Locale("TURKEY", 7);

        @kotlin.Metadata
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final com.vk.id.auth.VKIDAuthParams.Locale fromLocale(java.util.Locale locale) {
                java.lang.String language = locale != null ? locale.getLanguage() : null;
                if (language != null) {
                    int hashCode = language.hashCode();
                    if (hashCode != 3201) {
                        if (hashCode != 3241) {
                            if (hashCode != 3246) {
                                if (hashCode != 3276) {
                                    if (hashCode != 3580) {
                                        if (hashCode != 3651) {
                                            if (hashCode != 3710) {
                                                if (hashCode == 3734 && language.equals("uk")) {
                                                    return com.vk.id.auth.VKIDAuthParams.Locale.UKR;
                                                }
                                            } else if (language.equals(com.beetalk.sdk.networking.model.LocaleRegion.TR)) {
                                                return com.vk.id.auth.VKIDAuthParams.Locale.TURKEY;
                                            }
                                        } else if (language.equals("ru")) {
                                            return com.vk.id.auth.VKIDAuthParams.Locale.RUS;
                                        }
                                    } else if (language.equals("pl")) {
                                        return com.vk.id.auth.VKIDAuthParams.Locale.POL;
                                    }
                                } else if (language.equals("fr")) {
                                    return com.vk.id.auth.VKIDAuthParams.Locale.FRA;
                                }
                            } else if (language.equals("es")) {
                                return com.vk.id.auth.VKIDAuthParams.Locale.SPA;
                            }
                        } else if (language.equals("en")) {
                            return com.vk.id.auth.VKIDAuthParams.Locale.ENG;
                        }
                    } else if (language.equals("de")) {
                        return com.vk.id.auth.VKIDAuthParams.Locale.GERMAN;
                    }
                }
                return null;
            }

            public final com.vk.id.auth.VKIDAuthParams.Locale systemLocale$vkid_release(@org.jetbrains.annotations.NotNull android.content.Context context) {
                java.util.Locale locale;
                android.os.LocaleList locales;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
                if (android.os.Build.VERSION.SDK_INT >= 24) {
                    locales = context.getResources().getConfiguration().getLocales();
                    locale = locales.get(0);
                } else {
                    locale = context.getResources().getConfiguration().locale;
                }
                return fromLocale(locale);
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ com.vk.id.auth.VKIDAuthParams.Locale[] $values() {
            return new com.vk.id.auth.VKIDAuthParams.Locale[]{RUS, UKR, ENG, SPA, GERMAN, POL, FRA, TURKEY};
        }

        static {
            com.vk.id.auth.VKIDAuthParams.Locale[] $values = $values();
            $VALUES = $values;
            $ENTRIES = y7.AbstractC3489b.a($values);
            Companion = new com.vk.id.auth.VKIDAuthParams.Locale.Companion(null);
        }

        private Locale(java.lang.String str, int i9) {
        }

        public static com.vk.id.auth.VKIDAuthParams.Locale valueOf(java.lang.String str) {
            return (com.vk.id.auth.VKIDAuthParams.Locale) java.lang.Enum.valueOf(com.vk.id.auth.VKIDAuthParams.Locale.class, str);
        }

        public static com.vk.id.auth.VKIDAuthParams.Locale[] values() {
            return (com.vk.id.auth.VKIDAuthParams.Locale[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @kotlin.Metadata
    public static final class Theme {
        private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
        private static final /* synthetic */ com.vk.id.auth.VKIDAuthParams.Theme[] $VALUES;

        @org.jetbrains.annotations.NotNull
        public static final com.vk.id.auth.VKIDAuthParams.Theme.Companion Companion;
        public static final com.vk.id.auth.VKIDAuthParams.Theme Light = new com.vk.id.auth.VKIDAuthParams.Theme("Light", 0);
        public static final com.vk.id.auth.VKIDAuthParams.Theme Dark = new com.vk.id.auth.VKIDAuthParams.Theme("Dark", 1);

        @kotlin.Metadata
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final com.vk.id.auth.VKIDAuthParams.Theme systemTheme(@org.jetbrains.annotations.NotNull android.content.Context context) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
                int i9 = context.getResources().getConfiguration().uiMode & 48;
                if (i9 == 16) {
                    return com.vk.id.auth.VKIDAuthParams.Theme.Light;
                }
                if (i9 != 32) {
                    return null;
                }
                return com.vk.id.auth.VKIDAuthParams.Theme.Dark;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ com.vk.id.auth.VKIDAuthParams.Theme[] $values() {
            return new com.vk.id.auth.VKIDAuthParams.Theme[]{Light, Dark};
        }

        static {
            com.vk.id.auth.VKIDAuthParams.Theme[] $values = $values();
            $VALUES = $values;
            $ENTRIES = y7.AbstractC3489b.a($values);
            Companion = new com.vk.id.auth.VKIDAuthParams.Theme.Companion(null);
        }

        private Theme(java.lang.String str, int i9) {
        }

        public static com.vk.id.auth.VKIDAuthParams.Theme valueOf(java.lang.String str) {
            return (com.vk.id.auth.VKIDAuthParams.Theme) java.lang.Enum.valueOf(com.vk.id.auth.VKIDAuthParams.Theme.class, str);
        }

        public static com.vk.id.auth.VKIDAuthParams.Theme[] values() {
            return (com.vk.id.auth.VKIDAuthParams.Theme[]) $VALUES.clone();
        }
    }

    public /* synthetic */ VKIDAuthParams(com.vk.id.auth.VKIDAuthParams.Locale locale, com.vk.id.auth.VKIDAuthParams.Theme theme, boolean z9, com.vk.id.OAuth oAuth, com.vk.id.auth.Prompt prompt, java.lang.String str, java.lang.String str2, java.util.Set set, java.util.Map map, boolean z10, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(locale, theme, z9, oAuth, prompt, str, str2, set, map, z10);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.Intrinsics.a(com.vk.id.auth.VKIDAuthParams.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type com.vk.id.auth.VKIDAuthParams");
        com.vk.id.auth.VKIDAuthParams vKIDAuthParams = (com.vk.id.auth.VKIDAuthParams) obj;
        return this.locale == vKIDAuthParams.locale && this.theme == vKIDAuthParams.theme && this.useOAuthProviderIfPossible == vKIDAuthParams.useOAuthProviderIfPossible && this.oAuth == vKIDAuthParams.oAuth && this.prompt == vKIDAuthParams.prompt && kotlin.jvm.internal.Intrinsics.a(this.state, vKIDAuthParams.state) && kotlin.jvm.internal.Intrinsics.a(this.codeChallenge, vKIDAuthParams.codeChallenge) && kotlin.jvm.internal.Intrinsics.a(this.scopes, vKIDAuthParams.scopes) && kotlin.jvm.internal.Intrinsics.a(this.extraParams, vKIDAuthParams.extraParams) && this.internalUse == vKIDAuthParams.internalUse;
    }

    public final java.lang.String getCodeChallenge$vkid_release() {
        return this.codeChallenge;
    }

    public final java.util.Map<java.lang.String, java.lang.String> getExtraParams$vkid_release() {
        return this.extraParams;
    }

    public final boolean getInternalUse$vkid_release() {
        return this.internalUse;
    }

    public final com.vk.id.auth.VKIDAuthParams.Locale getLocale$vkid_release() {
        return this.locale;
    }

    public final com.vk.id.OAuth getOAuth$vkid_release() {
        return this.oAuth;
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.auth.Prompt getPrompt$vkid_release() {
        return this.prompt;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Set<java.lang.String> getScopes$vkid_release() {
        return this.scopes;
    }

    public final java.lang.String getState$vkid_release() {
        return this.state;
    }

    public final com.vk.id.auth.VKIDAuthParams.Theme getTheme$vkid_release() {
        return this.theme;
    }

    public final boolean getUseOAuthProviderIfPossible$vkid_release() {
        return this.useOAuthProviderIfPossible;
    }

    public int hashCode() {
        com.vk.id.auth.VKIDAuthParams.Locale locale = this.locale;
        int hashCode = (locale != null ? locale.hashCode() : 0) * 31;
        com.vk.id.auth.VKIDAuthParams.Theme theme = this.theme;
        int hashCode2 = (((hashCode + (theme != null ? theme.hashCode() : 0)) * 31) + P0.AbstractC0566e.a(this.useOAuthProviderIfPossible)) * 31;
        com.vk.id.OAuth oAuth = this.oAuth;
        int hashCode3 = (((hashCode2 + (oAuth != null ? oAuth.hashCode() : 0)) * 31) + this.prompt.hashCode()) * 31;
        java.lang.String str = this.state;
        int hashCode4 = (hashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        java.lang.String str2 = this.codeChallenge;
        int hashCode5 = (((hashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.scopes.hashCode()) * 31;
        java.util.Map<java.lang.String, java.lang.String> map = this.extraParams;
        return ((hashCode5 + (map != null ? map.hashCode() : 0)) * 31) + P0.AbstractC0566e.a(this.internalUse);
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.auth.VKIDAuthParams newBuilder(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.vk.id.auth.VKIDAuthParams.Builder, kotlin.Unit> initializer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initializer, "initializer");
        com.vk.id.auth.VKIDAuthParams.Builder builder = new com.vk.id.auth.VKIDAuthParams.Builder();
        builder.setLocale(this.locale);
        builder.setTheme(this.theme);
        builder.setUseOAuthProviderIfPossible(this.useOAuthProviderIfPossible);
        builder.setOAuth(this.oAuth);
        builder.setPrompt(this.prompt);
        builder.setState(this.state);
        builder.setCodeChallenge(this.codeChallenge);
        builder.setScopes(this.scopes);
        builder.setExtraParams(this.extraParams);
        builder.setInternalUse(this.internalUse);
        initializer.invoke(builder);
        return builder.build();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VKIDAuthParams(locale=" + this.locale + ", theme=" + this.theme + ", useOAuthProviderIfPossible=" + this.useOAuthProviderIfPossible + ", oAuth=" + this.oAuth + ", prompt=" + this.prompt + ", state=" + this.state + ", codeChallenge=" + this.codeChallenge + ", scopes=" + this.scopes + ", extraParams=" + this.extraParams + ", internalUse=" + this.internalUse + ")";
    }

    private VKIDAuthParams(com.vk.id.auth.VKIDAuthParams.Locale locale, com.vk.id.auth.VKIDAuthParams.Theme theme, boolean z9, com.vk.id.OAuth oAuth, com.vk.id.auth.Prompt prompt, java.lang.String str, java.lang.String str2, java.util.Set<java.lang.String> set, java.util.Map<java.lang.String, java.lang.String> map, boolean z10) {
        this.locale = locale;
        this.theme = theme;
        this.useOAuthProviderIfPossible = z9;
        this.oAuth = oAuth;
        this.prompt = prompt;
        this.state = str;
        this.codeChallenge = str2;
        this.scopes = set;
        this.extraParams = map;
        this.internalUse = z10;
    }
}
