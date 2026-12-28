package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.AbstractC0820j;
import com.google.android.gms.common.C0823m;
import com.google.android.gms.internal.measurement.C0914b;
import com.google.android.gms.internal.measurement.C0933d0;
import com.google.android.gms.internal.measurement.C0983i5;
import com.google.android.gms.measurement.internal.BinderC1382t3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import r4.AbstractBinderC2330e;
import r4.InterfaceC2334i;
import r4.InterfaceC2337l;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.t3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BinderC1382t3 extends AbstractBinderC2330e {

    /* renamed from: g, reason: collision with root package name */
    private final W5 f16604g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f16605h;

    /* renamed from: i, reason: collision with root package name */
    private String f16606i;

    public BinderC1382t3(W5 w5, String str) {
        AbstractC2546k.l(w5);
        this.f16604g = w5;
        this.f16606i = null;
    }

    public static /* synthetic */ void M1(BinderC1382t3 binderC1382t3, zzr zzrVar) {
        W5 w5 = binderC1382t3.f16604g;
        w5.q();
        w5.h0(zzrVar);
    }

    public static /* synthetic */ void N1(BinderC1382t3 binderC1382t3, zzr zzrVar, Bundle bundle, InterfaceC2334i interfaceC2334i, String str) {
        W5 w5 = binderC1382t3.f16604g;
        w5.q();
        try {
            interfaceC2334i.h1(w5.k(zzrVar, bundle));
        } catch (RemoteException e5) {
            binderC1382t3.f16604g.b().r().c("Failed to return trigger URIs for app", str, e5);
        }
    }

    public static /* synthetic */ void O1(BinderC1382t3 binderC1382t3, Bundle bundle, String str, zzr zzrVar) {
        W5 w5 = binderC1382t3.f16604g;
        boolean P5 = w5.D0().P(null, AbstractC1298h2.f16264d1);
        boolean P6 = w5.D0().P(null, AbstractC1298h2.f16270f1);
        if (bundle.isEmpty() && P5) {
            C1371s E02 = binderC1382t3.f16604g.E0();
            E02.h();
            E02.i();
            try {
                E02.y0().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e5) {
                E02.f16617a.b().r().b("Error clearing default event params", e5);
                return;
            }
        }
        C1371s E03 = w5.E0();
        E03.h();
        E03.i();
        byte[] g5 = E03.f15773b.e().L(new C1420z(E03.f16617a, "", str, "dep", 0L, 0L, bundle)).g();
        X2 x22 = E03.f16617a;
        x22.b().v().c("Saving default event parameters, appId, data size", str, Integer.valueOf(g5.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", g5);
        try {
            if (E03.y0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                x22.b().r().b("Failed to insert default event parameters (got -1). appId", C1381t2.z(str));
            }
        } catch (SQLiteException e6) {
            E03.f16617a.b().r().c("Error storing default event parameters. appId", C1381t2.z(str), e6);
        }
        W5 w52 = binderC1382t3.f16604g;
        C1371s E04 = w52.E0();
        long j5 = zzrVar.f16766i1;
        if (E04.b0(str, j5)) {
            if (P6) {
                w52.E0().s(str, Long.valueOf(j5), null, bundle);
            } else {
                w52.E0().s(str, null, null, bundle);
            }
        }
    }

    private final void S1(zzr zzrVar, boolean z5) {
        AbstractC2546k.l(zzrVar);
        String str = zzrVar.f16749a;
        AbstractC2546k.f(str);
        T1(str, false);
        this.f16604g.g().U(zzrVar.f16751b, zzrVar.f16774y);
    }

    private final void T1(String str, boolean z5) {
        boolean z6;
        if (TextUtils.isEmpty(str)) {
            this.f16604g.b().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z5) {
            try {
                if (this.f16605h == null) {
                    if (!"com.google.android.gms".equals(this.f16606i)) {
                        W5 w5 = this.f16604g;
                        if (!com.google.android.gms.common.util.s.a(w5.c(), Binder.getCallingUid()) && !C0823m.a(w5.c()).c(Binder.getCallingUid())) {
                            z6 = false;
                            this.f16605h = Boolean.valueOf(z6);
                        }
                    }
                    z6 = true;
                    this.f16605h = Boolean.valueOf(z6);
                }
                if (this.f16605h.booleanValue()) {
                    return;
                }
            } catch (SecurityException e5) {
                this.f16604g.b().r().b("Measurement Service called with invalid calling package. appId", C1381t2.z(str));
                throw e5;
            }
        }
        if (this.f16606i == null && AbstractC0820j.m(this.f16604g.c(), Binder.getCallingUid(), str)) {
            this.f16606i = str;
        }
        if (str.equals(this.f16606i)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    private final void U1(zzbh zzbhVar, zzr zzrVar) {
        W5 w5 = this.f16604g;
        w5.q();
        w5.x(zzbhVar, zzrVar);
    }

    public static /* synthetic */ void X1(BinderC1382t3 binderC1382t3, String str, zzpc zzpcVar, InterfaceC2337l interfaceC2337l) {
        zzpe zzpeVar;
        W5 w5 = binderC1382t3.f16604g;
        w5.q();
        if (w5.D0().P(null, AbstractC1298h2.f16234Q0)) {
            w5.f().h();
            w5.r();
            List<Z5> p5 = w5.E0().p(str, zzpcVar, ((Integer) AbstractC1298h2.f16203B.a(null)).intValue());
            ArrayList arrayList = new ArrayList();
            for (Z5 z5 : p5) {
                if (w5.x0(str, z5.h())) {
                    int a5 = z5.a();
                    if (a5 > 0) {
                        if (a5 <= ((Integer) AbstractC1298h2.f16322z.a(null)).intValue()) {
                            if (w5.d().a() >= z5.b() + Math.min(((Long) AbstractC1298h2.f16318x.a(null)).longValue() * (1 << (a5 - 1)), ((Long) AbstractC1298h2.f16320y.a(null)).longValue())) {
                            }
                        }
                        w5.b().v().d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(z5.c()), Long.valueOf(z5.b()));
                    }
                    zzpa e5 = z5.e();
                    try {
                        com.google.android.gms.internal.measurement.S2 s22 = (com.google.android.gms.internal.measurement.S2) b6.M(com.google.android.gms.internal.measurement.U2.G(), e5.f16727b);
                        for (int i5 = 0; i5 < s22.x(); i5++) {
                            com.google.android.gms.internal.measurement.V2 v22 = (com.google.android.gms.internal.measurement.V2) s22.H(i5).l();
                            v22.b0(w5.d().a());
                            s22.D(i5, v22);
                        }
                        e5.f16727b = ((com.google.android.gms.internal.measurement.U2) s22.t()).g();
                        if (Log.isLoggable(w5.b().D(), 2)) {
                            e5.f16732g = w5.e().N((com.google.android.gms.internal.measurement.U2) s22.t());
                        }
                        arrayList.add(e5);
                    } catch (C0983i5 unused) {
                        w5.b().w().b("Failed to parse queued batch. appId", str);
                    }
                } else {
                    w5.b().v().d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(z5.c()), z5.h());
                }
            }
            zzpeVar = new zzpe(arrayList);
        } else {
            zzpeVar = new zzpe(Collections.EMPTY_LIST);
        }
        try {
            interfaceC2337l.q0(zzpeVar);
            binderC1382t3.f16604g.b().v().c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(zzpeVar.f16734a.size()));
        } catch (RemoteException e6) {
            binderC1382t3.f16604g.b().r().c("[sgtm] Failed to return upload batches for app", str, e6);
        }
    }

    public static /* synthetic */ void g(BinderC1382t3 binderC1382t3, zzr zzrVar) {
        W5 w5 = binderC1382t3.f16604g;
        w5.q();
        w5.j0(zzrVar);
    }

    public static /* synthetic */ void k(BinderC1382t3 binderC1382t3, zzr zzrVar, zzag zzagVar) {
        W5 w5 = binderC1382t3.f16604g;
        w5.q();
        w5.o0((String) AbstractC2546k.l(zzrVar.f16749a), zzagVar);
    }

    @Override // r4.InterfaceC2331f
    public final List B(zzr zzrVar, boolean z5) {
        S1(zzrVar, false);
        String str = zzrVar.f16749a;
        AbstractC2546k.l(str);
        try {
            List<d6> list = (List) this.f16604g.f().s(new Y2(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (d6 d6Var : list) {
                if (!z5 && f6.h0(d6Var.f16154c)) {
                }
                arrayList.add(new zzqb(d6Var));
            }
            return arrayList;
        } catch (InterruptedException e5) {
            e = e5;
            this.f16604g.b().r().c("Failed to get user properties. appId", C1381t2.z(zzrVar.f16749a), e);
            return null;
        } catch (ExecutionException e6) {
            e = e6;
            this.f16604g.b().r().c("Failed to get user properties. appId", C1381t2.z(zzrVar.f16749a), e);
            return null;
        }
    }

    @Override // r4.InterfaceC2331f
    public final zzap B1(zzr zzrVar) {
        S1(zzrVar, false);
        AbstractC2546k.f(zzrVar.f16749a);
        try {
            return (zzap) this.f16604g.f().t(new CallableC1334m3(this, zzrVar)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e5) {
            this.f16604g.b().r().c("Failed to get consent. appId", C1381t2.z(zzrVar.f16749a), e5);
            return new zzap(null);
        }
    }

    @Override // r4.InterfaceC2331f
    public final List C(String str, String str2, boolean z5, zzr zzrVar) {
        S1(zzrVar, false);
        String str3 = zzrVar.f16749a;
        AbstractC2546k.l(str3);
        try {
            List<d6> list = (List) this.f16604g.f().s(new CallableC1285f3(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (d6 d6Var : list) {
                if (!z5 && f6.h0(d6Var.f16154c)) {
                }
                arrayList.add(new zzqb(d6Var));
            }
            return arrayList;
        } catch (InterruptedException e5) {
            e = e5;
            this.f16604g.b().r().c("Failed to query user properties. appId", C1381t2.z(zzrVar.f16749a), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e6) {
            e = e6;
            this.f16604g.b().r().c("Failed to query user properties. appId", C1381t2.z(zzrVar.f16749a), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // r4.InterfaceC2331f
    public final void D0(zzr zzrVar) {
        S1(zzrVar, false);
        R1(new Z2(this, zzrVar));
    }

    @Override // r4.InterfaceC2331f
    public final void E1(zzr zzrVar) {
        AbstractC2546k.f(zzrVar.f16749a);
        AbstractC2546k.l(zzrVar.f16744X0);
        Q1(new RunnableC1327l3(this, zzrVar));
    }

    @Override // r4.InterfaceC2331f
    public final List F1(String str, String str2, zzr zzrVar) {
        S1(zzrVar, false);
        String str3 = zzrVar.f16749a;
        AbstractC2546k.l(str3);
        try {
            return (List) this.f16604g.f().s(new CallableC1299h3(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e5) {
            this.f16604g.b().r().b("Failed to get conditional user properties", e5);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // r4.InterfaceC2331f
    public final String I0(zzr zzrVar) {
        S1(zzrVar, false);
        return this.f16604g.i(zzrVar);
    }

    @Override // r4.InterfaceC2331f
    public final void I1(long j5, String str, String str2, String str3) {
        R1(new RunnableC1257b3(this, str2, str3, str, j5));
    }

    @Override // r4.InterfaceC2331f
    public final void N(zzr zzrVar, final zzpc zzpcVar, final InterfaceC2337l interfaceC2337l) {
        W5 w5 = this.f16604g;
        if (w5.D0().P(null, AbstractC1298h2.f16234Q0)) {
            S1(zzrVar, false);
            final String str = (String) AbstractC2546k.l(zzrVar.f16749a);
            this.f16604g.f().A(new Runnable() { // from class: r4.D
                @Override // java.lang.Runnable
                public final void run() {
                    BinderC1382t3.X1(BinderC1382t3.this, str, zzpcVar, interfaceC2337l);
                }
            });
        } else {
            try {
                interfaceC2337l.q0(new zzpe(Collections.EMPTY_LIST));
                w5.b().v().a("[sgtm] Client upload is not enabled on the service side.");
            } catch (RemoteException e5) {
                this.f16604g.b().w().b("[sgtm] UploadBatchesCallback failed.", e5);
            }
        }
    }

    @Override // r4.InterfaceC2331f
    public final void O0(zzai zzaiVar) {
        AbstractC2546k.l(zzaiVar);
        AbstractC2546k.l(zzaiVar.f16708c);
        AbstractC2546k.f(zzaiVar.f16706a);
        T1(zzaiVar.f16706a, true);
        R1(new RunnableC1278e3(this, new zzai(zzaiVar)));
    }

    @Override // r4.InterfaceC2331f
    public final void P(final Bundle bundle, final zzr zzrVar) {
        S1(zzrVar, false);
        final String str = zzrVar.f16749a;
        AbstractC2546k.l(str);
        R1(new Runnable() { // from class: r4.F
            @Override // java.lang.Runnable
            public final void run() {
                BinderC1382t3.O1(BinderC1382t3.this, bundle, str, zzrVar);
            }
        });
    }

    final void P1(zzbh zzbhVar, zzr zzrVar) {
        if (!((Boolean) AbstractC1298h2.f16297o1.a(null)).booleanValue()) {
            W5 w5 = this.f16604g;
            Q2 K02 = w5.K0();
            String str = zzrVar.f16749a;
            if (!K02.N(str)) {
                U1(zzbhVar, zzrVar);
                return;
            }
            w5.b().v().b("EES config found for", str);
        }
        W5 w52 = this.f16604g;
        Q2 K03 = w52.K0();
        String str2 = zzrVar.f16749a;
        C0933d0 c0933d0 = TextUtils.isEmpty(str2) ? null : (C0933d0) K03.f15899j.c(str2);
        if (c0933d0 == null) {
            this.f16604g.b().v().b("EES not loaded for", zzrVar.f16749a);
            U1(zzbhVar, zzrVar);
            return;
        }
        try {
            Map S5 = w52.e().S(zzbhVar.f16720b.J2(), true);
            String str3 = zzbhVar.f16719a;
            String a5 = r4.J.a(str3);
            if (a5 != null) {
                str3 = a5;
            }
            if (c0933d0.e(new C0914b(str3, zzbhVar.f16722d, S5))) {
                if (c0933d0.g()) {
                    W5 w53 = this.f16604g;
                    w53.b().v().b("EES edited event", zzbhVar.f16719a);
                    U1(w53.e().J(c0933d0.a().b()), zzrVar);
                } else {
                    U1(zzbhVar, zzrVar);
                }
                if (c0933d0.f()) {
                    for (C0914b c0914b : c0933d0.a().c()) {
                        W5 w54 = this.f16604g;
                        w54.b().v().b("EES logging created event", c0914b.e());
                        U1(w54.e().J(c0914b), zzrVar);
                    }
                    return;
                }
                return;
            }
        } catch (com.google.android.gms.internal.measurement.D0 unused) {
            this.f16604g.b().r().c("EES error. appId, eventName", zzrVar.f16751b, zzbhVar.f16719a);
        }
        this.f16604g.b().v().b("EES was not applied to event", zzbhVar.f16719a);
        U1(zzbhVar, zzrVar);
    }

    final void Q1(Runnable runnable) {
        AbstractC2546k.l(runnable);
        W5 w5 = this.f16604g;
        if (w5.f().E()) {
            runnable.run();
        } else {
            w5.f().B(runnable);
        }
    }

    @Override // r4.InterfaceC2331f
    public final byte[] R0(zzbh zzbhVar, String str) {
        AbstractC2546k.f(str);
        AbstractC2546k.l(zzbhVar);
        T1(str, true);
        W5 w5 = this.f16604g;
        C1367r2 q5 = w5.b().q();
        C1333m2 H02 = w5.H0();
        String str2 = zzbhVar.f16719a;
        q5.b("Log and bundle. event", H02.d(str2));
        long b5 = w5.d().b() / 1000000;
        try {
            byte[] bArr = (byte[]) w5.f().t(new CallableC1355p3(this, zzbhVar, str)).get();
            if (bArr == null) {
                w5.b().r().b("Log and bundle returned null. appId", C1381t2.z(str));
                bArr = new byte[0];
            }
            w5.b().q().d("Log and bundle processed. event, size, time_ms", w5.H0().d(str2), Integer.valueOf(bArr.length), Long.valueOf((w5.d().b() / 1000000) - b5));
            return bArr;
        } catch (InterruptedException e5) {
            e = e5;
            W5 w52 = this.f16604g;
            w52.b().r().d("Failed to log and bundle. appId, event, error", C1381t2.z(str), w52.H0().d(zzbhVar.f16719a), e);
            return null;
        } catch (ExecutionException e6) {
            e = e6;
            W5 w522 = this.f16604g;
            w522.b().r().d("Failed to log and bundle. appId, event, error", C1381t2.z(str), w522.H0().d(zzbhVar.f16719a), e);
            return null;
        }
    }

    final void R1(Runnable runnable) {
        AbstractC2546k.l(runnable);
        W5 w5 = this.f16604g;
        if (w5.f().E()) {
            runnable.run();
        } else {
            w5.f().A(runnable);
        }
    }

    @Override // r4.InterfaceC2331f
    public final void S0(zzai zzaiVar, zzr zzrVar) {
        AbstractC2546k.l(zzaiVar);
        AbstractC2546k.l(zzaiVar.f16708c);
        S1(zzrVar, false);
        zzai zzaiVar2 = new zzai(zzaiVar);
        zzaiVar2.f16706a = zzrVar.f16749a;
        R1(new RunnableC1264c3(this, zzaiVar2, zzrVar));
    }

    @Override // r4.InterfaceC2331f
    public final void V0(zzqb zzqbVar, zzr zzrVar) {
        AbstractC2546k.l(zzqbVar);
        S1(zzrVar, false);
        R1(new RunnableC1362q3(this, zzqbVar, zzrVar));
    }

    final zzbh V1(zzbh zzbhVar, zzr zzrVar) {
        zzbf zzbfVar;
        if ("_cmp".equals(zzbhVar.f16719a) && (zzbfVar = zzbhVar.f16720b) != null && zzbfVar.zza() != 0) {
            String N22 = zzbfVar.N2("_cis");
            if ("referrer broadcast".equals(N22) || "referrer API".equals(N22)) {
                this.f16604g.b().u().b("Event has been filtered ", zzbhVar.toString());
                return new zzbh("_cmpx", zzbfVar, zzbhVar.f16721c, zzbhVar.f16722d);
            }
        }
        return zzbhVar;
    }

    @Override // r4.InterfaceC2331f
    public final void a1(final zzr zzrVar) {
        AbstractC2546k.f(zzrVar.f16749a);
        AbstractC2546k.l(zzrVar.f16744X0);
        Q1(new Runnable() { // from class: r4.C
            @Override // java.lang.Runnable
            public final void run() {
                BinderC1382t3.g(BinderC1382t3.this, zzrVar);
            }
        });
    }

    @Override // r4.InterfaceC2331f
    public final List c0(String str, String str2, String str3) {
        T1(str, true);
        try {
            return (List) this.f16604g.f().s(new CallableC1306i3(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e5) {
            this.f16604g.b().r().b("Failed to get conditional user properties as", e5);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // r4.InterfaceC2331f
    public final void e0(final zzr zzrVar) {
        AbstractC2546k.f(zzrVar.f16749a);
        AbstractC2546k.l(zzrVar.f16744X0);
        Q1(new Runnable() { // from class: r4.E
            @Override // java.lang.Runnable
            public final void run() {
                BinderC1382t3.M1(BinderC1382t3.this, zzrVar);
            }
        });
    }

    @Override // r4.InterfaceC2331f
    public final void g0(final zzr zzrVar, final Bundle bundle, final InterfaceC2334i interfaceC2334i) {
        S1(zzrVar, false);
        final String str = (String) AbstractC2546k.l(zzrVar.f16749a);
        this.f16604g.f().A(new Runnable() { // from class: r4.B
            @Override // java.lang.Runnable
            public final void run() {
                BinderC1382t3.N1(BinderC1382t3.this, zzrVar, bundle, interfaceC2334i, str);
            }
        });
    }

    @Override // r4.InterfaceC2331f
    public final void k0(zzbh zzbhVar, String str, String str2) {
        AbstractC2546k.l(zzbhVar);
        AbstractC2546k.f(str);
        T1(str, true);
        R1(new RunnableC1348o3(this, zzbhVar, str));
    }

    @Override // r4.InterfaceC2331f
    public final void p1(zzr zzrVar) {
        S1(zzrVar, false);
        R1(new RunnableC1250a3(this, zzrVar));
    }

    @Override // r4.InterfaceC2331f
    public final void q(zzr zzrVar) {
        String str = zzrVar.f16749a;
        AbstractC2546k.f(str);
        T1(str, false);
        R1(new RunnableC1320k3(this, zzrVar));
    }

    @Override // r4.InterfaceC2331f
    public final List r0(zzr zzrVar, Bundle bundle) {
        S1(zzrVar, false);
        AbstractC2546k.l(zzrVar.f16749a);
        W5 w5 = this.f16604g;
        if (!w5.D0().P(null, AbstractC1298h2.f16279i1)) {
            try {
                return (List) this.f16604g.f().s(new CallableC1375s3(this, zzrVar, bundle)).get();
            } catch (InterruptedException | ExecutionException e5) {
                this.f16604g.b().r().c("Failed to get trigger URIs. appId", C1381t2.z(zzrVar.f16749a), e5);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) w5.f().t(new CallableC1368r3(this, zzrVar, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e6) {
            this.f16604g.b().r().c("Failed to get trigger URIs. appId", C1381t2.z(zzrVar.f16749a), e6);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // r4.InterfaceC2331f
    public final void s1(final zzr zzrVar, final zzag zzagVar) {
        if (this.f16604g.D0().P(null, AbstractC1298h2.f16234Q0)) {
            S1(zzrVar, false);
            R1(new Runnable() { // from class: r4.A
                @Override // java.lang.Runnable
                public final void run() {
                    BinderC1382t3.k(BinderC1382t3.this, zzrVar, zzagVar);
                }
            });
        }
    }

    @Override // r4.InterfaceC2331f
    public final void t(zzbh zzbhVar, zzr zzrVar) {
        AbstractC2546k.l(zzbhVar);
        S1(zzrVar, false);
        R1(new RunnableC1341n3(this, zzbhVar, zzrVar));
    }

    @Override // r4.InterfaceC2331f
    public final void x0(zzr zzrVar) {
        S1(zzrVar, false);
        R1(new RunnableC1313j3(this, zzrVar));
    }

    @Override // r4.InterfaceC2331f
    public final List z0(String str, String str2, String str3, boolean z5) {
        T1(str, true);
        try {
            List<d6> list = (List) this.f16604g.f().s(new CallableC1292g3(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (d6 d6Var : list) {
                if (!z5 && f6.h0(d6Var.f16154c)) {
                }
                arrayList.add(new zzqb(d6Var));
            }
            return arrayList;
        } catch (InterruptedException e5) {
            e = e5;
            this.f16604g.b().r().c("Failed to get user properties as. appId", C1381t2.z(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e6) {
            e = e6;
            this.f16604g.b().r().c("Failed to get user properties as. appId", C1381t2.z(str), e);
            return Collections.EMPTY_LIST;
        }
    }
}
