package com.beetalk.sdk.exts;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class o {

    @kotlin.Metadata
    static final class a extends G7.n implements kotlin.jvm.functions.Function1<java.util.Map.Entry<? extends java.lang.String, ? extends java.lang.String>, java.lang.CharSequence> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ java.lang.String f13322b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(java.lang.String str) {
            super(1);
            this.f13322b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.CharSequence invoke(java.util.Map.Entry it) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
            return java.net.URLEncoder.encode((java.lang.String) it.getKey(), this.f13322b) + "=" + java.net.URLEncoder.encode((java.lang.String) it.getValue(), this.f13322b);
        }
    }

    public static final void a(android.webkit.WebView webView, com.beetalk.sdk.widget.e jsInterface) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webView, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jsInterface, "jsInterface");
        webView.addJavascriptInterface(jsInterface, jsInterface.getName());
    }

    public static final java.lang.String b(java.util.Map map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "<this>");
        return kotlin.collections.CollectionsKt.V(map.entrySet(), "&", null, null, 0, null, new com.beetalk.sdk.exts.o.a(java.nio.charset.StandardCharsets.UTF_8.name()), 30, null);
    }
}
