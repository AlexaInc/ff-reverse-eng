package h4;

/* renamed from: h4.h0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2046h0 implements T3.f {

    /* renamed from: a, reason: collision with root package name */
    private final h4.InterfaceC2068t f24451a;

    /* renamed from: b, reason: collision with root package name */
    private final h4.C2059o f24452b;

    public C2046h0(h4.InterfaceC2068t interfaceC2068t, h4.C2059o c2059o) {
        this.f24451a = interfaceC2068t;
        this.f24452b = c2059o;
    }

    @Override // T3.f
    public final com.google.android.gms.tasks.Task a(final java.lang.String str, final boolean z9) {
        return this.f24452b.b(new h4.InterfaceC2057n() { // from class: h4.g0
            @Override // h4.InterfaceC2057n
            public final com.google.android.gms.tasks.Task a(com.google.android.gms.common.api.GoogleApi googleApi) {
                x3.AbstractC3433p.a a9 = x3.AbstractC3433p.a();
                final java.lang.String str2 = str;
                final boolean z10 = z9;
                return googleApi.l(a9.b(new x3.InterfaceC3429l() { // from class: h4.f0
                    @Override // x3.InterfaceC3429l
                    public final void a(java.lang.Object obj, java.lang.Object obj2) {
                        ((U3.c) obj).o0((com.google.android.gms.tasks.TaskCompletionSource) obj2, str2, z10);
                    }
                }).e(6699).a());
            }
        });
    }

    @Override // T3.f
    public final com.google.android.gms.tasks.Task b() {
        return this.f24451a.a();
    }

    @Override // T3.f
    public final com.google.android.gms.tasks.Task c() {
        return this.f24451a.zzb();
    }
}
