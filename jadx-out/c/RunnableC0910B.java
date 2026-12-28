package c;

/* renamed from: c.B, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0910B implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12065a;

    public RunnableC0910B(c.C0922a0 c0922a0) {
        this.f12065a = c0922a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        java.util.Iterator it = this.f12065a.f12176d.entrySet().iterator();
        while (it.hasNext()) {
            android.webkit.WebView webView = (android.webkit.WebView) ((java.util.Map.Entry) it.next()).getValue();
            if (webView != null) {
                try {
                    webView.destroy();
                } catch (java.lang.Throwable unused) {
                }
            }
        }
        this.f12065a.f12176d.clear();
        this.f12065a.f12177e.clear();
        this.f12065a.f12178f.clear();
        c.C0922a0 c0922a0 = this.f12065a;
        c0922a0.f12174b = null;
        c0922a0.f12173a = null;
        c0922a0.f12181i = null;
    }
}
