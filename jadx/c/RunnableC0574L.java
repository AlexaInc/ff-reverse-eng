package c;

import android.webkit.WebView;

/* renamed from: c.L, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0574L implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9118a;

    public RunnableC0574L(C0576a0 c0576a0) {
        this.f9118a = c0576a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        if (this.f9118a.f9184d.size() > 0) {
            for (Integer num : this.f9118a.f9184d.keySet()) {
                C0576a0 c0576a0 = this.f9118a;
                num.getClass();
                synchronized (c0576a0) {
                    webView = (WebView) c0576a0.f9184d.get(num);
                }
                if (webView != null) {
                    try {
                        this.f9118a.f9182b.removeView(webView);
                        webView.destroy();
                    } catch (Throwable th) {
                        this.f9118a.E(num.intValue(), "@closeAll(): " + num, th);
                    }
                }
            }
        }
        this.f9118a.f9184d.clear();
        this.f9118a.f9185e.clear();
        C0576a0.F(this.f9118a);
        this.f9118a.f9187g = null;
    }
}
