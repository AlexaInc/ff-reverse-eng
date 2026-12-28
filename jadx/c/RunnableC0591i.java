package c;

import android.os.Build;
import android.webkit.WebView;

/* renamed from: c.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0591i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9225c;

    public RunnableC0591i(C0576a0 c0576a0, int i5, String str) {
        this.f9225c = c0576a0;
        this.f9223a = i5;
        this.f9224b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9225c;
        int i5 = this.f9223a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView == null) {
            this.f9225c.f(this.f9223a, "OnCaptureScreenshotFailure", "WebView is unavailable");
            return;
        }
        if (!this.f9225c.f9186f.add(Integer.valueOf(this.f9223a))) {
            this.f9225c.f(this.f9223a, "OnCaptureScreenshotFailure", "Screenshot capture is already in progress");
        } else if (C0576a0.f9180l == 0 || Build.VERSION.SDK_INT < 26) {
            this.f9225c.e(this.f9223a, this.f9224b, webView);
        } else {
            C0576a0.G(this.f9225c, this.f9223a, this.f9224b, webView);
        }
    }
}
