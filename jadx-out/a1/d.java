package a1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d implements a1.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z0.C f6528a;

    /* renamed from: b, reason: collision with root package name */
    private final O7.E f6529b;

    /* renamed from: c, reason: collision with root package name */
    final android.os.Handler f6530c = new android.os.Handler(android.os.Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.Executor f6531d = new a1.d.a();

    class a implements java.util.concurrent.Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable runnable) {
            a1.d.this.f6530c.post(runnable);
        }
    }

    public d(java.util.concurrent.Executor executor) {
        Z0.C c9 = new Z0.C(executor);
        this.f6528a = c9;
        this.f6529b = O7.AbstractC0535j0.b(c9);
    }

    @Override // a1.c
    public O7.E a() {
        return this.f6529b;
    }

    @Override // a1.c
    public java.util.concurrent.Executor b() {
        return this.f6531d;
    }

    @Override // a1.c
    public /* synthetic */ void d(java.lang.Runnable runnable) {
        a1.b.a(this, runnable);
    }

    @Override // a1.c
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Z0.C c() {
        return this.f6528a;
    }
}
