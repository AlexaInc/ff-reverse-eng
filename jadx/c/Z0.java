package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class Z0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9172a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9173b;

    public Z0(C0576a0 c0576a0, int i5) {
        this.f9173b = c0576a0;
        this.f9172a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9173b;
        int i5 = this.f9172a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView == null || !webView.canGoBack()) {
            return;
        }
        try {
            webView.goBack();
        } catch (Throwable th) {
            this.f9173b.E(this.f9172a, "@goBackward()", th);
        }
    }
}
