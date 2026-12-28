package c;

/* renamed from: c.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class RunnableC0937i implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12215a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f12216b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12217c;

    public RunnableC0937i(c.C0922a0 c0922a0, int i9, java.lang.String str) {
        this.f12217c = c0922a0;
        this.f12215a = i9;
        this.f12216b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView webView;
        c.C0922a0 c0922a0 = this.f12217c;
        int i9 = this.f12215a;
        synchronized (c0922a0) {
            webView = (android.webkit.WebView) c0922a0.f12176d.get(java.lang.Integer.valueOf(i9));
        }
        if (webView == null) {
            this.f12217c.f(this.f12215a, "OnCaptureScreenshotFailure", "WebView is unavailable");
            return;
        }
        if (!this.f12217c.f12178f.add(java.lang.Integer.valueOf(this.f12215a))) {
            this.f12217c.f(this.f12215a, "OnCaptureScreenshotFailure", "Screenshot capture is already in progress");
        } else if (c.C0922a0.f12172l == 0 || android.os.Build.VERSION.SDK_INT < 26) {
            this.f12217c.e(this.f12215a, this.f12216b, webView);
        } else {
            c.C0922a0.G(this.f12217c, this.f12215a, this.f12216b, webView);
        }
    }
}
