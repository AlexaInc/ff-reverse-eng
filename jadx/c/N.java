package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9123b;

    public N(C0576a0 c0576a0, int i5) {
        this.f9123b = c0576a0;
        this.f9122a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9123b;
        int i5 = this.f9122a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView != null) {
            try {
                webView.reload();
            } catch (Throwable th) {
                this.f9123b.E(this.f9122a, "@reload()", th);
            }
        }
    }
}
