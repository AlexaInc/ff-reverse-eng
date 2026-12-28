package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9193a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9194b;

    public b1(C0576a0 c0576a0, int i5) {
        this.f9194b = c0576a0;
        this.f9193a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9194b;
        int i5 = this.f9193a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView == null || !webView.canGoForward()) {
            return;
        }
        try {
            webView.goForward();
        } catch (Throwable th) {
            this.f9194b.E(this.f9193a, "@_goForward()", th);
        }
    }
}
