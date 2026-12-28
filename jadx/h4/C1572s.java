package h4;

import android.app.Application;
import java.util.concurrent.atomic.AtomicReference;
import z3.AbstractC2546k;

/* renamed from: h4.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1572s {

    /* renamed from: c, reason: collision with root package name */
    private static final AtomicReference f19219c = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    private final r f19220a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1574t f19221b;

    C1572s(Application application, InterfaceC1574t interfaceC1574t) {
        this.f19220a = new r(this, application, null);
        this.f19221b = interfaceC1574t;
    }

    static C1572s a(Application application) {
        AtomicReference atomicReference = f19219c;
        C1572s c1572s = (C1572s) atomicReference.get();
        if (c1572s != null) {
            return c1572s;
        }
        C1572s c1572s2 = new C1572s(application, AbstractC1578v.a(application));
        while (!k.b.a(atomicReference, null, c1572s2) && atomicReference.get() == null) {
        }
        return (C1572s) AbstractC2546k.l((C1572s) f19219c.get());
    }

    public final void c() {
        AbstractC1579v0.a("AutomaticGamesAuthenticator", "startWatching()");
        r.a(this.f19220a);
    }
}
