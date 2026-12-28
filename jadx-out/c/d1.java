package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d1 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12191a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12192b;

    public d1(c.C0922a0 c0922a0, int i9) {
        this.f12192b = c0922a0;
        this.f12191a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12192b;
        int i9 = this.f12191a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView == null) {
            return;
        }
        java.lang.String url = webView.getUrl();
        a.e1 P8 = this.f12192b.P(this.f12191a);
        if (P8 != null) {
            P8.f6505h = url;
            this.f12192b.f12177e.put(java.lang.Integer.valueOf(this.f12191a), P8);
        }
        this.f12192b.f(this.f12191a, "OnFetchWebViewURLResult", webView.getUrl());
    }
}
