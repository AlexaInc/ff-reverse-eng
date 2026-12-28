package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9168b;

    public X0(C0576a0 c0576a0, int i5) {
        this.f9168b = c0576a0;
        this.f9167a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        boolean canGoForward;
        C0576a0 c0576a0 = this.f9168b;
        int i5 = this.f9167a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView != null) {
            try {
                canGoForward = webView.canGoForward();
            } catch (Throwable th) {
                this.f9168b.E(this.f9167a, "@canGoForward()", th);
            }
            this.f9168b.f(this.f9167a, "CanGoForwardResult", canGoForward + "");
        }
        canGoForward = false;
        this.f9168b.f(this.f9167a, "CanGoForwardResult", canGoForward + "");
    }
}
