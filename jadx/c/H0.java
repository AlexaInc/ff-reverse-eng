package c;

import a.C0430c;
import android.content.Intent;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class H0 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9104a;

    public H0(C0589h c0589h) {
        this.f9104a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        intent.setExtrasClassLoader(C0430c.class.getClassLoader());
        UnityWebViewActivity.s("execute intent", intent);
        C0430c c0430c = (C0430c) intent.getParcelableExtra("javascript_invoke");
        if (c0430c == null) {
            return null;
        }
        return this.f9104a.f9219a.d(c0430c);
    }
}
