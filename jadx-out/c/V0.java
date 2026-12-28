package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class V0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12151a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12152b;

    public V0(c.C0922a0 c0922a0, int i9) {
        this.f12152b = c0922a0;
        this.f12151a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        boolean canGoBack;
        c.C0922a0 c0922a0 = this.f12152b;
        int i9 = this.f12151a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView != null) {
            try {
                canGoBack = webView.canGoBack();
            } catch (java.lang.Throwable th) {
                this.f12152b.E(this.f12151a, "@canGoBackward()", th);
            }
            this.f12152b.f(this.f12151a, "CanGoBackwardResult", canGoBack + "");
        }
        canGoBack = false;
        this.f12152b.f(this.f12151a, "CanGoBackwardResult", canGoBack + "");
    }
}
