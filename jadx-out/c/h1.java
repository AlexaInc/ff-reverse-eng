package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h1 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12214b;

    public h1(c.C0922a0 c0922a0, int i9) {
        this.f12214b = c0922a0;
        this.f12213a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        android.webkit.WebView Q8;
        c.C0922a0 c0922a0 = this.f12214b;
        int i9 = this.f12213a;
        synchronized (c0922a0) {
            e1Var = (a.e1) c0922a0.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var != null) {
            e1Var.f6502e = true;
            if (e1Var.f6501d || (Q8 = this.f12214b.Q(this.f12213a)) == null) {
                return;
            }
            try {
                Q8.onPause();
                Q8.pauseTimers();
            } catch (java.lang.Throwable th) {
                this.f12214b.E(this.f12213a, "@hide()", th);
            }
            Q8.setVisibility(8);
            c.C0922a0.F(this.f12214b);
        }
    }
}
