package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9199a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9200b;

    public d1(C0576a0 c0576a0, int i5) {
        this.f9200b = c0576a0;
        this.f9199a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        C0576a0 c0576a0 = this.f9200b;
        int i5 = this.f9199a;
        synchronized (c0576a0) {
            webView = (WebView) c0576a0.f9184d.get(Integer.valueOf(i5));
        }
        if (webView == null) {
            return;
        }
        String url = webView.getUrl();
        a.e1 P5 = this.f9200b.P(this.f9199a);
        if (P5 != null) {
            P5.f3706h = url;
            this.f9200b.f9185e.put(Integer.valueOf(this.f9199a), P5);
        }
        this.f9200b.f(this.f9199a, "OnFetchWebViewURLResult", webView.getUrl());
    }
}
