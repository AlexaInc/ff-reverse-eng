package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b1 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12185a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12186b;

    public b1(c.C0922a0 c0922a0, int i9) {
        this.f12186b = c0922a0;
        this.f12185a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12186b;
        int i9 = this.f12185a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView == null || !webView.canGoForward()) {
            return;
        }
        try {
            webView.goForward();
        } catch (java.lang.Throwable th) {
            this.f12186b.E(this.f12185a, "@_goForward()", th);
        }
    }
}
