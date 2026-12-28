package c;

import com.garena.unity.webview.UnityWebViewActivity;
import java.util.HashMap;

/* renamed from: c.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0589h extends HashMap {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9219a;

    public C0589h(UnityWebViewActivity unityWebViewActivity) {
        this.f9219a = unityWebViewActivity;
        put("ping_resp", new c1(this));
        put("test", new e1(this));
        put("clear_all", new g1(this));
        put("close_all", new i1(this));
        put("open", new k1(this));
        put("close", new m1(this));
        put("reload", new C0577b(this));
        put("redirect_to", new C0581d(this));
        put("show", new C0585f(this));
        put("hide", new F0(this));
        put("run_javascript", new H0(this));
        put("can_go_backward", new J0(this));
        put("can_go_forward", new L0(this));
        put("go_backward", new N0(this));
        put("go_forward", new Q0(this));
        put("capture_screenshot", new U0(this));
        put("get_ua", new W0(this));
        put("set_ua", new Y0(this));
        put("fetch_webview_url", new a1(this));
    }
}
