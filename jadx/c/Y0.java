package c;

import android.content.Intent;
import android.webkit.WebView;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Y0 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9171a;

    public Y0(C0589h c0589h) {
        this.f9171a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        WebView webView;
        UnityWebViewActivity.s("execute intent", intent);
        String stringExtra = intent.getStringExtra("ua");
        int intExtra = intent.getIntExtra("web_view_id", -1);
        if (intExtra < 0 || (webView = (WebView) this.f9171a.f9219a.f12373b.get(Integer.valueOf(intExtra))) == null) {
            return null;
        }
        try {
            if (webView.getSettings() == null) {
                return null;
            }
            webView.getSettings().setUserAgentString(stringExtra);
            return null;
        } catch (Throwable th) {
            this.f9171a.f9219a.l(intExtra, "@setUserAgentString()", th);
            return null;
        }
    }
}
