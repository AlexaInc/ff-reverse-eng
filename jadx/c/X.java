package c;

import android.webkit.JavascriptInterface;
import com.garena.unity.webview.WebViewManager;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final int f9165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9166b;

    public X(C0576a0 c0576a0, int i5) {
        this.f9166b = c0576a0;
        this.f9165a = i5;
    }

    @JavascriptInterface
    public void on_HTML5_Video_Ended() {
        WebViewManager.RunOnUiThread(new V(this));
    }

    @JavascriptInterface
    public void postMessage(String str) {
        this.f9166b.f(this.f9165a, "OnJavaScriptPostMessage", str);
    }
}
