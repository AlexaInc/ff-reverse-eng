package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f1 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.C0922a0 f12202b;

    public f1(c.C0922a0 c0922a0, int i9) {
        this.f12202b = c0922a0;
        this.f12201a = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        android.webkit.WebView Q8;
        c.C0922a0 c0922a0 = this.f12202b;
        int i9 = this.f12201a;
        synchronized (c0922a0) {
            e1Var = (a.e1) c0922a0.f12177e.get(java.lang.Integer.valueOf(i9));
        }
        if (e1Var != null) {
            e1Var.f6502e = false;
            if (e1Var.f6501d || (Q8 = this.f12202b.Q(this.f12201a)) == null) {
                return;
            }
            try {
                Q8.onResume();
                Q8.resumeTimers();
            } catch (java.lang.Throwable th) {
                this.f12202b.E(this.f12201a, "@show()", th);
            }
            this.f12202b.f12174b.setVisibility(0);
            Q8.setVisibility(0);
            Q8.requestFocus();
        }
    }
}
