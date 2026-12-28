package u0;

/* renamed from: u0.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3315f {

    /* renamed from: a, reason: collision with root package name */
    private final u0.C3314e f30935a = new u0.C3314e();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f30936b = new java.util.LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f30937c = new java.util.LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f30938d;

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(java.lang.AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                S.g.a(autoCloseable);
            } catch (java.lang.Exception e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }
    }

    public final void d(java.lang.String key, java.lang.AutoCloseable closeable) {
        java.lang.AutoCloseable autoCloseable;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.f30938d) {
            f(closeable);
            return;
        }
        synchronized (this.f30935a) {
            autoCloseable = (java.lang.AutoCloseable) this.f30936b.put(key, closeable);
        }
        f(autoCloseable);
    }

    public final void e() {
        if (this.f30938d) {
            return;
        }
        this.f30938d = true;
        synchronized (this.f30935a) {
            try {
                java.util.Iterator it = this.f30936b.values().iterator();
                while (it.hasNext()) {
                    f((java.lang.AutoCloseable) it.next());
                }
                java.util.Iterator it2 = this.f30937c.iterator();
                while (it2.hasNext()) {
                    f((java.lang.AutoCloseable) it2.next());
                }
                this.f30937c.clear();
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final java.lang.AutoCloseable g(java.lang.String key) {
        java.lang.AutoCloseable autoCloseable;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f30935a) {
            autoCloseable = (java.lang.AutoCloseable) this.f30936b.get(key);
        }
        return autoCloseable;
    }
}
