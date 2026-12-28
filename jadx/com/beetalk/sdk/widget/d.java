package com.beetalk.sdk.widget;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.beetalk.sdk.networking.h;
import com.google.gson.Gson;
import g2.o;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final WebView f10924a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10925b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10926c;

    /* renamed from: d, reason: collision with root package name */
    private String f10927d;

    public d(@NotNull WebView webView, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(webView, "webViewCore");
        Intrinsics.checkNotNullParameter(str, "callbackFunctionName");
        Intrinsics.checkNotNullParameter(str2, "messageId");
        this.f10924a = webView;
        this.f10925b = str;
        this.f10926c = str2;
        this.f10927d = "true";
    }

    public static /* synthetic */ void c(d dVar, Object obj, ValueCallback valueCallback, int i5, Object obj2) {
        if ((i5 & 2) != 0) {
            valueCallback = null;
        }
        dVar.b(obj, valueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(d dVar, String str, ValueCallback valueCallback) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(str, "$script");
        dVar.f10924a.evaluateJavascript(str, valueCallback);
        return Unit.a;
    }

    private final String e(Object obj) {
        if (obj instanceof String) {
            return "'" + StringsKt.F((String) obj, "'", "\\'", false, 4, (Object) null) + "'";
        }
        if (obj instanceof Number ? true : obj instanceof Boolean) {
            return obj.toString();
        }
        Gson gson = h.f10358f;
        String json = gson.toJson(gson.toJson(obj));
        Intrinsics.c(json);
        return json;
    }

    public final void b(Object obj, final ValueCallback valueCallback) {
        Intrinsics.checkNotNullParameter(obj, "result");
        if (this.f10925b.length() == 0) {
            return;
        }
        String e5 = e(obj);
        String str = "'" + StringsKt.F(this.f10926c, "'", "\\'", false, 4, (Object) null) + "'";
        final String j5 = StringsKt.j("\n            if (" + this.f10927d + ") {\n                " + this.f10925b + "(" + str + ", " + e5 + ");\n            }\n        ");
        o.f18891j.g(new Callable() { // from class: com.beetalk.sdk.widget.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Unit d5;
                d5 = d.d(d.this, j5, valueCallback);
                return d5;
            }
        }, o.f18894m);
    }
}
