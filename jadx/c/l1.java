package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9241b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9242c;

    public l1(C0576a0 c0576a0, int i5, String str) {
        this.f9242c = c0576a0;
        this.f9240a = i5;
        this.f9241b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9242c;
        int i5 = this.f9240a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView == null || webView.getSettings() == null) {
            return;
        }
        webView.getSettings().setUserAgentString(this.f9241b);
    }
}
