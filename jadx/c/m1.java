package c;

import android.content.Intent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m1 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9244a;

    public m1(C0589h c0589h) {
        this.f9244a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        UnityWebViewActivity.s("execute intent", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        if (intExtra < 0) {
            return null;
        }
        UnityWebViewActivity unityWebViewActivity = this.f9244a.f9219a;
        unityWebViewActivity.i(intExtra, null);
        WebView webView = (WebView) unityWebViewActivity.f12373b.get(Integer.valueOf(intExtra));
        if (webView != null) {
            try {
                unityWebViewActivity.f12373b.remove(Integer.valueOf(intExtra));
                ((FrameLayout) webView.getParent()).removeView(webView);
                webView.destroy();
            } catch (Throwable th) {
                unityWebViewActivity.l(intExtra, "@_close()", th);
            }
        }
        return null;
    }
}
