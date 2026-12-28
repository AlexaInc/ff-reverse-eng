package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class N implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12114a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12115b;

    public N(c.C0922a0 c0922a0, int i9) {
        this.f12115b = c0922a0;
        this.f12114a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12115b;
        int i9 = this.f12114a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView != null) {
            try {
                webView.reload();
            } catch (java.lang.Throwable th) {
                this.f12115b.E(this.f12114a, "@reload()", th);
            }
        }
    }
}
