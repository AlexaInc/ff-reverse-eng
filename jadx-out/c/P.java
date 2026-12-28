package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12118a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f12119b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12120c;

    public P(c.C0922a0 c0922a0, int i9, java.lang.String str) {
        this.f12120c = c0922a0;
        this.f12118a = i9;
        this.f12119b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        android.webkit.WebView Q8 = this.f12120c.Q(this.f12118a);
        if (Q8 == null || this.f12119b == null) {
            return;
        }
        try {
            a.e1 P8 = this.f12120c.P(this.f12118a);
            if (P8 != null) {
                synchronized (this.f12120c.f12177e) {
                    P8.f6503f = true;
                    P8.f6504g = 0.0d;
                    P8.f6505h = this.f12119b;
                    this.f12120c.f12177e.put(java.lang.Integer.valueOf(this.f12118a), P8);
                }
            }
            Q8.loadUrl(this.f12119b);
        } catch (java.lang.Throwable th) {
            this.f12120c.E(this.f12118a, "@redirectTo()", th);
        }
    }
}
