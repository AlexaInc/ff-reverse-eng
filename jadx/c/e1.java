package c;

import android.content.Intent;
import android.webkit.CookieManager;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e1 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9207a;

    public e1(C0589h c0589h) {
        this.f9207a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        boolean z5;
        UnityWebViewActivity.s("execute intent", intent);
        try {
            CookieManager.getInstance();
            z5 = true;
        } catch (Throwable unused) {
            z5 = false;
        }
        Intent f5 = this.f9207a.f9219a.f("test_result");
        f5.putExtra("return_value", z5);
        return f5;
    }
}
