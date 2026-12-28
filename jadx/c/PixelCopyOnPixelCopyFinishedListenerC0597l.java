package c;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import android.webkit.WebView;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PixelCopyOnPixelCopyFinishedListenerC0597l implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9235b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bitmap f9236c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebView f9237d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9238e;

    public PixelCopyOnPixelCopyFinishedListenerC0597l(UnityWebViewActivity unityWebViewActivity, int i5, String str, Bitmap bitmap, WebView webView) {
        this.f9238e = unityWebViewActivity;
        this.f9234a = i5;
        this.f9235b = str;
        this.f9236c = bitmap;
        this.f9237d = webView;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i5) {
        Bitmap bitmap;
        try {
            if (i5 == 0) {
                UnityWebViewActivity unityWebViewActivity = this.f9238e;
                int i6 = this.f9234a;
                String str = this.f9235b;
                Bitmap bitmap2 = this.f9236c;
                boolean z5 = UnityWebViewActivity.f12369w;
                unityWebViewActivity.j(i6, unityWebViewActivity.c(i6, "OnCaptureScreenshotSuccess", unityWebViewActivity.g(str, bitmap2)));
            } else {
                boolean z6 = UnityWebViewActivity.f12369w;
                this.f9238e.k(this.f9234a, "@captureScreenshot(): PixelCopy failed with " + i5 + ", falling back to View.draw");
                UnityWebViewActivity unityWebViewActivity2 = this.f9238e;
                int i7 = this.f9234a;
                unityWebViewActivity2.j(i7, unityWebViewActivity2.b(i7, this.f9235b, this.f9237d));
            }
            if (bitmap.isRecycled()) {
                return;
            }
            this.f9236c.recycle();
        } catch (Throwable th) {
            try {
                UnityWebViewActivity unityWebViewActivity3 = this.f9238e;
                int i8 = this.f9234a;
                String simpleName = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                boolean z7 = UnityWebViewActivity.f12369w;
                unityWebViewActivity3.j(i8, unityWebViewActivity3.c(i8, "OnCaptureScreenshotFailure", simpleName));
                if (this.f9236c.isRecycled()) {
                    return;
                }
                this.f9236c.recycle();
            } finally {
                if (!this.f9236c.isRecycled()) {
                    this.f9236c.recycle();
                }
            }
        }
    }
}
