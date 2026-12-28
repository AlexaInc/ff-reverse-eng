package h3;

import Z2.j;
import b3.p;
import b3.u;
import c3.m;
import i3.x;
import j3.InterfaceC1619d;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import k3.InterfaceC1686b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c implements e {

    /* renamed from: f, reason: collision with root package name */
    private static final Logger f19079f = Logger.getLogger(u.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final x f19080a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f19081b;

    /* renamed from: c, reason: collision with root package name */
    private final c3.e f19082c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1619d f19083d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1686b f19084e;

    public c(Executor executor, c3.e eVar, x xVar, InterfaceC1619d interfaceC1619d, InterfaceC1686b interfaceC1686b) {
        this.f19081b = executor;
        this.f19082c = eVar;
        this.f19080a = xVar;
        this.f19083d = interfaceC1619d;
        this.f19084e = interfaceC1686b;
    }

    public static /* synthetic */ Object b(c cVar, p pVar, b3.i iVar) {
        cVar.f19083d.P0(pVar, iVar);
        cVar.f19080a.a(pVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final p pVar, j jVar, b3.i iVar) {
        cVar.getClass();
        try {
            m a5 = cVar.f19082c.a(pVar.b());
            if (a5 == null) {
                String format = String.format("Transport backend '%s' is not registered", pVar.b());
                f19079f.warning(format);
                jVar.a(new IllegalArgumentException(format));
            } else {
                final b3.i b5 = a5.b(iVar);
                cVar.f19084e.d(new InterfaceC1686b.a() { // from class: h3.b
                    @Override // k3.InterfaceC1686b.a
                    public final Object i() {
                        return c.b(c.this, pVar, b5);
                    }
                });
                jVar.a(null);
            }
        } catch (Exception e5) {
            f19079f.warning("Error scheduling event " + e5.getMessage());
            jVar.a(e5);
        }
    }

    @Override // h3.e
    public void a(final p pVar, final b3.i iVar, final j jVar) {
        this.f19081b.execute(new Runnable() { // from class: h3.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(c.this, pVar, jVar, iVar);
            }
        });
    }
}
