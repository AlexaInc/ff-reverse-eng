package b3;

import android.content.Context;
import b3.i;
import com.google.android.datatransport.TransportFactory;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Set;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class u implements t {

    /* renamed from: e, reason: collision with root package name */
    private static volatile v f9055e;

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1979a f9056a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1979a f9057b;

    /* renamed from: c, reason: collision with root package name */
    private final h3.e f9058c;

    /* renamed from: d, reason: collision with root package name */
    private final i3.r f9059d;

    u(InterfaceC1979a interfaceC1979a, InterfaceC1979a interfaceC1979a2, h3.e eVar, i3.r rVar, i3.v vVar) {
        this.f9056a = interfaceC1979a;
        this.f9057b = interfaceC1979a2;
        this.f9058c = eVar;
        this.f9059d = rVar;
        vVar.c();
    }

    private i b(o oVar) {
        i.a g5 = i.a().i(this.f9056a.a()).o(this.f9057b.a()).n(oVar.g()).h(new h(oVar.b(), oVar.d())).g(oVar.c().a());
        if (oVar.c().e() != null && oVar.c().e().a() != null) {
            g5.l(oVar.c().e().a());
        }
        oVar.c().b();
        return g5.d();
    }

    public static u c() {
        v vVar = f9055e;
        if (vVar != null) {
            return vVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(f fVar) {
        return fVar instanceof g ? DesugarCollections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(Z2.c.b("proto"));
    }

    public static void f(Context context) {
        if (f9055e == null) {
            synchronized (u.class) {
                try {
                    if (f9055e == null) {
                        f9055e = AbstractC0560e.a().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // b3.t
    public void a(o oVar, Z2.j jVar) {
        this.f9058c.a(oVar.f().f(oVar.c().d()), b(oVar), jVar);
    }

    public i3.r e() {
        return this.f9059d;
    }

    public TransportFactory g(f fVar) {
        return new q(d(fVar), p.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
