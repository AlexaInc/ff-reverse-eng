package c;

import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0601n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9245a;

    public RunnableC0601n(UnityWebViewActivity unityWebViewActivity) {
        this.f9245a = unityWebViewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9245a.f12379h = true;
        UnityWebViewActivity unityWebViewActivity = this.f9245a;
        unityWebViewActivity.o(unityWebViewActivity.f("ready"));
        this.f9245a.z(null);
    }
}
