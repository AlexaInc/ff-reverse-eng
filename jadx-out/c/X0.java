package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class X0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12159a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12160b;

    public X0(c.C0922a0 c0922a0, int i9) {
        this.f12160b = c0922a0;
        this.f12159a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        boolean canGoForward;
        c.C0922a0 c0922a0 = this.f12160b;
        int i9 = this.f12159a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView != null) {
            try {
                canGoForward = webView.canGoForward();
            } catch (java.lang.Throwable th) {
                this.f12160b.E(this.f12159a, "@canGoForward()", th);
            }
            this.f12160b.f(this.f12159a, "CanGoForwardResult", canGoForward + "");
        }
        canGoForward = false;
        this.f12160b.f(this.f12159a, "CanGoForwardResult", canGoForward + "");
    }
}
