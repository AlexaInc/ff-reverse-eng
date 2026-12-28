package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.measurement.internal.C1301h5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import r4.InterfaceC2331f;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.h5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1301h5 extends Z1 {

    /* renamed from: c, reason: collision with root package name */
    private final ServiceConnectionC1294g5 f16330c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC2331f f16331d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Boolean f16332e;

    /* renamed from: f, reason: collision with root package name */
    private final AbstractC1392v f16333f;

    /* renamed from: g, reason: collision with root package name */
    private ScheduledExecutorService f16334g;

    /* renamed from: h, reason: collision with root package name */
    private final C1426z5 f16335h;

    /* renamed from: i, reason: collision with root package name */
    private final List f16336i;

    /* renamed from: j, reason: collision with root package name */
    private final AbstractC1392v f16337j;

    protected C1301h5(X2 x22) {
        super(x22);
        this.f16336i = new ArrayList();
        this.f16335h = new C1426z5(x22.d());
        this.f16330c = new ServiceConnectionC1294g5(this);
        this.f16333f = new N4(this, x22);
        this.f16337j = new R4(this, x22);
    }

    private final zzr R(boolean z5) {
        Pair a5;
        X2 x22 = this.f16617a;
        x22.a();
        C1312j2 D5 = this.f16617a.D();
        String str = null;
        if (z5) {
            X2 x23 = x22.b().f16617a;
            if (x23.H().f15797f != null && (a5 = x23.H().f15797f.a()) != null && a5 != G2.f15792B) {
                str = String.valueOf(a5.second) + ":" + ((String) a5.first);
            }
        }
        return D5.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S() {
        h();
        C1367r2 v5 = this.f16617a.b().v();
        List list = this.f16336i;
        v5.b("Processing queued up service tasks", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e5) {
                this.f16617a.b().r().b("Task exception while flushing queue", e5);
            }
        }
        this.f16336i.clear();
        this.f16337j.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        h();
        this.f16335h.b();
        this.f16617a.B();
        this.f16333f.d(((Long) AbstractC1298h2.f16249Y.a(null)).longValue());
    }

    private final void U(Runnable runnable) {
        h();
        if (N()) {
            runnable.run();
            return;
        }
        List list = this.f16336i;
        long size = list.size();
        X2 x22 = this.f16617a;
        x22.B();
        if (size >= 1000) {
            x22.b().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        list.add(runnable);
        this.f16337j.d(60000L);
        p();
    }

    private final boolean V() {
        this.f16617a.a();
        return true;
    }

    public static /* synthetic */ void b0(C1301h5 c1301h5) {
        InterfaceC2331f interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Failed to send storage consent settings to service");
            return;
        }
        try {
            zzr R5 = c1301h5.R(false);
            AbstractC2546k.l(R5);
            interfaceC2331f.a1(R5);
            c1301h5.T();
        } catch (RemoteException e5) {
            c1301h5.f16617a.b().r().b("Failed to send storage consent settings to the service", e5);
        }
    }

    public static /* synthetic */ void c0(C1301h5 c1301h5, AtomicReference atomicReference, zzr zzrVar, zzpc zzpcVar) {
        InterfaceC2331f interfaceC2331f;
        synchronized (atomicReference) {
            try {
                interfaceC2331f = c1301h5.f16331d;
            } catch (RemoteException e5) {
                c1301h5.f16617a.b().r().b("[sgtm] Failed to get upload batches; remote exception", e5);
                atomicReference.notifyAll();
            }
            if (interfaceC2331f == null) {
                c1301h5.f16617a.b().r().a("[sgtm] Failed to get upload batches; not connected to service");
                return;
            }
            AbstractC2546k.l(zzrVar);
            interfaceC2331f.N(zzrVar, zzpcVar, new F4(c1301h5, atomicReference));
            c1301h5.T();
        }
    }

    public static /* synthetic */ void d0(C1301h5 c1301h5, AtomicReference atomicReference, zzr zzrVar, Bundle bundle) {
        InterfaceC2331f interfaceC2331f;
        synchronized (atomicReference) {
            try {
                interfaceC2331f = c1301h5.f16331d;
            } catch (RemoteException e5) {
                c1301h5.f16617a.b().r().b("Failed to request trigger URIs; remote exception", e5);
                atomicReference.notifyAll();
            }
            if (interfaceC2331f == null) {
                c1301h5.f16617a.b().r().a("Failed to request trigger URIs; not connected to service");
                return;
            }
            AbstractC2546k.l(zzrVar);
            interfaceC2331f.g0(zzrVar, bundle, new E4(c1301h5, atomicReference));
            c1301h5.T();
        }
    }

    public static /* synthetic */ void e0(C1301h5 c1301h5, zzr zzrVar, zzag zzagVar) {
        InterfaceC2331f interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            interfaceC2331f.s1(zzrVar, zzagVar);
            c1301h5.T();
        } catch (RemoteException e5) {
            c1301h5.f16617a.b().r().c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(zzagVar.f16703a), e5);
        }
    }

    public static /* synthetic */ void f0(C1301h5 c1301h5) {
        InterfaceC2331f interfaceC2331f = c1301h5.f16331d;
        if (interfaceC2331f == null) {
            c1301h5.f16617a.b().r().a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            zzr R5 = c1301h5.R(false);
            AbstractC2546k.l(R5);
            interfaceC2331f.e0(R5);
            c1301h5.T();
        } catch (RemoteException e5) {
            c1301h5.f16617a.b().r().b("Failed to send Dma consent settings to the service", e5);
        }
    }

    static /* bridge */ /* synthetic */ void j0(C1301h5 c1301h5, ComponentName componentName) {
        c1301h5.h();
        if (c1301h5.f16331d != null) {
            c1301h5.f16331d = null;
            c1301h5.f16617a.b().v().b("Disconnected from device MeasurementService", componentName);
            c1301h5.h();
            c1301h5.p();
        }
    }

    public final void A(com.google.android.gms.internal.measurement.B0 b02, zzbh zzbhVar, String str) {
        h();
        i();
        X2 x22 = this.f16617a;
        if (x22.Q().z0(AbstractC0820j.f12944a) == 0) {
            U(new Q4(this, zzbhVar, str, b02));
        } else {
            x22.b().w().a("Not bundling data. Service unavailable or out of date");
            x22.Q().K(b02, new byte[0]);
        }
    }

    protected final void B() {
        h();
        i();
        zzr R5 = R(false);
        V();
        this.f16617a.E().q();
        U(new H4(this, R5));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void C(r4.InterfaceC2331f r61, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable r62, com.google.android.gms.measurement.internal.zzr r63) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1301h5.C(r4.f, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable, com.google.android.gms.measurement.internal.zzr):void");
    }

    protected final void D(zzai zzaiVar) {
        AbstractC2546k.l(zzaiVar);
        h();
        i();
        this.f16617a.a();
        U(new V4(this, true, R(true), this.f16617a.E().u(zzaiVar), new zzai(zzaiVar), zzaiVar));
    }

    protected final void E(boolean z5) {
        h();
        i();
        if (O()) {
            U(new T4(this, R(false)));
        }
    }

    protected final void F(C1397v4 c1397v4) {
        h();
        i();
        U(new O4(this, c1397v4));
    }

    public final void G(Bundle bundle) {
        h();
        i();
        zzbf zzbfVar = new zzbf(bundle);
        V();
        U(new P4(this, true, R(false), this.f16617a.B().P(null, AbstractC1298h2.f16291m1) && this.f16617a.E().v(zzbfVar), zzbfVar, bundle));
    }

    protected final void H() {
        h();
        i();
        U(new Runnable() { // from class: r4.d0
            @Override // java.lang.Runnable
            public final void run() {
                C1301h5.f0(C1301h5.this);
            }
        });
    }

    protected final void I() {
        h();
        i();
        U(new S4(this, R(true)));
    }

    protected final void J(InterfaceC2331f interfaceC2331f) {
        h();
        AbstractC2546k.l(interfaceC2331f);
        this.f16331d = interfaceC2331f;
        T();
        S();
    }

    protected final void K(boolean z5) {
        h();
        i();
        U(new Runnable() { // from class: r4.c0
            @Override // java.lang.Runnable
            public final void run() {
                C1301h5.b0(C1301h5.this);
            }
        });
    }

    protected final void L(zzqb zzqbVar) {
        h();
        i();
        V();
        U(new G4(this, R(true), this.f16617a.E().x(zzqbVar), zzqbVar));
    }

    protected final void M(final zzag zzagVar) {
        h();
        i();
        final zzr R5 = R(true);
        AbstractC2546k.l(R5);
        U(new Runnable() { // from class: r4.e0
            @Override // java.lang.Runnable
            public final void run() {
                C1301h5.e0(C1301h5.this, R5, zzagVar);
            }
        });
    }

    public final boolean N() {
        h();
        i();
        return this.f16331d != null;
    }

    final boolean O() {
        h();
        i();
        return !Q() || this.f16617a.Q().y0() >= ((Integer) AbstractC1298h2.f16220J0.a(null)).intValue();
    }

    final boolean P() {
        h();
        i();
        return !Q() || this.f16617a.Q().y0() >= 241200;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final boolean Q() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1301h5.Q():boolean");
    }

    protected final zzap W() {
        h();
        i();
        InterfaceC2331f interfaceC2331f = this.f16331d;
        if (interfaceC2331f == null) {
            p();
            this.f16617a.b().q().a("Failed to get consents; not connected to service yet.");
            return null;
        }
        zzr R5 = R(false);
        AbstractC2546k.l(R5);
        try {
            zzap B12 = interfaceC2331f.B1(R5);
            T();
            return B12;
        } catch (RemoteException e5) {
            this.f16617a.b().r().b("Failed to get consents; remote exception", e5);
            return null;
        }
    }

    final Boolean Z() {
        return this.f16332e;
    }

    protected final void l0() {
        h();
        i();
        U(new M4(this, R(true)));
    }

    @Override // com.google.android.gms.measurement.internal.Z1
    protected final boolean n() {
        return false;
    }

    protected final void o() {
        h();
        i();
        zzr R5 = R(true);
        V();
        this.f16617a.B().P(null, AbstractC1298h2.f16291m1);
        this.f16617a.E().r();
        U(new L4(this, R5, true));
    }

    final void p() {
        h();
        i();
        if (N()) {
            return;
        }
        if (Q()) {
            this.f16330c.c();
            return;
        }
        X2 x22 = this.f16617a;
        if (x22.B().k()) {
            return;
        }
        x22.a();
        List<ResolveInfo> queryIntentServices = x22.c().getPackageManager().queryIntentServices(new Intent().setClassName(x22.c(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            x22.b().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context c5 = x22.c();
        x22.a();
        intent.setComponent(new ComponentName(c5, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f16330c.b(intent);
    }

    public final void q() {
        h();
        i();
        ServiceConnectionC1294g5 serviceConnectionC1294g5 = this.f16330c;
        serviceConnectionC1294g5.d();
        try {
            G3.a.b().c(this.f16617a.c(), serviceConnectionC1294g5);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f16331d = null;
    }

    public final void r(com.google.android.gms.internal.measurement.B0 b02) {
        h();
        i();
        U(new K4(this, R(false), b02));
    }

    public final void s(AtomicReference atomicReference) {
        h();
        i();
        U(new J4(this, atomicReference, R(false)));
    }

    protected final void t(com.google.android.gms.internal.measurement.B0 b02, String str, String str2) {
        h();
        i();
        U(new X4(this, str, str2, R(false), b02));
    }

    protected final void u(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        U(new W4(this, atomicReference, null, str2, str3, R(false)));
    }

    protected final void v(final AtomicReference atomicReference, final Bundle bundle) {
        h();
        i();
        final zzr R5 = R(false);
        U(new Runnable() { // from class: r4.f0
            @Override // java.lang.Runnable
            public final void run() {
                C1301h5.d0(C1301h5.this, atomicReference, R5, bundle);
            }
        });
    }

    protected final void w(final AtomicReference atomicReference, final zzpc zzpcVar) {
        h();
        i();
        final zzr R5 = R(false);
        U(new Runnable() { // from class: r4.g0
            @Override // java.lang.Runnable
            public final void run() {
                C1301h5.c0(C1301h5.this, atomicReference, R5, zzpcVar);
            }
        });
    }

    protected final void x(com.google.android.gms.internal.measurement.B0 b02, String str, String str2, boolean z5) {
        h();
        i();
        U(new D4(this, str, str2, R(false), z5, b02));
    }

    protected final void y(AtomicReference atomicReference, String str, String str2, String str3, boolean z5) {
        h();
        i();
        U(new Y4(this, atomicReference, null, str2, str3, R(false), z5));
    }

    protected final void z(zzbh zzbhVar, String str) {
        AbstractC2546k.l(zzbhVar);
        h();
        i();
        V();
        U(new U4(this, true, R(true), this.f16617a.E().w(zzbhVar), zzbhVar, str));
    }
}
