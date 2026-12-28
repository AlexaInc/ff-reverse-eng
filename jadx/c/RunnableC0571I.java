package c;

import a.C0430c;
import android.util.Log;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0571I implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9105a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9106b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f9107c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9108d;

    public RunnableC0571I(UnityWebViewActivity unityWebViewActivity, int i5, String str, boolean z5) {
        this.f9108d = unityWebViewActivity;
        this.f9105a = i5;
        this.f9106b = str;
        this.f9107c = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityWebViewActivity unityWebViewActivity = this.f9108d;
        int i5 = this.f9105a;
        String str = this.f9106b;
        boolean z5 = this.f9107c;
        boolean z6 = UnityWebViewActivity.f12369w;
        unityWebViewActivity.getClass();
        try {
            C0430c c0430c = new C0430c();
            c0430c.webViewId = i5;
            c0430c.code = "nativePromiseThen(" + UnityWebViewActivity.v(str) + ", " + z5 + ", false);";
            c0430c.callback = "";
            c0430c.id = "";
            if (unityWebViewActivity.d(c0430c) != null) {
                Log.w("UWVActivity", "returnPermissionToJavaScript: runJavaScript failed for webViewId=" + i5);
            }
        } catch (Throwable th) {
            Log.e("UWVActivity", "returnPermissionToJavaScript", th);
        }
    }
}
