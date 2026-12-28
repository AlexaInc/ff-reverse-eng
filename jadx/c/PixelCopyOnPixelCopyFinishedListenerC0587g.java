package c;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.webkit.WebView;

/* renamed from: c.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PixelCopyOnPixelCopyFinishedListenerC0587g implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9212b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f9213c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f9214d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9215e;

    public PixelCopyOnPixelCopyFinishedListenerC0587g(C0576a0 c0576a0, int i5, String str, Bitmap bitmap, WebView webView) {
        this.f9215e = c0576a0;
        this.f9211a = i5;
        this.f9212b = str;
        this.f9213c = bitmap;
        this.f9214d = webView;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i5) {
        Bitmap bitmap;
        try {
            if (i5 == 0) {
                C0576a0 c0576a0 = this.f9215e;
                int i6 = this.f9211a;
                String a5 = c0576a0.a(this.f9212b, this.f9213c);
                if (c0576a0.f9186f.remove(Integer.valueOf(i6))) {
                    c0576a0.f(i6, "OnCaptureScreenshotSuccess", a5);
                }
            } else {
                this.f9215e.M(this.f9211a, "@captureScreenshot(): PixelCopy failed with " + i5 + ", falling back to View.draw");
                this.f9215e.e(this.f9211a, this.f9212b, this.f9214d);
            }
            if (bitmap.isRecycled()) {
                return;
            }
            this.f9213c.recycle();
        } catch (Throwable th) {
            try {
                C0576a0 c0576a02 = this.f9215e;
                int i7 = this.f9211a;
                String simpleName = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                if (c0576a02.f9186f.remove(Integer.valueOf(i7))) {
                    c0576a02.f(i7, "OnCaptureScreenshotFailure", simpleName);
                }
                if (this.f9213c.isRecycled()) {
                    return;
                }
                this.f9213c.recycle();
            } finally {
                if (!this.f9213c.isRecycled()) {
                    this.f9213c.recycle();
                }
            }
        }
    }
}
