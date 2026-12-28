package com.vk.id.captcha.web;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f23128a;

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    private final java.lang.String f23129b;

    public d(boolean z9, @org.jetbrains.annotations.NotNull java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "");
        this.f23128a = z9;
        this.f23129b = str;
    }

    public final boolean a(android.view.View view, android.net.Uri uri) {
        if (uri != null && this.f23128a) {
            java.lang.String uri2 = uri.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri2, "");
            if (kotlin.text.StringsKt.J(uri2, kotlin.text.StringsKt.L0(this.f23129b, "?", null, 2, null), false, 2, null)) {
                return false;
            }
        }
        if (uri != null && view != null) {
            com.vk.id.captcha.web.a aVar = new com.vk.id.captcha.web.a();
            java.lang.String uri3 = uri.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(uri3, "");
            if (aVar.a(uri3)) {
                android.content.Intent data = new android.content.Intent("android.intent.action.VIEW").setData(uri);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(data, "");
                try {
                    view.getContext().startActivity(data);
                    return true;
                } catch (android.content.ActivityNotFoundException unused) {
                    return false;
                }
            }
        }
        return true;
    }
}
