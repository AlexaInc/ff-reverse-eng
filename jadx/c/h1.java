package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9221a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9222b;

    public h1(C0576a0 c0576a0, int i5) {
        this.f9222b = c0576a0;
        this.f9221a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        WebView Q5;
        C0576a0 c0576a0 = this.f9222b;
        int i5 = this.f9221a;
        synchronized (c0576a0) {
            e1Var = (a.e1) c0576a0.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var != null) {
            e1Var.f3703e = true;
            if (e1Var.f3702d || (Q5 = this.f9222b.Q(this.f9221a)) == null) {
                return;
            }
            try {
                Q5.onPause();
                Q5.pauseTimers();
            } catch (Throwable th) {
                this.f9222b.E(this.f9221a, "@hide()", th);
            }
            Q5.setVisibility(8);
            C0576a0.F(this.f9222b);
        }
    }
}
