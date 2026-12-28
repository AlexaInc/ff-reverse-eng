package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.AbstractC1000k4;
import com.google.android.gms.internal.measurement.zzdh;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X2 implements InterfaceC1403w3 {

    /* renamed from: H, reason: collision with root package name */
    private static volatile X2 f16031H;

    /* renamed from: A, reason: collision with root package name */
    private long f16032A;

    /* renamed from: B, reason: collision with root package name */
    private volatile Boolean f16033B;

    /* renamed from: C, reason: collision with root package name */
    private volatile boolean f16034C;

    /* renamed from: D, reason: collision with root package name */
    private int f16035D;

    /* renamed from: E, reason: collision with root package name */
    private int f16036E;

    /* renamed from: G, reason: collision with root package name */
    final long f16038G;

    /* renamed from: a, reason: collision with root package name */
    private final Context f16039a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16040b;

    /* renamed from: c, reason: collision with root package name */
    private final String f16041c;

    /* renamed from: d, reason: collision with root package name */
    private final String f16042d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16043e;

    /* renamed from: f, reason: collision with root package name */
    private final C1281f f16044f;

    /* renamed from: g, reason: collision with root package name */
    private final C1316k f16045g;

    /* renamed from: h, reason: collision with root package name */
    private final G2 f16046h;

    /* renamed from: i, reason: collision with root package name */
    private final C1381t2 f16047i;

    /* renamed from: j, reason: collision with root package name */
    private final U2 f16048j;

    /* renamed from: k, reason: collision with root package name */
    private final C1398v5 f16049k;

    /* renamed from: l, reason: collision with root package name */
    private final f6 f16050l;

    /* renamed from: m, reason: collision with root package name */
    private final C1333m2 f16051m;

    /* renamed from: n, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f16052n;

    /* renamed from: o, reason: collision with root package name */
    private final C4 f16053o;

    /* renamed from: p, reason: collision with root package name */
    private final C1342n4 f16054p;

    /* renamed from: q, reason: collision with root package name */
    private final C1400w0 f16055q;

    /* renamed from: r, reason: collision with root package name */
    private final C1376s4 f16056r;

    /* renamed from: s, reason: collision with root package name */
    private final String f16057s;

    /* renamed from: t, reason: collision with root package name */
    private C1326l2 f16058t;

    /* renamed from: u, reason: collision with root package name */
    private C1301h5 f16059u;

    /* renamed from: v, reason: collision with root package name */
    private C1413y f16060v;

    /* renamed from: w, reason: collision with root package name */
    private C1312j2 f16061w;

    /* renamed from: x, reason: collision with root package name */
    private C1390u4 f16062x;

    /* renamed from: z, reason: collision with root package name */
    private Boolean f16064z;

    /* renamed from: y, reason: collision with root package name */
    private boolean f16063y = false;

    /* renamed from: F, reason: collision with root package name */
    private final AtomicInteger f16037F = new AtomicInteger(0);

    X2(B3 b32) {
        AbstractC2546k.l(b32);
        Context context = b32.f15729a;
        C1281f c1281f = new C1281f(context);
        this.f16044f = c1281f;
        AbstractC1284f2.f16167a = c1281f;
        this.f16039a = context;
        this.f16040b = b32.f15730b;
        this.f16041c = b32.f15731c;
        this.f16042d = b32.f15732d;
        this.f16043e = b32.f15736h;
        this.f16033B = b32.f15733e;
        this.f16057s = b32.f15738j;
        this.f16034C = true;
        AbstractC1000k4.d(context);
        com.google.android.gms.common.util.e d5 = com.google.android.gms.common.util.h.d();
        this.f16052n = d5;
        Long l5 = b32.f15737i;
        this.f16038G = l5 != null ? l5.longValue() : d5.a();
        this.f16045g = new C1316k(this);
        G2 g22 = new G2(this);
        g22.l();
        this.f16046h = g22;
        C1381t2 c1381t2 = new C1381t2(this);
        c1381t2.l();
        this.f16047i = c1381t2;
        f6 f6Var = new f6(this);
        f6Var.l();
        this.f16050l = f6Var;
        this.f16051m = new C1333m2(new A3(b32, this));
        this.f16055q = new C1400w0(this);
        C4 c42 = new C4(this);
        c42.j();
        this.f16053o = c42;
        C1342n4 c1342n4 = new C1342n4(this);
        c1342n4.j();
        this.f16054p = c1342n4;
        C1398v5 c1398v5 = new C1398v5(this);
        c1398v5.j();
        this.f16049k = c1398v5;
        C1376s4 c1376s4 = new C1376s4(this);
        c1376s4.l();
        this.f16056r = c1376s4;
        U2 u22 = new U2(this);
        u22.l();
        this.f16048j = u22;
        zzdh zzdhVar = b32.f15735g;
        boolean z5 = zzdhVar == null || zzdhVar.f14952b == 0;
        if (context.getApplicationContext() instanceof Application) {
            x(c1342n4);
            if (c1342n4.f16617a.f16039a.getApplicationContext() instanceof Application) {
                Application application = (Application) c1342n4.f16617a.f16039a.getApplicationContext();
                if (c1342n4.f16443c == null) {
                    c1342n4.f16443c = new C1335m4(c1342n4);
                }
                if (z5) {
                    application.unregisterActivityLifecycleCallbacks(c1342n4.f16443c);
                    application.registerActivityLifecycleCallbacks(c1342n4.f16443c);
                    C1381t2 c1381t22 = c1342n4.f16617a.f16047i;
                    y(c1381t22);
                    c1381t22.v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            y(c1381t2);
            c1381t2.w().a("Application context is not an Application");
        }
        u22.A(new W2(this, b32));
    }

    public static X2 J(Context context, zzdh zzdhVar, Long l5) {
        Bundle bundle;
        if (zzdhVar != null && (zzdhVar.f14955e == null || zzdhVar.f14956f == null)) {
            zzdhVar = new zzdh(zzdhVar.f14951a, zzdhVar.f14952b, zzdhVar.f14953c, zzdhVar.f14954d, null, null, zzdhVar.f14957g, null);
        }
        AbstractC2546k.l(context);
        AbstractC2546k.l(context.getApplicationContext());
        if (f16031H == null) {
            synchronized (X2.class) {
                try {
                    if (f16031H == null) {
                        f16031H = new X2(new B3(context, zzdhVar, l5));
                    }
                } finally {
                }
            }
        } else if (zzdhVar != null && (bundle = zzdhVar.f14957g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            AbstractC2546k.l(f16031H);
            f16031H.f16033B = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        AbstractC2546k.l(f16031H);
        return f16031H;
    }

    public static /* synthetic */ void g(X2 x22, String str, int i5, Throwable th, byte[] bArr, Map map) {
        int i6;
        BroadcastOptions makeBasic;
        BroadcastOptions shareIdentityEnabled;
        Bundle bundle;
        if (i5 == 200 || i5 == 204) {
            i6 = i5;
        } else {
            i6 = 304;
            if (i5 != 304) {
                i6 = i5;
                C1381t2 c1381t2 = x22.f16047i;
                y(c1381t2);
                c1381t2.w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i6), th);
            }
        }
        if (th == null) {
            G2 g22 = x22.f16046h;
            w(g22);
            g22.f15813v.a(true);
            if (bArr == null || bArr.length == 0) {
                C1381t2 c1381t22 = x22.f16047i;
                y(c1381t22);
                c1381t22.q().a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String optString = jSONObject.optString("deeplink", "");
                if (TextUtils.isEmpty(optString)) {
                    C1381t2 c1381t23 = x22.f16047i;
                    y(c1381t23);
                    c1381t23.q().a("Deferred Deep Link is empty.");
                    return;
                }
                String optString2 = jSONObject.optString("gclid", "");
                String optString3 = jSONObject.optString("gbraid", "");
                String optString4 = jSONObject.optString("gad_source", "");
                double optDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle2 = new Bundle();
                f6 f6Var = x22.f16050l;
                w(f6Var);
                X2 x23 = f6Var.f16617a;
                if (!TextUtils.isEmpty(optString)) {
                    Context context = x23.f16039a;
                    List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(optString)), 0);
                    if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
                        if (!TextUtils.isEmpty(optString3)) {
                            bundle2.putString("gbraid", optString3);
                        }
                        if (!TextUtils.isEmpty(optString4)) {
                            bundle2.putString("gad_source", optString4);
                        }
                        bundle2.putString("gclid", optString2);
                        bundle2.putString("_cis", "ddp");
                        x22.f16054p.F("auto", "_cmp", bundle2);
                        w(f6Var);
                        if (TextUtils.isEmpty(optString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor edit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            edit.putString("deeplink", optString);
                            edit.putLong("timestamp", Double.doubleToRawLongBits(optDouble));
                            if (edit.commit()) {
                                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                Context context2 = f6Var.f16617a.f16039a;
                                if (Build.VERSION.SDK_INT < 34) {
                                    context2.sendBroadcast(intent);
                                    return;
                                }
                                makeBasic = BroadcastOptions.makeBasic();
                                shareIdentityEnabled = makeBasic.setShareIdentityEnabled(true);
                                bundle = shareIdentityEnabled.toBundle();
                                context2.sendBroadcast(intent, null, bundle);
                                return;
                            }
                            return;
                        } catch (RuntimeException e5) {
                            C1381t2 c1381t24 = f6Var.f16617a.f16047i;
                            y(c1381t24);
                            c1381t24.r().b("Failed to persist Deferred Deep Link. exception", e5);
                            return;
                        }
                    }
                }
                C1381t2 c1381t25 = x22.f16047i;
                y(c1381t25);
                c1381t25.w().d("Deferred Deep Link validation failed. gclid, gbraid, deep link", optString2, optString3, optString);
                return;
            } catch (JSONException e6) {
                C1381t2 c1381t26 = x22.f16047i;
                y(c1381t26);
                c1381t26.r().b("Failed to parse the Deferred Deep Link response. exception", e6);
                return;
            }
        }
        C1381t2 c1381t27 = x22.f16047i;
        y(c1381t27);
        c1381t27.w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i6), th);
    }

    static /* synthetic */ void h(X2 x22, B3 b32) {
        U2 u22 = x22.f16048j;
        y(u22);
        u22.h();
        C1316k c1316k = x22.f16045g;
        c1316k.I();
        C1413y c1413y = new C1413y(x22);
        c1413y.l();
        x22.f16060v = c1413y;
        zzdh zzdhVar = b32.f15735g;
        C1312j2 c1312j2 = new C1312j2(x22, b32.f15734f, zzdhVar == null ? 0L : zzdhVar.f14951a);
        c1312j2.j();
        x22.f16061w = c1312j2;
        C1326l2 c1326l2 = new C1326l2(x22);
        c1326l2.j();
        x22.f16058t = c1326l2;
        C1301h5 c1301h5 = new C1301h5(x22);
        c1301h5.j();
        x22.f16059u = c1301h5;
        f6 f6Var = x22.f16050l;
        f6Var.m();
        x22.f16046h.m();
        x22.f16061w.k();
        C1390u4 c1390u4 = new C1390u4(x22);
        c1390u4.j();
        x22.f16062x = c1390u4;
        c1390u4.k();
        C1381t2 c1381t2 = x22.f16047i;
        y(c1381t2);
        C1367r2 u5 = c1381t2.u();
        c1316k.B();
        u5.b("App measurement initialized, version", 119002L);
        y(c1381t2);
        c1381t2.u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String t5 = c1312j2.t();
        if (TextUtils.isEmpty(x22.f16040b)) {
            w(f6Var);
            if (f6Var.c0(t5, c1316k.K())) {
                y(c1381t2);
                c1381t2.u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                y(c1381t2);
                c1381t2.u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(t5)));
            }
        }
        y(c1381t2);
        c1381t2.q().a("Debug-level message logging enabled");
        int i5 = x22.f16035D;
        AtomicInteger atomicInteger = x22.f16037F;
        if (i5 != atomicInteger.get()) {
            y(c1381t2);
            c1381t2.r().c("Not all components initialized", Integer.valueOf(x22.f16035D), Integer.valueOf(atomicInteger.get()));
        }
        x22.f16063y = true;
    }

    static final void u() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void v(AbstractC1415y1 abstractC1415y1) {
        if (abstractC1415y1 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void w(AbstractC1389u3 abstractC1389u3) {
        if (abstractC1389u3 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void x(Z1 z12) {
        if (z12 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!z12.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(z12.getClass())));
        }
    }

    private static final void y(AbstractC1396v3 abstractC1396v3) {
        if (abstractC1396v3 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC1396v3.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1396v3.getClass())));
        }
    }

    public final C1400w0 A() {
        C1400w0 c1400w0 = this.f16055q;
        v(c1400w0);
        return c1400w0;
    }

    public final C1316k B() {
        return this.f16045g;
    }

    public final C1413y C() {
        y(this.f16060v);
        return this.f16060v;
    }

    public final C1312j2 D() {
        x(this.f16061w);
        return this.f16061w;
    }

    public final C1326l2 E() {
        x(this.f16058t);
        return this.f16058t;
    }

    public final C1333m2 F() {
        return this.f16051m;
    }

    public final C1381t2 G() {
        C1381t2 c1381t2 = this.f16047i;
        if (c1381t2 == null || !c1381t2.n()) {
            return null;
        }
        return c1381t2;
    }

    public final G2 H() {
        G2 g22 = this.f16046h;
        w(g22);
        return g22;
    }

    final U2 I() {
        return this.f16048j;
    }

    public final C1342n4 K() {
        C1342n4 c1342n4 = this.f16054p;
        x(c1342n4);
        return c1342n4;
    }

    public final C1376s4 L() {
        C1376s4 c1376s4 = this.f16056r;
        y(c1376s4);
        return c1376s4;
    }

    public final C1390u4 M() {
        v(this.f16062x);
        return this.f16062x;
    }

    public final C4 N() {
        C4 c42 = this.f16053o;
        x(c42);
        return c42;
    }

    public final C1301h5 O() {
        x(this.f16059u);
        return this.f16059u;
    }

    public final C1398v5 P() {
        C1398v5 c1398v5 = this.f16049k;
        x(c1398v5);
        return c1398v5;
    }

    public final f6 Q() {
        f6 f6Var = this.f16050l;
        w(f6Var);
        return f6Var;
    }

    public final String R() {
        if (this.f16045g.P(null, AbstractC1298h2.f16303q1)) {
            return null;
        }
        return this.f16040b;
    }

    public final String S() {
        if (this.f16045g.P(null, AbstractC1298h2.f16303q1)) {
            return null;
        }
        return this.f16041c;
    }

    public final String T() {
        return this.f16042d;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1403w3
    public final C1281f a() {
        return this.f16044f;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1403w3
    public final C1381t2 b() {
        C1381t2 c1381t2 = this.f16047i;
        y(c1381t2);
        return c1381t2;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1403w3
    public final Context c() {
        return this.f16039a;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1403w3
    public final com.google.android.gms.common.util.e d() {
        return this.f16052n;
    }

    public final String e() {
        return this.f16057s;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1403w3
    public final U2 f() {
        U2 u22 = this.f16048j;
        y(u22);
        return u22;
    }

    final void i() {
        this.f16037F.incrementAndGet();
    }

    final void j() {
        this.f16035D++;
    }

    final void k(boolean z5) {
        this.f16033B = Boolean.valueOf(z5);
    }

    public final void l(boolean z5) {
        U2 u22 = this.f16048j;
        y(u22);
        u22.h();
        this.f16034C = z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0119, code lost:
    
        if (r6.t() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (r6.f0() == false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void m(com.google.android.gms.internal.measurement.zzdh r14) {
        /*
            Method dump skipped, instructions count: 1287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.X2.m(com.google.android.gms.internal.measurement.zzdh):void");
    }

    public final boolean n() {
        return this.f16033B != null && this.f16033B.booleanValue();
    }

    public final boolean o() {
        return z() == 0;
    }

    public final boolean p() {
        U2 u22 = this.f16048j;
        y(u22);
        u22.h();
        return this.f16034C;
    }

    public final boolean q() {
        return TextUtils.isEmpty(this.f16040b);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final boolean r() {
        /*
            r6 = this;
            boolean r0 = r6.f16063y
            if (r0 == 0) goto Lc3
            com.google.android.gms.measurement.internal.U2 r0 = r6.f16048j
            y(r0)
            r0.h()
            java.lang.Boolean r0 = r6.f16064z
            if (r0 == 0) goto L31
            long r1 = r6.f16032A
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L31
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lbc
            com.google.android.gms.common.util.e r0 = r6.f16052n
            long r0 = r0.c()
            long r2 = r6.f16032A
            long r0 = r0 - r2
            long r0 = java.lang.Math.abs(r0)
            r2 = 1000(0x3e8, double:4.94E-321)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lbc
        L31:
            com.google.android.gms.common.util.e r0 = r6.f16052n
            long r0 = r0.c()
            r6.f16032A = r0
            com.google.android.gms.measurement.internal.f6 r0 = r6.f16050l
            w(r0)
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r1 = r0.b0(r1)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L75
            w(r0)
            java.lang.String r1 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r1 = r0.b0(r1)
            if (r1 == 0) goto L75
            android.content.Context r1 = r6.f16039a
            I3.d r4 = I3.e.a(r1)
            boolean r4 = r4.f()
            if (r4 != 0) goto L73
            com.google.android.gms.measurement.internal.k r4 = r6.f16045g
            boolean r4 = r4.k()
            if (r4 != 0) goto L73
            boolean r4 = com.google.android.gms.measurement.internal.f6.j0(r1)
            if (r4 == 0) goto L75
            boolean r1 = com.google.android.gms.measurement.internal.f6.l0(r1, r3)
            if (r1 == 0) goto L75
        L73:
            r1 = 1
            goto L76
        L75:
            r1 = 0
        L76:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r6.f16064z = r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lbc
            w(r0)
            com.google.android.gms.measurement.internal.j2 r1 = r6.D()
            java.lang.String r1 = r1.v()
            com.google.android.gms.measurement.internal.j2 r4 = r6.D()
            java.lang.String r4 = r4.s()
            boolean r0 = r0.U(r1, r4)
            if (r0 != 0) goto Lb6
            com.google.android.gms.measurement.internal.k r0 = r6.f16045g
            r1 = 0
            com.google.android.gms.measurement.internal.g2 r4 = com.google.android.gms.measurement.internal.AbstractC1298h2.f16303q1
            boolean r0 = r0.P(r1, r4)
            if (r0 != 0) goto Lb5
            com.google.android.gms.measurement.internal.j2 r0 = r6.D()
            java.lang.String r0 = r0.s()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lb5
            goto Lb6
        Lb5:
            r2 = 0
        Lb6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r6.f16064z = r0
        Lbc:
            java.lang.Boolean r0 = r6.f16064z
            boolean r0 = r0.booleanValue()
            return r0
        Lc3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "AppMeasurement is not initialized"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.X2.r():boolean");
    }

    public final boolean s() {
        return this.f16043e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
    
        if (r3.y0() >= 234200) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t() {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.X2.t():boolean");
    }

    public final int z() {
        U2 u22 = this.f16048j;
        y(u22);
        u22.h();
        C1316k c1316k = this.f16045g;
        if (c1316k.i()) {
            return 1;
        }
        y(u22);
        u22.h();
        if (!this.f16034C) {
            return 8;
        }
        G2 g22 = this.f16046h;
        w(g22);
        Boolean u5 = g22.u();
        if (u5 != null) {
            return u5.booleanValue() ? 0 : 3;
        }
        C1281f c1281f = c1316k.f16617a.f16044f;
        Boolean F5 = c1316k.F("firebase_analytics_collection_enabled");
        return F5 != null ? F5.booleanValue() ? 0 : 4 : (this.f16033B == null || this.f16033B.booleanValue()) ? 0 : 7;
    }
}
