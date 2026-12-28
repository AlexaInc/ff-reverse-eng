package c;

import com.garena.unity.webview.UnityWebViewActivity;

/* renamed from: c.E, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0567E implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnityWebViewActivity f9087a;

    public RunnableC0567E(UnityWebViewActivity unityWebViewActivity) {
        this.f9087a = unityWebViewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UnityWebViewActivity unityWebViewActivity = this.f9087a;
        if (unityWebViewActivity.f12381j) {
            return;
        }
        unityWebViewActivity.w();
    }
}
