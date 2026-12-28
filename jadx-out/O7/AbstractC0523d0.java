package O7;

/* renamed from: O7.d0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0523d0 extends O7.AbstractC0519b0 {
    protected abstract java.lang.Thread k0();

    protected void o0(long j9, O7.AbstractC0521c0.b bVar) {
        O7.M.f3099i.N0(j9, bVar);
    }

    protected final void r0() {
        java.lang.Thread k02 = k0();
        if (java.lang.Thread.currentThread() != k02) {
            O7.AbstractC0520c.a();
            java.util.concurrent.locks.LockSupport.unpark(k02);
        }
    }
}
