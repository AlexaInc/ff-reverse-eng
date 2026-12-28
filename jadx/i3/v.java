package i3;

import j3.InterfaceC1619d;
import java.util.Iterator;
import java.util.concurrent.Executor;
import k3.InterfaceC1686b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f19354a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1619d f19355b;

    /* renamed from: c, reason: collision with root package name */
    private final x f19356c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1686b f19357d;

    v(Executor executor, InterfaceC1619d interfaceC1619d, x xVar, InterfaceC1686b interfaceC1686b) {
        this.f19354a = executor;
        this.f19355b = interfaceC1619d;
        this.f19356c = xVar;
        this.f19357d = interfaceC1686b;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator it = vVar.f19355b.p0().iterator();
        while (it.hasNext()) {
            vVar.f19356c.a((b3.p) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f19354a.execute(new Runnable() { // from class: i3.t
            @Override // java.lang.Runnable
            public final void run() {
                r0.f19357d.d(new InterfaceC1686b.a() { // from class: i3.u
                    @Override // k3.InterfaceC1686b.a
                    public final Object i() {
                        return v.a(v.this);
                    }
                });
            }
        });
    }
}
