package c;

import android.content.Intent;
import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0585f extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9208a;

    public C0585f(C0589h c0589h) {
        this.f9208a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        UnityWebViewActivity.s("execute intent", intent);
        int intExtra = intent.getIntExtra("web_view_id", -1);
        if (intExtra < 0) {
            return null;
        }
        UnityWebViewActivity.p(this.f9208a.f9219a, intExtra);
        return null;
    }
}
