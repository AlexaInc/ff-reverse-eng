package i3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.Executor f24886a;

    /* renamed from: b, reason: collision with root package name */
    private final j3.InterfaceC2308d f24887b;

    /* renamed from: c, reason: collision with root package name */
    private final i3.x f24888c;

    /* renamed from: d, reason: collision with root package name */
    private final k3.InterfaceC2386b f24889d;

    v(java.util.concurrent.Executor executor, j3.InterfaceC2308d interfaceC2308d, i3.x xVar, k3.InterfaceC2386b interfaceC2386b) {
        this.f24886a = executor;
        this.f24887b = interfaceC2308d;
        this.f24888c = xVar;
        this.f24889d = interfaceC2386b;
    }

    public static /* synthetic */ java.lang.Object a(i3.v vVar) {
        java.util.Iterator it = vVar.f24887b.p0().iterator();
        while (it.hasNext()) {
            vVar.f24888c.a((b3.p) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f24886a.execute(new java.lang.Runnable() { // from class: i3.t
            @Override // java.lang.Runnable
            public final void run() {
                r0.f24889d.d(new k3.InterfaceC2386b.a() { // from class: i3.u
                    @Override // k3.InterfaceC2386b.a
                    public final java.lang.Object i() {
                        return i3.v.a(i3.v.this);
                    }
                });
            }
        });
    }
}
