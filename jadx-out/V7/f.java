package V7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class f extends O7.AbstractC0531h0 {

    /* renamed from: d, reason: collision with root package name */
    private final int f5149d;

    /* renamed from: e, reason: collision with root package name */
    private final int f5150e;

    /* renamed from: f, reason: collision with root package name */
    private final long f5151f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f5152g;

    /* renamed from: h, reason: collision with root package name */
    private V7.a f5153h = S();

    public f(int i9, int i10, long j9, java.lang.String str) {
        this.f5149d = i9;
        this.f5150e = i10;
        this.f5151f = j9;
        this.f5152g = str;
    }

    private final V7.a S() {
        return new V7.a(this.f5149d, this.f5150e, this.f5151f, this.f5152g);
    }

    @Override // O7.AbstractC0531h0
    public java.util.concurrent.Executor Q() {
        return this.f5153h;
    }

    public final void V(java.lang.Runnable runnable, V7.i iVar, boolean z9) {
        this.f5153h.g(runnable, iVar, z9);
    }

    @Override // O7.E
    public void o(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        V7.a.h(this.f5153h, runnable, null, false, 6, null);
    }

    @Override // O7.E
    public void s(kotlin.coroutines.CoroutineContext coroutineContext, java.lang.Runnable runnable) {
        V7.a.h(this.f5153h, runnable, null, true, 2, null);
    }
}
