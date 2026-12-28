package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9230a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9231b;

    public j1(C0576a0 c0576a0, int i5) {
        this.f9231b = c0576a0;
        this.f9230a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9231b;
        int i5 = this.f9230a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        this.f9231b.f(this.f9230a, "OnGetUserAgentString", webView != null ? webView.getSettings().getUserAgentString() : "");
    }
}
