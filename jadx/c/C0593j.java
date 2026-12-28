package c;

import a.C0430c;
import a.C0431e;
import android.webkit.ValueCallback;
import com.garena.unity.webview.UnityWebViewActivity;
import com.google.gson.Gson;

/* renamed from: c.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0593j implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0430c f9228a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9229b;

    public C0593j(UnityWebViewActivity unityWebViewActivity, C0430c c0430c) {
        this.f9229b = unityWebViewActivity;
        this.f9228a = c0430c;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        String str = (String) obj;
        try {
            String str2 = this.f9228a.callback;
            if (str2 == null || str2.length() <= 0) {
                return;
            }
            boolean z5 = UnityWebViewActivity.f12369w;
            this.f9229b.k(this.f9228a.webViewId, "@evaluateJavascript.ValueCallback(): " + str);
            UnityWebViewActivity unityWebViewActivity = this.f9229b;
            C0430c c0430c = this.f9228a;
            int i5 = c0430c.webViewId;
            String str3 = c0430c.callback;
            String str4 = c0430c.id;
            Gson gson = unityWebViewActivity.f12377f;
            C0431e c0431e = new C0431e();
            c0431e.value = str;
            c0431e.callback = str3;
            c0431e.id = str4;
            unityWebViewActivity.o(unityWebViewActivity.c(i5, "OnJavaScriptResult", gson.toJson(c0431e)));
        } catch (Throwable th) {
            UnityWebViewActivity unityWebViewActivity2 = this.f9229b;
            int i6 = this.f9228a.webViewId;
            boolean z6 = UnityWebViewActivity.f12369w;
            a.e1 a5 = unityWebViewActivity2.a(i6);
            if (a5 != null && a5.f3708j) {
                unityWebViewActivity2.l(i6, "@evaluateJavascript.ValueCallback()", th);
            }
            UnityWebViewActivity unityWebViewActivity3 = this.f9229b;
            int i7 = this.f9228a.webViewId;
            String message = th.getMessage();
            C0430c c0430c2 = this.f9228a;
            String str5 = c0430c2.callback;
            String str6 = c0430c2.id;
            Gson gson2 = unityWebViewActivity3.f12377f;
            C0431e c0431e2 = new C0431e();
            c0431e2.error = message;
            c0431e2.callback = str5;
            c0431e2.id = str6;
            unityWebViewActivity3.o(unityWebViewActivity3.c(i7, "OnJavaScriptResult", gson2.toJson(c0431e2)));
        }
    }
}
