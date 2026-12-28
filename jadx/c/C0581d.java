package c;

import android.content.Intent;
import android.webkit.WebView;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0581d extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9197a;

    public C0581d(C0589h c0589h) {
        this.f9197a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        UnityWebViewActivity.s("execute intent", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        String stringExtra = intent.getStringExtra("redirect_url");
        if (intExtra < 0 || stringExtra == null) {
            return null;
        }
        UnityWebViewActivity unityWebViewActivity = this.f9197a.f9219a;
        WebView webView = (WebView) unityWebViewActivity.f12373b.get(Integer.valueOf(intExtra));
        if (webView == null) {
            return null;
        }
        try {
            a.e1 a5 = unityWebViewActivity.a(intExtra);
            if (a5 != null) {
                a5.f3704f = true;
                a5.f3705g = 0.0d;
                a5.f3706h = stringExtra;
                unityWebViewActivity.i(intExtra, a5);
            }
            webView.loadUrl(stringExtra);
            return null;
        } catch (Throwable th) {
            unityWebViewActivity.l(intExtra, "@_redirectTo()", th);
            return null;
        }
    }
}
