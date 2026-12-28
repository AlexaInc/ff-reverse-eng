package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9126a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9127b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9128c;

    public P(C0576a0 c0576a0, int i5, String str) {
        this.f9128c = c0576a0;
        this.f9126a = i5;
        this.f9127b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView Q5 = this.f9128c.Q(this.f9126a);
        if (Q5 == null || this.f9127b == null) {
            return;
        }
        try {
            a.e1 P5 = this.f9128c.P(this.f9126a);
            if (P5 != null) {
                synchronized (this.f9128c.f9185e) {
                    P5.f3704f = true;
                    P5.f3705g = 0.0d;
                    P5.f3706h = this.f9127b;
                    this.f9128c.f9185e.put(Integer.valueOf(this.f9126a), P5);
                }
            }
            Q5.loadUrl(this.f9127b);
        } catch (Throwable th) {
            this.f9128c.E(this.f9126a, "@redirectTo()", th);
        }
    }
}
