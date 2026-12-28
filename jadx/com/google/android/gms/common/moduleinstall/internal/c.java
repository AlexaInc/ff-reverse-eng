package com.google.android.gms.common.moduleinstall.internal;

import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import d4.h;
import java.util.Arrays;
import w3.InterfaceC2441d;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c extends GoogleApi implements D3.c {

    /* renamed from: l, reason: collision with root package name */
    private static final a.g f12970l;

    /* renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0184a f12971m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f12972n;

    static {
        a.g gVar = new a.g();
        f12970l = gVar;
        b bVar = new b();
        f12971m = bVar;
        f12972n = new com.google.android.gms.common.api.a("ModuleInstall.API", bVar, gVar);
    }

    public c(Context context) {
        super(context, f12972n, a.d.f12733q, GoogleApi.a.f12710c);
    }

    static final ApiFeatureRequest w(boolean z5, InterfaceC2441d... interfaceC2441dArr) {
        AbstractC2546k.m(interfaceC2441dArr, "Requested APIs must not be null.");
        AbstractC2546k.b(interfaceC2441dArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (InterfaceC2441d interfaceC2441d : interfaceC2441dArr) {
            AbstractC2546k.m(interfaceC2441d, "Requested API must not be null.");
        }
        return ApiFeatureRequest.K2(Arrays.asList(interfaceC2441dArr), z5);
    }

    @Override // D3.c
    public final Task a(InterfaceC2441d... interfaceC2441dArr) {
        final ApiFeatureRequest w5 = w(false, interfaceC2441dArr);
        if (w5.J2().isEmpty()) {
            return AbstractC1429c.f(new ModuleAvailabilityResponse(true, 0));
        }
        AbstractC2489p.a a5 = AbstractC2489p.a();
        a5.d(h.f18377a);
        a5.e(27301);
        a5.c(false);
        a5.b(new InterfaceC2485l() { // from class: E3.g
            @Override // x3.InterfaceC2485l
            public final void a(Object obj, Object obj2) {
                ((com.google.android.gms.common.moduleinstall.internal.a) ((com.google.android.gms.common.moduleinstall.internal.d) obj).D()).M1(new i(com.google.android.gms.common.moduleinstall.internal.c.this, (TaskCompletionSource) obj2), w5);
            }
        });
        return j(a5.a());
    }

    @Override // D3.c
    public final Task e(D3.d dVar) {
        final ApiFeatureRequest I22 = ApiFeatureRequest.I2(dVar);
        dVar.b();
        dVar.c();
        if (I22.J2().isEmpty()) {
            return AbstractC1429c.f(new ModuleInstallResponse(0));
        }
        AbstractC2489p.a a5 = AbstractC2489p.a();
        a5.d(h.f18377a);
        a5.c(true);
        a5.e(27304);
        a5.b(new InterfaceC2485l() { // from class: E3.h
            @Override // x3.InterfaceC2485l
            public final void a(Object obj, Object obj2) {
                ((com.google.android.gms.common.moduleinstall.internal.a) ((com.google.android.gms.common.moduleinstall.internal.d) obj).D()).N1(new j(com.google.android.gms.common.moduleinstall.internal.c.this, (TaskCompletionSource) obj2), I22, null);
            }
        });
        return j(a5.a());
    }
}
