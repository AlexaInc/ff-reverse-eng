package d6;

/* renamed from: d6.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C1914i {

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f23336b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private static d6.C1914i f23337c;

    /* renamed from: a, reason: collision with root package name */
    private com.google.firebase.components.ComponentRuntime f23338a;

    private C1914i() {
    }

    public static d6.C1914i c() {
        d6.C1914i c1914i;
        synchronized (f23336b) {
            z3.AbstractC3519k.q(f23337c != null, "MlKitContext has not been initialized");
            c1914i = (d6.C1914i) z3.AbstractC3519k.l(f23337c);
        }
        return c1914i;
    }

    public static d6.C1914i d(android.content.Context context) {
        d6.C1914i e9;
        synchronized (f23336b) {
            e9 = e(context, com.google.android.gms.tasks.AbstractC1788b.f19885a);
        }
        return e9;
    }

    public static d6.C1914i e(android.content.Context context, java.util.concurrent.Executor executor) {
        d6.C1914i c1914i;
        synchronized (f23336b) {
            z3.AbstractC3519k.q(f23337c == null, "MlKitContext is already initialized");
            d6.C1914i c1914i2 = new d6.C1914i();
            f23337c = c1914i2;
            android.content.Context f9 = f(context);
            com.google.firebase.components.ComponentRuntime e9 = com.google.firebase.components.ComponentRuntime.m(executor).d(q5.g.c(f9, com.google.mlkit.common.internal.MlKitComponentDiscoveryService.class).b()).b(q5.c.q(f9, android.content.Context.class, new java.lang.Class[0])).b(q5.c.q(c1914i2, d6.C1914i.class, new java.lang.Class[0])).e();
            c1914i2.f23338a = e9;
            e9.q(true);
            c1914i = f23337c;
        }
        return c1914i;
    }

    private static android.content.Context f(android.content.Context context) {
        android.content.Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public java.lang.Object a(java.lang.Class cls) {
        z3.AbstractC3519k.q(f23337c == this, "MlKitContext has been deleted");
        z3.AbstractC3519k.l(this.f23338a);
        return this.f23338a.a(cls);
    }

    public android.content.Context b() {
        return (android.content.Context) a(android.content.Context.class);
    }
}
