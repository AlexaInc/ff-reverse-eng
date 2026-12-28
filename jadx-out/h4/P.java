package h4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P {

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReference f24401e = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: f, reason: collision with root package name */
    private static boolean f24402f = false;

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Application f24403a;

    /* renamed from: b, reason: collision with root package name */
    private final h4.C2066s f24404b;

    /* renamed from: c, reason: collision with root package name */
    private final U3.p f24405c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.games.internal.v2.appshortcuts.e f24406d;

    private P(android.app.Application application, h4.C2066s c2066s, U3.p pVar, com.google.android.gms.games.internal.v2.appshortcuts.e eVar) {
        this.f24403a = application;
        this.f24404b = c2066s;
        this.f24405c = pVar;
        this.f24406d = eVar;
    }

    public static android.app.Application a() {
        b();
        return ((h4.P) f24401e.get()).f24403a;
    }

    public static void b() {
        z3.AbstractC3519k.q(f24402f, "PlayGamesSdk has not been initialized. Ensure that PlayGamesSdk.initialize() has been called.");
    }

    public static void c(android.content.Context context) {
        z3.AbstractC3519k.a(context != null);
        java.util.concurrent.atomic.AtomicReference atomicReference = f24401e;
        if (atomicReference.get() == null) {
            synchronized (atomicReference) {
                try {
                    if (atomicReference.get() == null) {
                        android.content.Context applicationContext = context.getApplicationContext();
                        android.app.Application application = applicationContext != null ? (android.app.Application) applicationContext : (android.app.Application) context;
                        h4.P p9 = new h4.P(application, h4.C2066s.a(application), U3.p.b(application), com.google.android.gms.games.internal.v2.appshortcuts.e.b(context));
                        atomicReference.set(p9);
                        p9.f24406d.a();
                        p9.f24404b.c();
                        p9.f24405c.g();
                    }
                } finally {
                }
            }
        }
        f24402f = true;
    }
}
