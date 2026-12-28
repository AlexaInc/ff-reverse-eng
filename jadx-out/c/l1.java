package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l1 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12232a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f12233b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12234c;

    public l1(c.C0922a0 c0922a0, int i9, java.lang.String str) {
        this.f12234c = c0922a0;
        this.f12232a = i9;
        this.f12233b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12234c;
        int i9 = this.f12232a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView == null || webView.getSettings() == null) {
            return;
        }
        webView.getSettings().setUserAgentString(this.f12233b);
    }
}
