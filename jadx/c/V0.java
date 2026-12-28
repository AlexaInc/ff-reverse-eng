package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class V0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9159a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9160b;

    public V0(C0576a0 c0576a0, int i5) {
        this.f9160b = c0576a0;
        this.f9159a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        boolean canGoBack;
        C0576a0 c0576a0 = this.f9160b;
        int i5 = this.f9159a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView != null) {
            try {
                canGoBack = webView.canGoBack();
            } catch (Throwable th) {
                this.f9160b.E(this.f9159a, "@canGoBackward()", th);
            }
            this.f9160b.f(this.f9159a, "CanGoBackwardResult", canGoBack + "");
        }
        canGoBack = false;
        this.f9160b.f(this.f9159a, "CanGoBackwardResult", canGoBack + "");
    }
}
