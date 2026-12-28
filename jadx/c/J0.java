package c;

import android.content.Intent;
import android.webkit.WebView;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class J0 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9116a;

    public J0(C0589h c0589h) {
        this.f9116a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        boolean z5;
        WebView webView;
        UnityWebViewActivity.s("execute intent", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        if (intExtra >= 0 && (webView = (WebView) this.f9116a.f9219a.f12373b.get(Integer.valueOf(intExtra))) != null) {
            try {
                z5 = webView.canGoBack();
            } catch (Throwable th) {
                this.f9116a.f9219a.l(intExtra, "@canGoBackward()", th);
            }
            return this.f9116a.f9219a.c(intExtra, "CanGoBackwardResult", z5 + "");
        }
        z5 = false;
        return this.f9116a.f9219a.c(intExtra, "CanGoBackwardResult", z5 + "");
    }
}
