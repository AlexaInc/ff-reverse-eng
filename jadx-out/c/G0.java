package c;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class G0 implements java.lang.Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.P0 f12087a;

    public G0(c.P0 p02) {
        this.f12087a = p02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12087a.f12131e = 1;
        synchronized (this.f12087a.f12133g) {
            while (!this.f12087a.f12133g.isEmpty() && this.f12087a.f12131e == 1) {
                try {
                    c.I0 i02 = (c.I0) this.f12087a.f12133g.pollFirst();
                    c.P0.G("processing finishing queue", i02);
                    this.f12087a.f(i02);
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }
}
