package c;

/* renamed from: c.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class PixelCopyOnPixelCopyFinishedListenerC0933g implements android.view.PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12203a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f12204b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Bitmap f12205c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.webkit.WebView f12206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12207e;

    public PixelCopyOnPixelCopyFinishedListenerC0933g(c.C0922a0 c0922a0, int i9, java.lang.String str, android.graphics.Bitmap bitmap, android.webkit.WebView webView) {
        this.f12207e = c0922a0;
        this.f12203a = i9;
        this.f12204b = str;
        this.f12205c = bitmap;
        this.f12206d = webView;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i9) {
        android.graphics.Bitmap bitmap;
        try {
            if (i9 == 0) {
                c.C0922a0 c0922a0 = this.f12207e;
                int i10 = this.f12203a;
                java.lang.String a9 = c0922a0.a(this.f12204b, this.f12205c);
                if (c0922a0.f12178f.remove(java.lang.Integer.valueOf(i10))) {
                    c0922a0.f(i10, "OnCaptureScreenshotSuccess", a9);
                }
            } else {
                this.f12207e.M(this.f12203a, "@captureScreenshot(): PixelCopy failed with " + i9 + ", falling back to View.draw");
                this.f12207e.e(this.f12203a, this.f12204b, this.f12206d);
            }
            if (bitmap.isRecycled()) {
                return;
            }
            this.f12205c.recycle();
        } catch (java.lang.Throwable th) {
            try {
                c.C0922a0 c0922a02 = this.f12207e;
                int i11 = this.f12203a;
                java.lang.String simpleName = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                if (c0922a02.f12178f.remove(java.lang.Integer.valueOf(i11))) {
                    c0922a02.f(i11, "OnCaptureScreenshotFailure", simpleName);
                }
                if (this.f12205c.isRecycled()) {
                    return;
                }
                this.f12205c.recycle();
            } finally {
                if (!this.f12205c.isRecycled()) {
                    this.f12205c.recycle();
                }
            }
        }
    }
}
