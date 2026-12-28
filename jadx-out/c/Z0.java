package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class Z0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12164a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12165b;

    public Z0(c.C0922a0 c0922a0, int i9) {
        this.f12165b = c0922a0;
        this.f12164a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12165b;
        int i9 = this.f12164a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView == null || !webView.canGoBack()) {
            return;
        }
        try {
            webView.goBack();
        } catch (java.lang.Throwable th) {
            this.f12165b.E(this.f12164a, "@goBackward()", th);
        }
    }
}
