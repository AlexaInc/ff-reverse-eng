package c;

import android.content.Intent;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c1 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9196a;

    public c1(C0589h c0589h) {
        this.f9196a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        UnityWebViewActivity.s("execute intent", intent);
        this.f9196a.f9219a.f12381j = true;
        return null;
    }
}
