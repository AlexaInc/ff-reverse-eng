package c;

/* renamed from: c.L, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0920L implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12110a;

    public RunnableC0920L(c.C0922a0 c0922a0) {
        this.f12110a = c0922a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        if (this.f12110a.f12176d.size() > 0) {
            for (java.lang.Integer num : this.f12110a.f12176d.keySet()) {
                c.C0922a0 c0922a0 = this.f12110a;
                num.getClass();
                synchronized (c0922a0) {
                    webView = (android.webkit.WebView) c0922a0.f12176d.get(num);
                }
                if (webView != null) {
                    try {
                        this.f12110a.f12174b.removeView(webView);
                        webView.destroy();
                    } catch (java.lang.Throwable th) {
                        this.f12110a.E(num.intValue(), "@closeAll(): " + num, th);
                    }
                }
            }
        }
        this.f12110a.f12176d.clear();
        this.f12110a.f12177e.clear();
        c.C0922a0.F(this.f12110a);
        this.f12110a.f12179g = null;
    }
}
