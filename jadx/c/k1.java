package c;

import android.content.Intent;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k1 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9233a;

    public k1(C0589h c0589h) {
        this.f9233a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        intent.setExtrasClassLoader(a.X0.class.getClassLoader());
        UnityWebViewActivity.s("execute intent", intent);
        a.X0 x02 = (a.X0) intent.getParcelableExtra("web_view_parameters");
        if (x02 == null) {
            return null;
        }
        UnityWebViewActivity.r(this.f9233a.f9219a, x02, intent.getBundleExtra("web_view_flags"));
        return null;
    }
}
