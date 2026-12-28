package c;

import com.garena.unity.webview.WebViewManager;

/* renamed from: c.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0620x implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9255a;

    public RunnableC0620x(C0576a0 c0576a0) {
        this.f9255a = c0576a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebViewManager.a("OnClearCache", C0576a0.L(this.f9255a));
    }
}
