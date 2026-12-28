package com.google.android.gms.common.moduleinstall.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c extends com.google.android.gms.common.api.GoogleApi implements D3.c {

    /* renamed from: l, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.g f16053l;

    /* renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0252a f16054m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f16055n;

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f16053l = gVar;
        com.google.android.gms.common.moduleinstall.internal.b bVar = new com.google.android.gms.common.moduleinstall.internal.b();
        f16054m = bVar;
        f16055n = new com.google.android.gms.common.api.a("ModuleInstall.API", bVar, gVar);
    }

    public c(android.content.Context context) {
        super(context, f16055n, com.google.android.gms.common.api.a.d.f15816q, com.google.android.gms.common.api.GoogleApi.a.f15793c);
    }

    static final com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest w(boolean z9, w3.InterfaceC3363d... interfaceC3363dArr) {
        z3.AbstractC3519k.m(interfaceC3363dArr, "Requested APIs must not be null.");
        z3.AbstractC3519k.b(interfaceC3363dArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (w3.InterfaceC3363d interfaceC3363d : interfaceC3363dArr) {
            z3.AbstractC3519k.m(interfaceC3363d, "Requested API must not be null.");
        }
        return com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest.K2(java.util.Arrays.asList(interfaceC3363dArr), z9);
    }

    @Override // D3.c
    public final com.google.android.gms.tasks.Task a(w3.InterfaceC3363d... interfaceC3363dArr) {
        final com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest w9 = w(false, interfaceC3363dArr);
        if (w9.J2().isEmpty()) {
            return com.google.android.gms.tasks.AbstractC1789c.f(new com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse(true, 0));
        }
        x3.AbstractC3433p.a a9 = x3.AbstractC3433p.a();
        a9.d(d4.h.f23318a);
        a9.e(27301);
        a9.c(false);
        a9.b(new x3.InterfaceC3429l() { // from class: E3.g
            @Override // x3.InterfaceC3429l
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                ((com.google.android.gms.common.moduleinstall.internal.a) ((com.google.android.gms.common.moduleinstall.internal.d) obj).D()).M1(new E3.i(com.google.android.gms.common.moduleinstall.internal.c.this, (com.google.android.gms.tasks.TaskCompletionSource) obj2), w9);
            }
        });
        return j(a9.a());
    }

    @Override // D3.c
    public final com.google.android.gms.tasks.Task e(D3.d dVar) {
        final com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest I22 = com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest.I2(dVar);
        dVar.b();
        dVar.c();
        if (I22.J2().isEmpty()) {
            return com.google.android.gms.tasks.AbstractC1789c.f(new com.google.android.gms.common.moduleinstall.ModuleInstallResponse(0));
        }
        x3.AbstractC3433p.a a9 = x3.AbstractC3433p.a();
        a9.d(d4.h.f23318a);
        a9.c(true);
        a9.e(27304);
        a9.b(new x3.InterfaceC3429l() { // from class: E3.h
            @Override // x3.InterfaceC3429l
            public final void a(java.lang.Object obj, java.lang.Object obj2) {
                ((com.google.android.gms.common.moduleinstall.internal.a) ((com.google.android.gms.common.moduleinstall.internal.d) obj).D()).N1(new E3.j(com.google.android.gms.common.moduleinstall.internal.c.this, (com.google.android.gms.tasks.TaskCompletionSource) obj2), I22, null);
            }
        });
        return j(a9.a());
    }
}
