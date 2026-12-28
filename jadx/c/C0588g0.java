package c;

import android.util.Log;
import android.webkit.JavascriptInterface;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.g0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0588g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9216a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9217b;

    public C0588g0(UnityWebViewActivity unityWebViewActivity, int i5) {
        this.f9217b = unityWebViewActivity;
        this.f9216a = i5;
    }

    @JavascriptInterface
    public void on_HTML5_Video_Ended() {
        this.f9217b.runOnUiThread(new RunnableC0584e0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JavascriptInterface
    public void postMessage(String str) {
        UnityWebViewActivity unityWebViewActivity;
        Q q5;
        String str2 = "UWVActivity";
        try {
            unityWebViewActivity = this.f9217b;
            boolean z5 = UnityWebViewActivity.f12369w;
            q5 = unityWebViewActivity.f12372a;
        } catch (Throwable th) {
            Log.e(str2, "postMessage: tryHandlePermissionMessage", th);
        }
        if (q5 != null) {
            str2 = str2;
            if (!q5.f9152e) {
                if (str != null) {
                    str2 = str2;
                    if (str.contains("RequestPermission")) {
                        Log.i("UWVActivity", "postMessage: skip tryHandlePermissionMessage because permission request processing is disabled, webViewId=" + this.f9216a);
                        str2 = str2;
                    }
                }
                UnityWebViewActivity unityWebViewActivity2 = this.f9217b;
                int i5 = this.f9216a;
                boolean z6 = UnityWebViewActivity.f12369w;
                unityWebViewActivity2.o(unityWebViewActivity2.c(i5, "OnJavaScriptPostMessage", str));
            }
        }
        boolean u5 = UnityWebViewActivity.u(unityWebViewActivity, this.f9216a, str);
        str2 = u5;
        if (u5 != 0) {
            return;
        }
        UnityWebViewActivity unityWebViewActivity22 = this.f9217b;
        int i52 = this.f9216a;
        boolean z62 = UnityWebViewActivity.f12369w;
        unityWebViewActivity22.o(unityWebViewActivity22.c(i52, "OnJavaScriptPostMessage", str));
    }
}
