package com.beetalk.sdk.exts;

import android.webkit.WebView;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    @Metadata
    static final class a extends G7.n implements Function1<Map.Entry<? extends String, ? extends String>, CharSequence> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f10239b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.f10239b = str;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "it");
            return URLEncoder.encode((String) entry.getKey(), this.f10239b) + "=" + URLEncoder.encode((String) entry.getValue(), this.f10239b);
        }
    }

    public static final void a(WebView webView, com.beetalk.sdk.widget.e eVar) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(eVar, "jsInterface");
        webView.addJavascriptInterface(eVar, eVar.getName());
    }

    public static final String b(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return CollectionsKt.V(map.entrySet(), "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new a(StandardCharsets.UTF_8.name()), 30, (Object) null);
    }
}
