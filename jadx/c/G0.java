package c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P0 f9095a;

    public G0(P0 p02) {
        this.f9095a = p02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9095a.f9139e = 1;
        synchronized (this.f9095a.f9141g) {
            while (!this.f9095a.f9141g.isEmpty() && this.f9095a.f9139e == 1) {
                try {
                    I0 i02 = (I0) this.f9095a.f9141g.pollFirst();
                    P0.G("processing finishing queue", i02);
                    this.f9095a.f(i02);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
