package h4;

import android.app.Application;
import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class P {

    /* renamed from: e, reason: collision with root package name */
    private static final AtomicReference f19144e = new AtomicReference();

    /* renamed from: f, reason: collision with root package name */
    private static boolean f19145f = false;

    /* renamed from: a, reason: collision with root package name */
    private final Application f19146a;

    /* renamed from: b, reason: collision with root package name */
    private final C1572s f19147b;

    /* renamed from: c, reason: collision with root package name */
    private final U3.p f19148c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.games.internal.v2.appshortcuts.e f19149d;

    private P(Application application, C1572s c1572s, U3.p pVar, com.google.android.gms.games.internal.v2.appshortcuts.e eVar) {
        this.f19146a = application;
        this.f19147b = c1572s;
        this.f19148c = pVar;
        this.f19149d = eVar;
    }

    public static Application a() {
        b();
        return ((P) f19144e.get()).f19146a;
    }

    public static void b() {
        AbstractC2546k.q(f19145f, "PlayGamesSdk has not been initialized. Ensure that PlayGamesSdk.initialize() has been called.");
    }

    public static void c(Context context) {
        AbstractC2546k.a(context != null);
        AtomicReference atomicReference = f19144e;
        if (atomicReference.get() == null) {
            synchronized (atomicReference) {
                try {
                    if (atomicReference.get() == null) {
                        Context applicationContext = context.getApplicationContext();
                        Application application = applicationContext != null ? (Application) applicationContext : (Application) context;
                        P p5 = new P(application, C1572s.a(application), U3.p.b(application), com.google.android.gms.games.internal.v2.appshortcuts.e.b(context));
                        atomicReference.set(p5);
                        p5.f19149d.a();
                        p5.f19147b.c();
                        p5.f19148c.g();
                    }
                } finally {
                }
            }
        }
        f19145f = true;
    }
}
