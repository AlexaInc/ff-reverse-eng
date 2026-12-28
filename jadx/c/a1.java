package c;

import android.content.Intent;
import android.webkit.WebView;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a1 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9190a;

    public a1(C0589h c0589h) {
        this.f9190a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        WebView webView;
        UnityWebViewActivity.s("execute intent", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        String str = "";
        if (intExtra >= 0 && (webView = (WebView) this.f9190a.f9219a.f12373b.get(Integer.valueOf(intExtra))) != null) {
            try {
                str = webView.getUrl();
                a.e1 a5 = this.f9190a.f9219a.a(intExtra);
                if (a5 != null) {
                    a5.f3706h = str;
                    this.f9190a.f9219a.f12375d.put(Integer.valueOf(intExtra), a5);
                }
            } catch (Throwable th) {
                this.f9190a.f9219a.l(intExtra, "@fetchWebViewURL()", th);
            }
        }
        return this.f9190a.f9219a.c(intExtra, "OnFetchWebViewURLResult", str);
    }
}
