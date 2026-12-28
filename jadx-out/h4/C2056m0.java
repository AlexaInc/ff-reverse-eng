package h4;

/* renamed from: h4.m0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2056m0 implements T3.j {

    /* renamed from: a, reason: collision with root package name */
    private final h4.C2059o f24462a;

    public C2056m0(h4.C2059o c2059o) {
        this.f24462a = c2059o;
    }

    @Override // T3.j
    public final com.google.android.gms.tasks.Task a() {
        return this.f24462a.b(new h4.InterfaceC2057n() { // from class: h4.k0
            @Override // h4.InterfaceC2057n
            public final com.google.android.gms.tasks.Task a(com.google.android.gms.common.api.GoogleApi googleApi) {
                return googleApi.j(x3.AbstractC3433p.a().b(new x3.InterfaceC3429l() { // from class: h4.l0
                    @Override // x3.InterfaceC3429l
                    public final void a(java.lang.Object obj, java.lang.Object obj2) {
                        ((com.google.android.gms.tasks.TaskCompletionSource) obj2).c(((U3.h) ((U3.c) obj).D()).U1());
                    }
                }).e(6709).a());
            }
        });
    }
}
