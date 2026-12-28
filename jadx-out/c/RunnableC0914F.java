package c;

/* renamed from: c.F, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0914F implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12081a;

    public RunnableC0914F(c.C0922a0 c0922a0) {
        this.f12081a = c0922a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        for (java.util.Map.Entry entry : this.f12081a.f12176d.entrySet()) {
            android.webkit.WebView webView = (android.webkit.WebView) entry.getValue();
            c.C0922a0 c0922a0 = this.f12081a;
            java.lang.Integer num = (java.lang.Integer) entry.getKey();
            num.getClass();
            synchronized (c0922a0) {
                e1Var = (a.e1) c0922a0.f12177e.get(num);
            }
            if (webView != null && e1Var != null && !e1Var.f6502e) {
                try {
                    webView.onPause();
                    webView.pauseTimers();
                } catch (java.lang.Throwable th) {
                    this.f12081a.E(((java.lang.Integer) entry.getKey()).intValue(), "@onUnityPlayerActivityStop(): " + entry.getKey(), th);
                }
            }
        }
    }
}
