package c;

import android.webkit.WebView;
import java.util.Map;

/* renamed from: c.F, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class RunnableC0568F implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9089a;

    public RunnableC0568F(C0576a0 c0576a0) {
        this.f9089a = c0576a0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        for (Map.Entry entry : this.f9089a.f9184d.entrySet()) {
            WebView webView = (WebView) entry.getValue();
            C0576a0 c0576a0 = this.f9089a;
            Integer num = (Integer) entry.getKey();
            num.getClass();
            synchronized (c0576a0) {
                e1Var = (a.e1) c0576a0.f9185e.get(num);
            }
            if (webView != null && e1Var != null && !e1Var.f3703e) {
                try {
                    webView.onPause();
                    webView.pauseTimers();
                } catch (Throwable th) {
                    this.f9089a.E(((Integer) entry.getKey()).intValue(), "@onUnityPlayerActivityStop(): " + entry.getKey(), th);
                }
            }
        }
    }
}
