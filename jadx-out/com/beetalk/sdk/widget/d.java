package com.beetalk.sdk.widget;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final android.webkit.WebView f14007a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f14008b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f14009c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.String f14010d;

    public d(@org.jetbrains.annotations.NotNull android.webkit.WebView webViewCore, @org.jetbrains.annotations.NotNull java.lang.String callbackFunctionName, @org.jetbrains.annotations.NotNull java.lang.String messageId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webViewCore, "webViewCore");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callbackFunctionName, "callbackFunctionName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(messageId, "messageId");
        this.f14007a = webViewCore;
        this.f14008b = callbackFunctionName;
        this.f14009c = messageId;
        this.f14010d = "true";
    }

    public static /* synthetic */ void c(com.beetalk.sdk.widget.d dVar, java.lang.Object obj, android.webkit.ValueCallback valueCallback, int i9, java.lang.Object obj2) {
        if ((i9 & 2) != 0) {
            valueCallback = null;
        }
        dVar.b(obj, valueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit d(com.beetalk.sdk.widget.d this$0, java.lang.String script, android.webkit.ValueCallback valueCallback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(script, "$script");
        this$0.f14007a.evaluateJavascript(script, valueCallback);
        return kotlin.Unit.f27331a;
    }

    private final java.lang.String e(java.lang.Object obj) {
        if (obj instanceof java.lang.String) {
            return "'" + kotlin.text.StringsKt.F((java.lang.String) obj, "'", "\\'", false, 4, null) + "'";
        }
        if (obj instanceof java.lang.Number ? true : obj instanceof java.lang.Boolean) {
            return obj.toString();
        }
        com.google.gson.Gson gson = com.beetalk.sdk.networking.h.f13441f;
        java.lang.String json = gson.toJson(gson.toJson(obj));
        kotlin.jvm.internal.Intrinsics.c(json);
        return json;
    }

    public final void b(java.lang.Object result, final android.webkit.ValueCallback valueCallback) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
        if (this.f14008b.length() == 0) {
            return;
        }
        java.lang.String e9 = e(result);
        java.lang.String str = "'" + kotlin.text.StringsKt.F(this.f14009c, "'", "\\'", false, 4, null) + "'";
        final java.lang.String j9 = kotlin.text.StringsKt.j("\n            if (" + this.f14010d + ") {\n                " + this.f14008b + "(" + str + ", " + e9 + ");\n            }\n        ");
        g2.o.f24091j.g(new java.util.concurrent.Callable() { // from class: com.beetalk.sdk.widget.b
            @Override // java.util.concurrent.Callable
            public final java.lang.Object call() {
                kotlin.Unit d9;
                d9 = com.beetalk.sdk.widget.d.d(com.beetalk.sdk.widget.d.this, j9, valueCallback);
                return d9;
            }
        }, g2.o.f24094m);
    }
}
