package com.beetalk.sdk.networking;

import android.webkit.WebView;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w {
    public static final void c(final WebView webView, final String str, final Function1 function1) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(function1, "callback");
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.networking.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                s7.p d5;
                d5 = w.d(str);
                return d5;
            }
        }).l(new c1.g() { // from class: com.beetalk.sdk.networking.v
            @Override // c1.g
            public final Object a(c1.i iVar) {
                Void e5;
                e5 = w.e(webView, function1, iVar);
                return e5;
            }
        }, c1.i.f9285k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s7.p d(String str) {
        Intrinsics.checkNotNullParameter(str, "$url");
        return s7.p.a(m.f10377a.e(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void e(WebView webView, Function1 function1, c1.i iVar) {
        Intrinsics.checkNotNullParameter(webView, "$this_loadUrlWithAutoSwitch");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        Object v5 = iVar.v();
        Intrinsics.checkNotNullExpressionValue(v5, "getResult(...)");
        Object i5 = ((s7.p) v5).i();
        if (s7.p.d(i5) != null) {
            return (Void) function1.invoke(Boolean.FALSE);
        }
        webView.loadUrl((String) i5);
        return (Void) function1.invoke(Boolean.TRUE);
    }
}
