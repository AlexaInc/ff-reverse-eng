package com.vk.id.captcha.web;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final android.content.res.Configuration f23127a;

    public c(@org.jetbrains.annotations.NotNull android.content.res.Configuration configuration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "");
        this.f23127a = configuration;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String a(@org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        android.net.Uri.Builder buildUpon = android.net.Uri.parse(str).buildUpon();
        int i9 = this.f23127a.uiMode & 48;
        java.lang.String str2 = "light";
        if (i9 != 16 && i9 == 32) {
            str2 = "dark";
        }
        java.lang.String uri = buildUpon.appendQueryParameter("scheme", str2).build().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri, "");
        return uri;
    }
}
