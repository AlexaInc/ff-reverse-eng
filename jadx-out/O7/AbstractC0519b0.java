package O7;

/* renamed from: O7.b0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC0519b0 extends O7.E {

    /* renamed from: c, reason: collision with root package name */
    private long f3120c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3121d;

    /* renamed from: e, reason: collision with root package name */
    private kotlin.collections.C2700i f3122e;

    public static /* synthetic */ void S(O7.AbstractC0519b0 abstractC0519b0, boolean z9, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        abstractC0519b0.Q(z9);
    }

    private final long V(boolean z9) {
        return z9 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void a0(O7.AbstractC0519b0 abstractC0519b0, boolean z9, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        abstractC0519b0.Z(z9);
    }

    public final void Q(boolean z9) {
        long V8 = this.f3120c - V(z9);
        this.f3120c = V8;
        if (V8 <= 0 && this.f3121d) {
            shutdown();
        }
    }

    public final void X(O7.U u9) {
        kotlin.collections.C2700i c2700i = this.f3122e;
        if (c2700i == null) {
            c2700i = new kotlin.collections.C2700i();
            this.f3122e = c2700i;
        }
        c2700i.addLast(u9);
    }

    protected long Y() {
        kotlin.collections.C2700i c2700i = this.f3122e;
        return (c2700i == null || c2700i.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void Z(boolean z9) {
        this.f3120c += V(z9);
        if (z9) {
            return;
        }
        this.f3121d = true;
    }

    public final boolean b0() {
        return this.f3120c >= V(true);
    }

    public final boolean c0() {
        kotlin.collections.C2700i c2700i = this.f3122e;
        if (c2700i != null) {
            return c2700i.isEmpty();
        }
        return true;
    }

    public abstract long e0();

    public final boolean f0() {
        O7.U u9;
        kotlin.collections.C2700i c2700i = this.f3122e;
        if (c2700i == null || (u9 = (O7.U) c2700i.n()) == null) {
            return false;
        }
        u9.run();
        return true;
    }

    public boolean i0() {
        return false;
    }

    public abstract void shutdown();
}
