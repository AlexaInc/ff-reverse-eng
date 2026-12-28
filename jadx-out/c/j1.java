package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class j1 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12222a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12223b;

    public j1(c.C0922a0 c0922a0, int i9) {
        this.f12223b = c0922a0;
        this.f12222a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12223b;
        int i9 = this.f12222a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        this.f12223b.f(this.f12222a, "OnGetUserAgentString", webView != null ? webView.getSettings().getUserAgentString() : "");
    }
}
