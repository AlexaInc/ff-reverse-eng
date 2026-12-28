package d6;

/* renamed from: d6.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C1906a {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.ref.ReferenceQueue f23327a = new java.lang.ref.ReferenceQueue();

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f23328b = j$.util.DesugarCollections.synchronizedSet(new java.util.HashSet());

    /* renamed from: d6.a$a, reason: collision with other inner class name */
    public interface InterfaceC0294a {
        void a();
    }

    private C1906a() {
    }

    public static d6.C1906a a() {
        d6.C1906a c1906a = new d6.C1906a();
        c1906a.b(c1906a, new java.lang.Runnable() { // from class: d6.o
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final java.lang.ref.ReferenceQueue referenceQueue = c1906a.f23327a;
        final java.util.Set set = c1906a.f23328b;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: d6.p
            @Override // java.lang.Runnable
            public final void run() {
                java.lang.ref.ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((d6.r) referenceQueue2.remove()).a();
                    } catch (java.lang.InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return c1906a;
    }

    public d6.C1906a.InterfaceC0294a b(java.lang.Object obj, java.lang.Runnable runnable) {
        d6.r rVar = new d6.r(obj, this.f23327a, this.f23328b, runnable, null);
        this.f23328b.add(rVar);
        return rVar;
    }
}
