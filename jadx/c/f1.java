package c;

import android.webkit.WebView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9209a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0576a0 f9210b;

    public f1(C0576a0 c0576a0, int i5) {
        this.f9210b = c0576a0;
        this.f9209a = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        WebView Q5;
        C0576a0 c0576a0 = this.f9210b;
        int i5 = this.f9209a;
        synchronized (c0576a0) {
            e1Var = (a.e1) c0576a0.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var != null) {
            e1Var.f3703e = false;
            if (e1Var.f3702d || (Q5 = this.f9210b.Q(this.f9209a)) == null) {
                return;
            }
            try {
                Q5.onResume();
                Q5.resumeTimers();
            } catch (Throwable th) {
                this.f9210b.E(this.f9209a, "@show()", th);
            }
            this.f9210b.f9182b.setVisibility(0);
            Q5.setVisibility(0);
            Q5.requestFocus();
        }
    }
}
