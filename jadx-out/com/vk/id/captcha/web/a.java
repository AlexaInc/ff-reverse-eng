package com.vk.id.captcha.web;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i f23118a = s7.AbstractC3237j.a(com.vk.id.captcha.web.a.AnonymousClass1.f23119a);

    @kotlin.Metadata
    /* renamed from: com.vk.id.captcha.web.a$1, reason: invalid class name */
    static final class AnonymousClass1 extends G7.n implements kotlin.jvm.functions.Function0<kotlin.text.Regex> {

        /* renamed from: a, reason: collision with root package name */
        public static final com.vk.id.captcha.web.a.AnonymousClass1 f23119a = new com.vk.id.captcha.web.a.AnonymousClass1();

        AnonymousClass1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @org.jetbrains.annotations.NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kotlin.text.Regex invoke() {
            return new kotlin.text.Regex("(^|[a-z0-9.\\-]*\\.)(vk|vkontakte)\\.(com|ru|me)");
        }
    }

    public final boolean a(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        if (!android.webkit.URLUtil.isHttpsUrl(str)) {
            return false;
        }
        android.net.Uri parse = android.net.Uri.parse(str);
        kotlin.jvm.internal.Intrinsics.c(parse);
        java.lang.String host = parse.getHost();
        if (host == null || host.length() == 0) {
            return false;
        }
        java.lang.String valueOf = java.lang.String.valueOf(parse.getHost());
        java.util.Locale locale = java.util.Locale.getDefault();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "");
        java.lang.String lowerCase = valueOf.toLowerCase(locale);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        return ((kotlin.text.Regex) this.f23118a.getValue()).h(lowerCase);
    }
}
