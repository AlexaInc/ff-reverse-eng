package c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class V implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f9158a;

    public V(X x5) {
        this.f9158a = x5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e1 e1Var;
        D0 d02;
        X x5 = this.f9158a;
        C0576a0 c0576a0 = x5.f9166b;
        int i5 = x5.f9165a;
        synchronized (c0576a0) {
            e1Var = (a.e1) c0576a0.f9185e.get(Integer.valueOf(i5));
        }
        if (e1Var == null || (d02 = e1Var.f3713x) == null) {
            return;
        }
        d02.onHideCustomView();
    }
}
