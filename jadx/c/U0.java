package c;

import android.content.Intent;
import com.garena.unity.webview.UnityWebViewActivity;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class U0 extends U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0589h f9157a;

    public U0(C0589h c0589h) {
        this.f9157a = c0589h;
        UnityWebViewActivity unityWebViewActivity = c0589h.f9219a;
    }

    @Override // c.U
    public final Intent a(Intent intent) {
        UnityWebViewActivity.s("execute intent", intent);
        return UnityWebViewActivity.e(this.f9157a.f9219a, intent.getIntExtra("web_view_id", -1), intent.getStringExtra("file_name"), intent.getIntExtra("capture_screenshot_impl", 0));
    }
}
