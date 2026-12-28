package c;

/* renamed from: c.J, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0918J implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12106a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12107b;

    public RunnableC0918J(c.C0922a0 c0922a0, int i9) {
        this.f12107b = c0922a0;
        this.f12106a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12107b;
        int i9 = this.f12106a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        a.e1 P8 = this.f12107b.P(this.f12106a);
        if (P8 != null) {
            P8.f6501d = false;
            P8.f6502e = false;
        }
        if (webView != null) {
            try {
                this.f12107b.f12176d.remove(java.lang.Integer.valueOf(this.f12106a));
                this.f12107b.f12174b.removeView(webView);
                webView.destroy();
            } catch (java.lang.Throwable th) {
                try {
                    this.f12107b.E(this.f12106a, "@close()", th);
                    this.f12107b.f12177e.remove(java.lang.Integer.valueOf(this.f12106a));
                    c.C0922a0.F(this.f12107b);
                    if (this.f12107b.f12176d.isEmpty()) {
                        this.f12107b.f12179g = null;
                    }
                } finally {
                    this.f12107b.f12177e.remove(java.lang.Integer.valueOf(this.f12106a));
                    c.C0922a0.F(this.f12107b);
                    if (this.f12107b.f12176d.isEmpty()) {
                        this.f12107b.f12179g = null;
                    }
                }
            }
        }
    }
}
