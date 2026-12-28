package c;

import android.content.Intent;
import android.webkit.WebView;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0577b extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9191a;

    public C0577b(C0589h c0589h) {
        this.f9191a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        UnityWebViewActivity.s("execute intent", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        if (intExtra < 0) {
            return null;
        }
        UnityWebViewActivity unityWebViewActivity = this.f9191a.f9219a;
        WebView webView = (WebView) unityWebViewActivity.f12373b.get(Integer.valueOf(intExtra));
        if (webView != null) {
            try {
                webView.reload();
            } catch (Throwable th) {
                unityWebViewActivity.l(intExtra, "@_reload()", th);
            }
        }
        return null;
    }
}
