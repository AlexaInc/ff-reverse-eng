package c;

import android.content.Intent;
import android.webkit.WebView;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Q0 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9153a;

    public Q0(C0589h c0589h) {
        this.f9153a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        WebView webView;
        UnityWebViewActivity.s("execute intent", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        if (intExtra < 0 || (webView = (WebView) this.f9153a.f9219a.f12373b.get(Integer.valueOf(intExtra))) == null) {
            return null;
        }
        try {
            webView.goForward();
            return null;
        } catch (Throwable th) {
            this.f9153a.f9219a.l(intExtra, "@goForward()", th);
            return null;
        }
    }
}
