package c;

import android.webkit.WebView;

/* renamed from: c.J, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0572J implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9114a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9115b;

    public RunnableC0572J(C0576a0 c0576a0, int i5) {
        this.f9115b = c0576a0;
        this.f9114a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9115b;
        int i5 = this.f9114a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        a.e1 P5 = this.f9115b.P(this.f9114a);
        if (P5 != null) {
            P5.f3702d = false;
            P5.f3703e = false;
        }
        if (webView != null) {
            try {
                this.f9115b.f9184d.remove(Integer.valueOf(this.f9114a));
                this.f9115b.f9182b.removeView(webView);
                webView.destroy();
            } catch (Throwable th) {
                try {
                    this.f9115b.E(this.f9114a, "@close()", th);
                    this.f9115b.f9185e.remove(Integer.valueOf(this.f9114a));
                    C0576a0.F(this.f9115b);
                    if (this.f9115b.f9184d.isEmpty()) {
                        this.f9115b.f9187g = null;
                    }
                } finally {
                    this.f9115b.f9185e.remove(Integer.valueOf(this.f9114a));
                    C0576a0.F(this.f9115b);
                    if (this.f9115b.f9184d.isEmpty()) {
                        this.f9115b.f9187g = null;
                    }
                }
            }
        }
    }
}
