package com.vk.id.captcha.api;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class VKCaptcha {
    private static volatile com.vk.id.captcha.api.listener.VKCaptchaResultListener captchaListener;
    private static volatile java.lang.String lastDomain;
    private static volatile java.lang.String lastRedirectUri;

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.captcha.api.VKCaptcha INSTANCE = new com.vk.id.captcha.api.VKCaptcha();

    @org.jetbrains.annotations.NotNull
    private static final s7.InterfaceC3236i captchaStorage$delegate = s7.AbstractC3237j.a(com.vk.id.captcha.api.VKCaptcha$captchaStorage$2.INSTANCE);

    @org.jetbrains.annotations.NotNull
    private static final java.util.concurrent.atomic.AtomicReference<android.content.Context> appContext = new java.util.concurrent.atomic.AtomicReference<>();

    @org.jetbrains.annotations.NotNull
    private static final java.util.concurrent.atomic.AtomicReference<java.util.Locale> internalLocale = new java.util.concurrent.atomic.AtomicReference<>(null);

    private VKCaptcha() {
    }

    private final java.util.Locale getLocale() {
        java.util.Locale locale;
        android.os.LocaleList locales;
        java.util.Locale locale2 = internalLocale.get();
        if (locale2 != null) {
            return locale2;
        }
        android.content.Context context = appContext.get();
        if (context == null) {
            throw new java.lang.IllegalStateException("Required value was null.");
        }
        android.content.Context context2 = context;
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            locales = context2.getResources().getConfiguration().getLocales();
            locale = locales.get(0);
        } else {
            locale = context2.getResources().getConfiguration().locale;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "");
        return locale;
    }

    public final void closeCaptcha() {
        closeCaptcha$captcha_release(com.vk.id.captcha.a.C0283a.INSTANCE);
    }

    public final void closeCaptcha$captcha_release(@org.jetbrains.annotations.NotNull com.vk.id.captcha.a aVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aVar, "");
        com.vk.id.captcha.b.a.C0284a c0284a = com.vk.id.captcha.b.a.f23036a;
        com.vk.id.captcha.b.a.C0284a.a().a().a();
        com.vk.id.captcha.api.VKCaptchaKt.setResult(aVar);
    }

    public final com.vk.id.captcha.api.listener.VKCaptchaResultListener getCaptchaListener$captcha_release() {
        return captchaListener;
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.captcha.a.a getCaptchaStorage$captcha_release() {
        return (com.vk.id.captcha.a.a) captchaStorage$delegate.getValue();
    }

    public final java.lang.String getLastDomain$captcha_release() {
        return lastDomain;
    }

    public final java.lang.String getLastRedirectUri$captcha_release() {
        return lastRedirectUri;
    }

    public final java.lang.String getToken(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        return getCaptchaStorage$captcha_release().a(str);
    }

    public final void init(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "");
        appContext.set(context.getApplicationContext());
        com.vk.id.captcha.b.a.C0284a c0284a = com.vk.id.captcha.b.a.f23036a;
        android.content.Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        com.vk.id.captcha.b.a.C0284a.a(applicationContext);
    }

    @android.annotation.SuppressLint({"UseKtx"})
    public final void openCaptcha(@org.jetbrains.annotations.NotNull java.lang.String str, @org.jetbrains.annotations.NotNull java.lang.String str2, @org.jetbrains.annotations.NotNull com.vk.id.captcha.api.listener.VKCaptchaResultListener vKCaptchaResultListener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(vKCaptchaResultListener, "");
        java.lang.String language = getLocale().getLanguage();
        int i9 = 3;
        if (language != null) {
            int hashCode = language.hashCode();
            if (hashCode != 3201) {
                if (hashCode == 3241) {
                    language.equals("en");
                } else if (hashCode != 3246) {
                    if (hashCode != 3276) {
                        if (hashCode != 3580) {
                            if (hashCode != 3651) {
                                if (hashCode != 3710) {
                                    if (hashCode == 3734 && language.equals("uk")) {
                                        i9 = 1;
                                    }
                                } else if (language.equals(com.beetalk.sdk.networking.model.LocaleRegion.TR)) {
                                    i9 = 82;
                                }
                            } else if (language.equals("ru")) {
                                i9 = 0;
                            }
                        } else if (language.equals("pl")) {
                            i9 = 15;
                        }
                    } else if (language.equals("fr")) {
                        i9 = 16;
                    }
                } else if (language.equals("es")) {
                    i9 = 4;
                }
            } else if (language.equals("de")) {
                i9 = 6;
            }
        }
        java.lang.String uri = android.net.Uri.parse(str2).buildUpon().appendQueryParameter("lang_id", java.lang.String.valueOf(i9)).build().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri, "");
        synchronized (this) {
            captchaListener = vKCaptchaResultListener;
            lastDomain = str;
            lastRedirectUri = uri;
            com.vk.id.captcha.b.a.C0284a c0284a = com.vk.id.captcha.b.a.f23036a;
            com.vk.id.captcha.b.a.C0284a.a().a(true);
            kotlin.Unit unit = kotlin.Unit.f27331a;
        }
        android.content.Context context = appContext.get();
        if (context == null) {
            throw new java.lang.IllegalStateException("Required value was null.");
        }
        android.content.Context context2 = context;
        android.content.Intent intent = new android.content.Intent(context2, (java.lang.Class<?>) com.vk.id.captcha.web.VKCaptchaWebViewActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("VK_CAPTCHA_URL_KEY", uri);
        intent.putExtra("VK_CAPTCHA_CHALLENGE_DOMAIN_URL_KEY", str);
        context2.startActivity(intent);
    }

    public final void setResult$captcha_release(@org.jetbrains.annotations.NotNull java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        com.vk.id.captcha.api.VKCaptchaKt.setResult(new com.vk.id.captcha.a.d(str, str2));
    }
}
