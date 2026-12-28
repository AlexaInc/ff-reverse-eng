package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.C0922b7;
import com.google.android.gms.internal.measurement.EnumC1027n4;
import com.google.android.gms.internal.measurement.EnumC1036o4;
import com.google.android.gms.measurement.internal.C1342n4;
import com.google.android.gms.measurement.internal.zzov;
import com.google.common.collect.j;
import j$.util.Comparator;
import j$.util.Objects;
import j$.util.function.Function;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import y.C2504a;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.measurement.internal.n4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1342n4 extends Z1 {

    /* renamed from: c, reason: collision with root package name */
    protected C1335m4 f16443c;

    /* renamed from: d, reason: collision with root package name */
    private r4.M f16444d;

    /* renamed from: e, reason: collision with root package name */
    private final Set f16445e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f16446f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference f16447g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f16448h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f16449i;

    /* renamed from: j, reason: collision with root package name */
    private int f16450j;

    /* renamed from: k, reason: collision with root package name */
    private AbstractC1392v f16451k;

    /* renamed from: l, reason: collision with root package name */
    private AbstractC1392v f16452l;

    /* renamed from: m, reason: collision with root package name */
    private PriorityQueue f16453m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f16454n;

    /* renamed from: o, reason: collision with root package name */
    private C1417y3 f16455o;

    /* renamed from: p, reason: collision with root package name */
    private final AtomicLong f16456p;

    /* renamed from: q, reason: collision with root package name */
    private long f16457q;

    /* renamed from: r, reason: collision with root package name */
    final j6 f16458r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f16459s;

    /* renamed from: t, reason: collision with root package name */
    private AbstractC1392v f16460t;

    /* renamed from: u, reason: collision with root package name */
    private SharedPreferences.OnSharedPreferenceChangeListener f16461u;

    /* renamed from: v, reason: collision with root package name */
    private AbstractC1392v f16462v;

    /* renamed from: w, reason: collision with root package name */
    private final e6 f16463w;

    protected C1342n4(X2 x22) {
        super(x22);
        this.f16445e = new CopyOnWriteArraySet();
        this.f16448h = new Object();
        this.f16449i = false;
        this.f16450j = 1;
        this.f16459s = true;
        this.f16463w = new C1265c4(this);
        this.f16447g = new AtomicReference();
        this.f16455o = C1417y3.f16682c;
        this.f16457q = -1L;
        this.f16456p = new AtomicLong(0L);
        this.f16458r = new j6(x22);
    }

    static /* bridge */ /* synthetic */ int e0(C1342n4 c1342n4, Throwable th) {
        String message = th.getMessage();
        c1342n4.f16454n = false;
        if (message == null) {
            return 2;
        }
        if (!(th instanceof IllegalStateException) && !message.contains("garbage collected") && !th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (!message.contains("Background")) {
            return 1;
        }
        c1342n4.f16454n = true;
        return 1;
    }

    private final r4.Z f0(final zzpa zzpaVar) {
        try {
            URL url = new URI(zzpaVar.f16728c).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String u5 = this.f16617a.D().u();
            X2 x22 = this.f16617a;
            C1367r2 v5 = x22.b().v();
            Long valueOf = Long.valueOf(zzpaVar.f16726a);
            v5.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", valueOf, zzpaVar.f16728c, Integer.valueOf(zzpaVar.f16727b.length));
            if (!TextUtils.isEmpty(zzpaVar.f16732g)) {
                x22.b().v().c("[sgtm] Uploading data from app. row_id", valueOf, zzpaVar.f16732g);
            }
            HashMap hashMap = new HashMap();
            Bundle bundle = zzpaVar.f16729d;
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    hashMap.put(str, string);
                }
            }
            C1376s4 L5 = x22.L();
            byte[] bArr = zzpaVar.f16727b;
            InterfaceC1349o4 interfaceC1349o4 = new InterfaceC1349o4() { // from class: com.google.android.gms.measurement.internal.H3
                /* JADX WARN: Removed duplicated region for block: B:10:0x0065  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
                @Override // com.google.android.gms.measurement.internal.InterfaceC1349o4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
                    /*
                        r6 = this;
                        com.google.android.gms.measurement.internal.n4 r7 = com.google.android.gms.measurement.internal.C1342n4.this
                        r7.h()
                        com.google.android.gms.measurement.internal.zzpa r10 = r3
                        r11 = 200(0xc8, float:2.8E-43)
                        if (r8 == r11) goto L15
                        r11 = 204(0xcc, float:2.86E-43)
                        if (r8 == r11) goto L15
                        r11 = 304(0x130, float:4.26E-43)
                        if (r8 != r11) goto L2f
                        r8 = 304(0x130, float:4.26E-43)
                    L15:
                        if (r9 != 0) goto L2f
                        com.google.android.gms.measurement.internal.X2 r8 = r7.f16617a
                        com.google.android.gms.measurement.internal.t2 r8 = r8.b()
                        com.google.android.gms.measurement.internal.r2 r8 = r8.v()
                        long r0 = r10.f16726a
                        java.lang.Long r9 = java.lang.Long.valueOf(r0)
                        java.lang.String r11 = "[sgtm] Upload succeeded for row_id"
                        r8.b(r11, r9)
                        r4.Z r8 = r4.Z.SUCCESS
                        goto L6a
                    L2f:
                        com.google.android.gms.measurement.internal.X2 r11 = r7.f16617a
                        com.google.android.gms.measurement.internal.t2 r11 = r11.b()
                        com.google.android.gms.measurement.internal.r2 r11 = r11.w()
                        long r0 = r10.f16726a
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                        java.lang.String r2 = "[sgtm] Upload failed for row_id. response, exception"
                        r11.d(r2, r0, r1, r9)
                        com.google.android.gms.measurement.internal.g2 r9 = com.google.android.gms.measurement.internal.AbstractC1298h2.f16312u
                        r11 = 0
                        java.lang.Object r9 = r9.a(r11)
                        java.lang.String r9 = (java.lang.String) r9
                        java.lang.String r11 = ","
                        java.lang.String[] r9 = r9.split(r11)
                        java.util.List r9 = java.util.Arrays.asList(r9)
                        java.lang.String r8 = java.lang.String.valueOf(r8)
                        boolean r8 = r9.contains(r8)
                        if (r8 == 0) goto L68
                        r4.Z r8 = r4.Z.BACKOFF
                        goto L6a
                    L68:
                        r4.Z r8 = r4.Z.FAILURE
                    L6a:
                        java.util.concurrent.atomic.AtomicReference r9 = r2
                        com.google.android.gms.measurement.internal.X2 r11 = r7.f16617a
                        com.google.android.gms.measurement.internal.h5 r11 = r11.O()
                        com.google.android.gms.measurement.internal.zzag r0 = new com.google.android.gms.measurement.internal.zzag
                        long r1 = r10.f16726a
                        int r3 = r8.a()
                        long r4 = r10.f16731f
                        r0.<init>(r1, r3, r4)
                        r11.M(r0)
                        com.google.android.gms.measurement.internal.X2 r7 = r7.f16617a
                        com.google.android.gms.measurement.internal.t2 r7 = r7.b()
                        com.google.android.gms.measurement.internal.r2 r7 = r7.v()
                        java.lang.Long r10 = java.lang.Long.valueOf(r1)
                        java.lang.String r11 = "[sgtm] Updated status for row_id"
                        r7.c(r11, r10, r8)
                        monitor-enter(r9)
                        r9.set(r8)     // Catch: java.lang.Throwable -> L9e
                        r9.notifyAll()     // Catch: java.lang.Throwable -> L9e
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9e
                        return
                    L9e:
                        r0 = move-exception
                        r7 = r0
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9e
                        throw r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.H3.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
                }
            };
            L5.k();
            AbstractC2546k.l(url);
            AbstractC2546k.l(bArr);
            AbstractC2546k.l(interfaceC1349o4);
            L5.f16617a.f().z(new RunnableC1369r4(L5, u5, url, bArr, hashMap, interfaceC1349o4));
            try {
                X2 x23 = x22.Q().f16617a;
                long a5 = x23.d().a() + 60000;
                synchronized (atomicReference) {
                    for (long j5 = 60000; atomicReference.get() == null && j5 > 0; j5 = a5 - x23.d().a()) {
                        try {
                            atomicReference.wait(j5);
                        } finally {
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f16617a.b().w().a("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == null ? r4.Z.UNKNOWN : (r4.Z) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e5) {
            this.f16617a.b().r().d("[sgtm] Bad upload url for row_id", zzpaVar.f16728c, Long.valueOf(zzpaVar.f16726a), e5);
            return r4.Z.FAILURE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g0(Boolean bool, boolean z5) {
        h();
        i();
        X2 x22 = this.f16617a;
        x22.b().q().b("Setting app measurement enabled (FE)", bool);
        x22.H().x(bool);
        if (z5) {
            G2 H5 = x22.H();
            X2 x23 = H5.f16617a;
            H5.h();
            SharedPreferences.Editor edit = H5.p().edit();
            if (bool != null) {
                edit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                edit.remove("measurement_enabled_from_api");
            }
            edit.apply();
        }
        if (this.f16617a.p() || !(bool == null || bool.booleanValue())) {
            h0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h0() {
        C1342n4 c1342n4;
        h();
        X2 x22 = this.f16617a;
        String a5 = x22.H().f15806o.a();
        if (a5 == null) {
            c1342n4 = this;
        } else if ("unset".equals(a5)) {
            c1342n4 = this;
            c1342n4.b0("app", "_npa", null, x22.d().a());
        } else {
            b0("app", "_npa", Long.valueOf(true != "true".equals(a5) ? 0L : 1L), x22.d().a());
            c1342n4 = this;
        }
        if (!c1342n4.f16617a.o() || !c1342n4.f16459s) {
            x22.b().q().a("Updating Scion state (FE)");
            c1342n4.f16617a.O().I();
        } else {
            x22.b().q().a("Recording app launch after enabling measurement for the first time (FE)");
            v();
            c1342n4.f16617a.P().f16633e.a();
            x22.f().A(new O3(this));
        }
    }

    public static /* synthetic */ void o(C1342n4 c1342n4, SharedPreferences sharedPreferences, String str) {
        X2 x22 = c1342n4.f16617a;
        if (!x22.B().P(null, AbstractC1298h2.f16285k1)) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                x22.b().v().a("IABTCF_TCString change picked up in listener.");
                ((AbstractC1392v) AbstractC2546k.l(c1342n4.f16462v)).d(500L);
                return;
            }
            return;
        }
        if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            x22.b().v().a("IABTCF_TCString change picked up in listener.");
            ((AbstractC1392v) AbstractC2546k.l(c1342n4.f16462v)).d(500L);
        }
    }

    static /* synthetic */ void r(C1342n4 c1342n4, C1417y3 c1417y3, long j5, boolean z5, boolean z6) {
        c1342n4.h();
        c1342n4.i();
        X2 x22 = c1342n4.f16617a;
        C1417y3 t5 = x22.H().t();
        if (j5 <= c1342n4.f16457q && C1417y3.s(t5.b(), c1417y3.b())) {
            x22.b().u().b("Dropped out-of-date consent setting, proposed settings", c1417y3);
            return;
        }
        G2 H5 = x22.H();
        X2 x23 = H5.f16617a;
        H5.h();
        int b5 = c1417y3.b();
        if (!H5.B(b5)) {
            x22.b().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(c1417y3.b()));
            return;
        }
        X2 x24 = c1342n4.f16617a;
        SharedPreferences.Editor edit = H5.p().edit();
        edit.putString("consent_settings", c1417y3.q());
        edit.putInt("consent_source", b5);
        edit.apply();
        x22.b().v().b("Setting storage consent(FE)", c1417y3);
        c1342n4.f16457q = j5;
        if (x24.O().P()) {
            x24.O().K(z5);
        } else {
            x24.O().E(z5);
        }
        if (z6) {
            x24.O().s(new AtomicReference());
        }
    }

    static /* bridge */ /* synthetic */ void t(C1342n4 c1342n4, int i5) {
        if (c1342n4.f16451k == null) {
            c1342n4.f16451k = new M3(c1342n4, c1342n4.f16617a);
        }
        c1342n4.f16451k.d(i5 * 1000);
    }

    public static /* synthetic */ void w0(C1342n4 c1342n4, Bundle bundle) {
        Bundle bundle2;
        int i5;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            X2 x22 = c1342n4.f16617a;
            bundle2 = new Bundle(x22.H().f15793A.a());
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                i5 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = bundle.get(next);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    if (x22.Q().d0(obj)) {
                        x22.Q().F(c1342n4.f16463w, null, 27, null, null, 0);
                    }
                    x22.b().x().c("Invalid default event parameter type. Name, value", next, obj);
                } else if (f6.h0(next)) {
                    x22.b().x().b("Invalid default event parameter name. Name", next);
                } else if (obj == null) {
                    bundle2.remove(next);
                } else if (x22.Q().X("param", next, x22.B().v(null, false), obj)) {
                    x22.Q().G(bundle2, next, obj);
                }
            }
            x22.Q();
            int x5 = x22.B().x();
            if (bundle2.size() > x5) {
                for (String str : new TreeSet(bundle2.keySet())) {
                    i5++;
                    if (i5 > x5) {
                        bundle2.remove(str);
                    }
                }
                x22.Q().F(c1342n4.f16463w, null, 26, null, null, 0);
                x22.b().x().a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        X2 x23 = c1342n4.f16617a;
        x23.H().f15793A.b(bundle2);
        if (!bundle.isEmpty() || x23.B().P(null, AbstractC1298h2.f16267e1)) {
            c1342n4.f16617a.O().G(bundle2);
        }
    }

    public final void A() {
        h();
        X2 x22 = this.f16617a;
        if (x22.H().f15813v.b()) {
            x22.b().q().a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long a5 = x22.H().f15814w.a();
        x22.H().f15814w.b(1 + a5);
        x22.B();
        if (a5 >= 5) {
            x22.b().w().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            x22.H().f15813v.a(true);
        } else {
            if (this.f16460t == null) {
                this.f16460t = new V3(this, this.f16617a);
            }
            this.f16460t.d(0L);
        }
    }

    public final void B() {
        C1405w5 c1405w5;
        C1405w5 c1405w52;
        EnumC1036o4 enumC1036o4;
        h();
        X2 x22 = this.f16617a;
        x22.b().q().a("Handle tcf update.");
        SharedPreferences o5 = x22.H().o();
        HashMap hashMap = new HashMap();
        C1291g2 c1291g2 = AbstractC1298h2.f16285k1;
        if (((Boolean) c1291g2.a(null)).booleanValue()) {
            com.google.common.collect.i iVar = AbstractC1419y5.f16686a;
            EnumC1027n4 enumC1027n4 = EnumC1027n4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            EnumC1412x5 enumC1412x5 = EnumC1412x5.CONSENT;
            Map.Entry a5 = r4.l0.a(enumC1027n4, enumC1412x5);
            EnumC1027n4 enumC1027n42 = EnumC1027n4.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            EnumC1412x5 enumC1412x52 = EnumC1412x5.FLEXIBLE_LEGITIMATE_INTEREST;
            com.google.common.collect.j l5 = com.google.common.collect.j.l(a5, r4.l0.a(enumC1027n42, enumC1412x52), r4.l0.a(EnumC1027n4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, enumC1412x5), r4.l0.a(EnumC1027n4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, enumC1412x5), r4.l0.a(EnumC1027n4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, enumC1412x52), r4.l0.a(EnumC1027n4.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, enumC1412x52), r4.l0.a(EnumC1027n4.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, enumC1412x52));
            com.google.common.collect.k p5 = com.google.common.collect.k.p("CH");
            char[] cArr = new char[5];
            int a6 = AbstractC1419y5.a(o5, "IABTCF_CmpSdkID");
            int a7 = AbstractC1419y5.a(o5, "IABTCF_PolicyVersion");
            int a8 = AbstractC1419y5.a(o5, "IABTCF_gdprApplies");
            int a9 = AbstractC1419y5.a(o5, "IABTCF_PurposeOneTreatment");
            int a10 = AbstractC1419y5.a(o5, "IABTCF_EnableAdvertiserConsentMode");
            String b5 = AbstractC1419y5.b(o5, "IABTCF_PublisherCC");
            j.a c5 = com.google.common.collect.j.c();
            com.google.common.collect.z it = l5.keySet().iterator();
            while (it.hasNext()) {
                EnumC1027n4 enumC1027n43 = (EnumC1027n4) it.next();
                String b6 = AbstractC1419y5.b(o5, "IABTCF_PublisherRestrictions" + enumC1027n43.a());
                if (TextUtils.isEmpty(b6) || b6.length() < 755) {
                    enumC1036o4 = EnumC1036o4.PURPOSE_RESTRICTION_UNDEFINED;
                } else {
                    int digit = Character.digit(b6.charAt(754), 10);
                    enumC1036o4 = (digit < 0 || digit > EnumC1036o4.values().length || digit == 0) ? EnumC1036o4.PURPOSE_RESTRICTION_NOT_ALLOWED : digit != 1 ? digit != 2 ? EnumC1036o4.PURPOSE_RESTRICTION_UNDEFINED : EnumC1036o4.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST : EnumC1036o4.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                }
                c5.f(enumC1027n43, enumC1036o4);
            }
            com.google.common.collect.j c6 = c5.c();
            String b7 = AbstractC1419y5.b(o5, "IABTCF_PurposeConsents");
            String b8 = AbstractC1419y5.b(o5, "IABTCF_VendorConsents");
            boolean z5 = !TextUtils.isEmpty(b8) && b8.length() >= 755 && b8.charAt(754) == '1';
            String b9 = AbstractC1419y5.b(o5, "IABTCF_PurposeLegitimateInterests");
            String b10 = AbstractC1419y5.b(o5, "IABTCF_VendorLegitimateInterests");
            boolean z6 = !TextUtils.isEmpty(b10) && b10.length() >= 755 && b10.charAt(754) == '1';
            cArr[0] = '2';
            c1405w5 = new C1405w5(AbstractC1419y5.c(l5, c6, p5, cArr, a6, a10, a8, a7, a9, b5, b7, b9, z5, z6));
        } else {
            String b11 = AbstractC1419y5.b(o5, "IABTCF_VendorConsents");
            if (!"".equals(b11) && b11.length() > 754) {
                hashMap.put("GoogleConsent", String.valueOf(b11.charAt(754)));
            }
            int a11 = AbstractC1419y5.a(o5, "IABTCF_gdprApplies");
            if (a11 != -1) {
                hashMap.put("gdprApplies", String.valueOf(a11));
            }
            int a12 = AbstractC1419y5.a(o5, "IABTCF_EnableAdvertiserConsentMode");
            if (a12 != -1) {
                hashMap.put("EnableAdvertiserConsentMode", String.valueOf(a12));
            }
            int a13 = AbstractC1419y5.a(o5, "IABTCF_PolicyVersion");
            if (a13 != -1) {
                hashMap.put("PolicyVersion", String.valueOf(a13));
            }
            String b12 = AbstractC1419y5.b(o5, "IABTCF_PurposeConsents");
            if (!"".equals(b12)) {
                hashMap.put("PurposeConsents", b12);
            }
            int a14 = AbstractC1419y5.a(o5, "IABTCF_CmpSdkID");
            if (a14 != -1) {
                hashMap.put("CmpSdkID", String.valueOf(a14));
            }
            c1405w5 = new C1405w5(hashMap);
        }
        x22.b().v().b("Tcf preferences read", c1405w5);
        if (!x22.B().P(null, c1291g2)) {
            if (x22.H().C(c1405w5)) {
                Bundle a15 = c1405w5.a();
                x22.b().v().b("Consent generated from Tcf", a15);
                if (a15 != Bundle.EMPTY) {
                    T(a15, -30, x22.d().a());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", c1405w5.d());
                F("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        G2 H5 = x22.H();
        H5.h();
        String string = H5.p().getString("stored_tcf_param", "");
        HashMap hashMap2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            c1405w52 = new C1405w5(hashMap2);
        } else {
            for (String str : string.split(";")) {
                String[] split = str.split("=");
                if (split.length >= 2 && AbstractC1419y5.f16686a.contains(split[0])) {
                    hashMap2.put(split[0], split[1]);
                }
            }
            c1405w52 = new C1405w5(hashMap2);
        }
        if (x22.H().C(c1405w5)) {
            Bundle a16 = c1405w5.a();
            x22.b().v().b("Consent generated from Tcf", a16);
            if (a16 != Bundle.EMPTY) {
                T(a16, -30, x22.d().a());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", c1405w5.c(c1405w52));
            bundle2.putString("_tcfd2", c1405w5.b());
            bundle2.putString("_tcfd", c1405w5.d());
            F("auto", "_tcf", bundle2);
        }
    }

    public final void C(String str, String str2, Bundle bundle) {
        D(str, str2, bundle, true, true, this.f16617a.d().a());
    }

    public final void D(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j5) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            this.f16617a.N().F(bundle2, j5);
            return;
        }
        boolean z7 = !z6 || this.f16444d == null || f6.h0(str2);
        if (str == null) {
            str = "app";
        }
        N(str, str2, j5, bundle2, z6, z7, z5, null);
    }

    public final void E(String str, String str2, Bundle bundle, String str3) {
        X2.u();
        N("auto", str2, this.f16617a.d().a(), bundle, false, true, true, str3);
    }

    final void F(String str, String str2, Bundle bundle) {
        h();
        G(str, str2, this.f16617a.d().a(), bundle);
    }

    final void G(String str, String str2, long j5, Bundle bundle) {
        h();
        H(str, str2, j5, bundle, true, this.f16444d == null || f6.h0(str2), true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0428  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void H(java.lang.String r23, java.lang.String r24, long r25, android.os.Bundle r27, boolean r28, boolean r29, boolean r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1342n4.H(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    final void I() {
        zzov zzovVar;
        h();
        this.f16454n = false;
        if (v0().isEmpty() || this.f16449i || (zzovVar = (zzov) v0().poll()) == null) {
            return;
        }
        X2 x22 = this.f16617a;
        A0.a p5 = x22.Q().p();
        if (p5 != null) {
            this.f16449i = true;
            C1367r2 v5 = x22.b().v();
            String str = zzovVar.f16723a;
            v5.b("Registering trigger URI", str);
            Y4.d c5 = p5.c(Uri.parse(str));
            if (c5 != null) {
                Y4.b.a(c5, new L3(this, zzovVar), new K3(this));
            } else {
                this.f16449i = false;
                v0().add(zzovVar);
            }
        }
    }

    public final void J(r4.N n5) {
        i();
        AbstractC2546k.l(n5);
        if (this.f16445e.add(n5)) {
            return;
        }
        this.f16617a.b().w().a("OnEventListener already registered");
    }

    public final void K() {
        h();
        X2 x22 = this.f16617a;
        x22.b().q().a("Register tcfPrefChangeListener.");
        if (this.f16461u == null) {
            this.f16462v = new Q3(this, this.f16617a);
            this.f16461u = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: r4.U
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    C1342n4.o(C1342n4.this, sharedPreferences, str);
                }
            };
        }
        x22.H().o().registerOnSharedPreferenceChangeListener(this.f16461u);
    }

    public final void L(long j5) {
        this.f16447g.set(null);
        this.f16617a.f().A(new W3(this, j5));
    }

    final void M(Runnable runnable) {
        X2 x22 = this.f16617a;
        if (x22.B().P(null, AbstractC1298h2.f16238S0)) {
            i();
            if (x22.f().E()) {
                x22.b().r().a("Cannot retrieve and upload batches from analytics worker thread");
                return;
            }
            if (x22.f().D()) {
                x22.b().r().a("Cannot retrieve and upload batches from analytics network thread");
                return;
            }
            x22.a();
            if (C1281f.a()) {
                x22.b().r().a("Cannot retrieve and upload batches from main thread");
                return;
            }
            x22.b().v().a("[sgtm] Started client-side batch upload work.");
            boolean z5 = false;
            int i5 = 0;
            int i6 = 0;
            while (!z5) {
                x22.b().v().a("[sgtm] Getting upload batches from service (FE)");
                final AtomicReference atomicReference = new AtomicReference();
                x22.f().r(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.F3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1342n4.this.f16617a.O().w(atomicReference, zzpc.I2(r4.a0.SGTM_CLIENT));
                    }
                });
                zzpe zzpeVar = (zzpe) atomicReference.get();
                if (zzpeVar == null) {
                    break;
                }
                List list = zzpeVar.f16734a;
                if (!list.isEmpty()) {
                    x22.b().v().b("[sgtm] Retrieved upload batches. count", Integer.valueOf(list.size()));
                    i5 += list.size();
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z5 = false;
                            break;
                        }
                        r4.Z f02 = f0((zzpa) it.next());
                        if (f02 == r4.Z.SUCCESS) {
                            i6++;
                        } else if (f02 == r4.Z.BACKOFF) {
                            z5 = true;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
            x22.b().v().c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(i5), Integer.valueOf(i6));
            runnable.run();
        }
    }

    protected final void N(String str, String str2, long j5, Bundle bundle, boolean z5, boolean z6, boolean z7, String str3) {
        int i5 = f6.f16178k;
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i6 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i6 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i6];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i6] = new Bundle((Bundle) parcelable);
                        }
                        i6++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i6 < list.size()) {
                        Object obj2 = list.get(i6);
                        if (obj2 instanceof Bundle) {
                            list.set(i6, new Bundle((Bundle) obj2));
                        }
                        i6++;
                    }
                }
            }
        }
        this.f16617a.f().A(new R3(this, str, str2, j5, bundle2, z5, z6, z7, str3));
    }

    final void O(String str, String str2, long j5, Object obj) {
        this.f16617a.f().A(new T3(this, str, str2, obj, j5));
    }

    final void P(long j5) {
        h();
        if (this.f16452l == null) {
            this.f16452l = new J3(this, this.f16617a);
        }
        this.f16452l.d(j5);
    }

    final void Q(String str) {
        this.f16447g.set(str);
    }

    public final void R(Bundle bundle) {
        S(bundle, this.f16617a.d().a());
    }

    public final void S(Bundle bundle, long j5) {
        AbstractC2546k.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f16617a.b().w().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        AbstractC2546k.l(bundle2);
        r4.G.a(bundle2, "app_id", String.class, null);
        r4.G.a(bundle2, "origin", String.class, null);
        r4.G.a(bundle2, "name", String.class, null);
        r4.G.a(bundle2, "value", Object.class, null);
        r4.G.a(bundle2, "trigger_event_name", String.class, null);
        r4.G.a(bundle2, "trigger_timeout", Long.class, 0L);
        r4.G.a(bundle2, "timed_out_event_name", String.class, null);
        r4.G.a(bundle2, "timed_out_event_params", Bundle.class, null);
        r4.G.a(bundle2, "triggered_event_name", String.class, null);
        r4.G.a(bundle2, "triggered_event_params", Bundle.class, null);
        r4.G.a(bundle2, "time_to_live", Long.class, 0L);
        r4.G.a(bundle2, "expired_event_name", String.class, null);
        r4.G.a(bundle2, "expired_event_params", Bundle.class, null);
        AbstractC2546k.f(bundle2.getString("name"));
        AbstractC2546k.f(bundle2.getString("origin"));
        AbstractC2546k.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j5);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        X2 x22 = this.f16617a;
        if (x22.Q().w0(string) != 0) {
            x22.b().r().b("Invalid conditional user property name", x22.F().f(string));
            return;
        }
        if (x22.Q().s0(string, obj) != 0) {
            x22.b().r().c("Invalid conditional user property value", x22.F().f(string), obj);
            return;
        }
        Object s5 = x22.Q().s(string, obj);
        if (s5 == null) {
            x22.b().r().c("Unable to normalize conditional user property value", x22.F().f(string), obj);
            return;
        }
        r4.G.b(bundle2, s5);
        long j6 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            x22.B();
            if (j6 > 15552000000L || j6 < 1) {
                x22.b().r().c("Invalid conditional user property timeout", x22.F().f(string), Long.valueOf(j6));
                return;
            }
        }
        long j7 = bundle2.getLong("time_to_live");
        x22.B();
        if (j7 > 15552000000L || j7 < 1) {
            x22.b().r().c("Invalid conditional user property time to live", x22.F().f(string), Long.valueOf(j7));
        } else {
            x22.f().A(new X3(this, bundle2));
        }
    }

    final void T(Bundle bundle, int i5, long j5) {
        r4.I[] iArr;
        Object obj;
        String string;
        i();
        C1417y3 c1417y3 = C1417y3.f16682c;
        iArr = EnumC1410x3.STORAGE.f16669a;
        int length = iArr.length;
        int i6 = 0;
        while (true) {
            obj = null;
            if (i6 >= length) {
                break;
            }
            String str = iArr[i6].f22933a;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i6++;
        }
        if (obj != null) {
            X2 x22 = this.f16617a;
            x22.b().x().b("Ignoring invalid consent setting", obj);
            x22.b().x().a("Valid consent values are 'granted', 'denied'");
        }
        boolean E5 = this.f16617a.f().E();
        C1417y3 i7 = C1417y3.i(bundle, i5);
        if (i7.t()) {
            Y(i7, E5);
        }
        C1406x c5 = C1406x.c(bundle, i5);
        if (c5.k()) {
            U(c5, E5);
        }
        Boolean g5 = C1406x.g(bundle);
        if (g5 != null) {
            String str2 = i5 == -30 ? "tcf" : "app";
            if (E5) {
                b0(str2, "allow_personalized_ads", g5.toString(), j5);
            } else {
                a0(str2, "allow_personalized_ads", g5.toString(), false, j5);
            }
        }
    }

    final void U(C1406x c1406x, boolean z5) {
        RunnableC1307i4 runnableC1307i4 = new RunnableC1307i4(this, c1406x);
        if (!z5) {
            this.f16617a.f().A(runnableC1307i4);
        } else {
            h();
            runnableC1307i4.run();
        }
    }

    public final void V(r4.M m5) {
        r4.M m6;
        h();
        i();
        if (m5 != null && m5 != (m6 = this.f16444d)) {
            AbstractC2546k.q(m6 == null, "EventInterceptor already set.");
        }
        this.f16444d = m5;
    }

    public final void W(Boolean bool) {
        i();
        this.f16617a.f().A(new RunnableC1300h4(this, bool));
    }

    final void X(C1417y3 c1417y3) {
        h();
        boolean z5 = (c1417y3.r(r4.I.ANALYTICS_STORAGE) && c1417y3.r(r4.I.AD_STORAGE)) || this.f16617a.O().O();
        X2 x22 = this.f16617a;
        if (z5 != x22.p()) {
            x22.l(z5);
            G2 H5 = this.f16617a.H();
            X2 x23 = H5.f16617a;
            H5.h();
            Boolean valueOf = H5.p().contains("measurement_enabled_from_api") ? Boolean.valueOf(H5.p().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z5 || valueOf == null || valueOf.booleanValue()) {
                g0(Boolean.valueOf(z5), false);
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:57:0x00d0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void Y(com.google.android.gms.measurement.internal.C1417y3 r10, boolean r11) {
        /*
            r9 = this;
            r9.i()
            int r0 = r10.b()
            r1 = -10
            if (r0 == r1) goto L2a
            r4.H r2 = r10.e()
            r4.H r3 = r4.H.UNINITIALIZED
            if (r2 != r3) goto L2a
            r4.H r2 = r10.f()
            if (r2 == r3) goto L1a
            goto L2a
        L1a:
            com.google.android.gms.measurement.internal.X2 r10 = r9.f16617a
            com.google.android.gms.measurement.internal.t2 r10 = r10.b()
            com.google.android.gms.measurement.internal.r2 r10 = r10.x()
            java.lang.String r11 = "Ignoring empty consent settings"
            r10.a(r11)
            return
        L2a:
            java.lang.Object r2 = r9.f16448h
            monitor-enter(r2)
            com.google.android.gms.measurement.internal.y3 r3 = r9.f16455o     // Catch: java.lang.Throwable -> Lcb
            int r3 = r3.b()     // Catch: java.lang.Throwable -> Lcb
            boolean r3 = com.google.android.gms.measurement.internal.C1417y3.s(r0, r3)     // Catch: java.lang.Throwable -> Lcb
            r4 = 0
            if (r3 == 0) goto L64
            com.google.android.gms.measurement.internal.y3 r3 = r9.f16455o     // Catch: java.lang.Throwable -> L53
            boolean r3 = r10.u(r3)     // Catch: java.lang.Throwable -> L53
            r4.I r5 = r4.I.ANALYTICS_STORAGE     // Catch: java.lang.Throwable -> L53
            boolean r6 = r10.r(r5)     // Catch: java.lang.Throwable -> L53
            r7 = 1
            if (r6 == 0) goto L58
            com.google.android.gms.measurement.internal.y3 r6 = r9.f16455o     // Catch: java.lang.Throwable -> L53
            boolean r5 = r6.r(r5)     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L58
            r4 = 1
            goto L58
        L53:
            r0 = move-exception
            r10 = r0
            r4 = r9
            goto Lce
        L58:
            com.google.android.gms.measurement.internal.y3 r5 = r9.f16455o     // Catch: java.lang.Throwable -> L53
            com.google.android.gms.measurement.internal.y3 r10 = r10.m(r5)     // Catch: java.lang.Throwable -> L53
            r9.f16455o = r10     // Catch: java.lang.Throwable -> L53
            r8 = r4
            r4 = 1
        L62:
            r5 = r10
            goto L67
        L64:
            r3 = 0
            r8 = 0
            goto L62
        L67:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lcb
            if (r4 != 0) goto L7a
            com.google.android.gms.measurement.internal.X2 r10 = r9.f16617a
            com.google.android.gms.measurement.internal.t2 r10 = r10.b()
            com.google.android.gms.measurement.internal.r2 r10 = r10.u()
            java.lang.String r11 = "Ignoring lower-priority consent settings, proposed settings"
            r10.b(r11, r5)
            return
        L7a:
            java.util.concurrent.atomic.AtomicLong r10 = r9.f16456p
            long r6 = r10.getAndIncrement()
            if (r3 == 0) goto La1
            java.util.concurrent.atomic.AtomicReference r10 = r9.f16447g
            r0 = 0
            r10.set(r0)
            com.google.android.gms.measurement.internal.j4 r3 = new com.google.android.gms.measurement.internal.j4
            r4 = r9
            r3.<init>(r4, r5, r6, r8)
            if (r11 == 0) goto L97
            r9.h()
            r3.run()
            return
        L97:
            com.google.android.gms.measurement.internal.X2 r10 = r4.f16617a
            com.google.android.gms.measurement.internal.U2 r10 = r10.f()
            r10.B(r3)
            return
        La1:
            r4 = r9
            com.google.android.gms.measurement.internal.k4 r3 = new com.google.android.gms.measurement.internal.k4
            r3.<init>(r4, r5, r6, r8)
            if (r11 == 0) goto Lb0
            r9.h()
            r3.run()
            return
        Lb0:
            r10 = 30
            if (r0 == r10) goto Lc1
            if (r0 != r1) goto Lb7
            goto Lc1
        Lb7:
            com.google.android.gms.measurement.internal.X2 r10 = r4.f16617a
            com.google.android.gms.measurement.internal.U2 r10 = r10.f()
            r10.A(r3)
            return
        Lc1:
            com.google.android.gms.measurement.internal.X2 r10 = r4.f16617a
            com.google.android.gms.measurement.internal.U2 r10 = r10.f()
            r10.B(r3)
            return
        Lcb:
            r0 = move-exception
            r4 = r9
        Lcd:
            r10 = r0
        Lce:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld0
            throw r10
        Ld0:
            r0 = move-exception
            goto Lcd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1342n4.Y(com.google.android.gms.measurement.internal.y3, boolean):void");
    }

    public final void Z(String str, String str2, Object obj, boolean z5) {
        a0(str, str2, obj, z5, this.f16617a.d().a());
    }

    public final void a0(String str, String str2, Object obj, boolean z5, long j5) {
        int i5;
        if (z5) {
            i5 = this.f16617a.Q().w0(str2);
        } else {
            f6 Q5 = this.f16617a.Q();
            if (Q5.Z("user property", str2)) {
                if (Q5.W("user property", r4.L.f22942a, null, str2)) {
                    Q5.f16617a.B();
                    if (Q5.V("user property", 24, str2)) {
                        i5 = 0;
                    }
                } else {
                    i5 = 15;
                }
            }
            i5 = 6;
        }
        if (i5 != 0) {
            X2 x22 = this.f16617a;
            f6 Q6 = x22.Q();
            x22.B();
            String u5 = Q6.u(str2, 24, true);
            int length = str2 != null ? str2.length() : 0;
            this.f16617a.Q().F(this.f16463w, null, i5, "_ev", u5, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            O(str3, str2, j5, null);
            return;
        }
        X2 x23 = this.f16617a;
        int s02 = x23.Q().s0(str2, obj);
        if (s02 == 0) {
            Object s5 = x23.Q().s(str2, obj);
            if (s5 != null) {
                O(str3, str2, j5, s5);
                return;
            }
            return;
        }
        f6 Q7 = x23.Q();
        x23.B();
        String u6 = Q7.u(str2, 24, true);
        int length2 = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
        this.f16617a.Q().F(this.f16463w, null, s02, "_ev", u6, length2);
    }

    final void b0(String str, String str2, Object obj, long j5) {
        AbstractC2546k.f(str);
        AbstractC2546k.f(str2);
        h();
        i();
        Object obj2 = obj;
        if ("allow_personalized_ads".equals(str2)) {
            if (obj instanceof String) {
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3)) {
                    long j6 = true != "false".equals(str3.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    X2 x22 = this.f16617a;
                    Long valueOf = Long.valueOf(j6);
                    x22.H().f15806o.b(valueOf.longValue() == 1 ? "true" : "false");
                    obj = valueOf;
                    str2 = "_npa";
                    this.f16617a.b().v().c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
                    obj2 = obj;
                }
            }
            if (obj == null) {
                this.f16617a.H().f15806o.b("unset");
                obj = obj;
                str2 = "_npa";
            }
            this.f16617a.b().v().c("Setting user property(FE)", "non_personalized_ads(_npa)", obj);
            obj2 = obj;
        }
        String str4 = str2;
        Object obj3 = obj2;
        X2 x23 = this.f16617a;
        if (!x23.o()) {
            this.f16617a.b().v().a("User property not set since app measurement is disabled");
        } else if (x23.r()) {
            this.f16617a.O().L(new zzqb(str4, j5, obj3, str));
        }
    }

    public final void c0(r4.N n5) {
        i();
        AbstractC2546k.l(n5);
        if (this.f16445e.remove(n5)) {
            return;
        }
        this.f16617a.b().w().a("OnEventListener had not been registered");
    }

    final boolean d0() {
        return this.f16454n;
    }

    public final int j0(String str) {
        AbstractC2546k.f(str);
        this.f16617a.B();
        return 25;
    }

    public final Boolean l0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f16617a.f().r(atomicReference, 15000L, "boolean test flag value", new U3(this, atomicReference));
    }

    public final Double m0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f16617a.f().r(atomicReference, 15000L, "double test flag value", new RunnableC1293g4(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.Z1
    protected final boolean n() {
        return false;
    }

    public final Integer n0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f16617a.f().r(atomicReference, 15000L, "int test flag value", new RunnableC1286f4(this, atomicReference));
    }

    public final Long o0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f16617a.f().r(atomicReference, 15000L, "long test flag value", new RunnableC1279e4(this, atomicReference));
    }

    public final String p0() {
        return (String) this.f16447g.get();
    }

    public final String q0() {
        C1397v4 s5 = this.f16617a.N().s();
        if (s5 != null) {
            return s5.f16626b;
        }
        return null;
    }

    public final String r0() {
        C1397v4 s5 = this.f16617a.N().s();
        if (s5 != null) {
            return s5.f16625a;
        }
        return null;
    }

    public final String s0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f16617a.f().r(atomicReference, 15000L, "String test flag value", new RunnableC1272d4(this, atomicReference));
    }

    public final ArrayList t0(String str, String str2) {
        X2 x22 = this.f16617a;
        if (x22.f().E()) {
            x22.b().r().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        x22.a();
        if (C1281f.a()) {
            x22.b().r().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f16617a.f().r(atomicReference, 5000L, "get conditional user properties", new Z3(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return f6.y(list);
        }
        x22.b().r().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final Map u0(String str, String str2, boolean z5) {
        X2 x22 = this.f16617a;
        if (x22.f().E()) {
            x22.b().r().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        x22.a();
        if (C1281f.a()) {
            x22.b().r().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f16617a.f().r(atomicReference, 5000L, "get user properties", new RunnableC1251a4(this, atomicReference, null, str, str2, z5));
        List<zzqb> list = (List) atomicReference.get();
        if (list == null) {
            x22.b().r().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z5));
            return Collections.EMPTY_MAP;
        }
        C2504a c2504a = new C2504a(list.size());
        for (zzqb zzqbVar : list) {
            Object I22 = zzqbVar.I2();
            if (I22 != null) {
                c2504a.put(zzqbVar.f16736b, I22);
            }
        }
        return c2504a;
    }

    public final void v() {
        h();
        i();
        if (this.f16617a.r()) {
            X2 x22 = this.f16617a;
            C1316k B5 = x22.B();
            B5.f16617a.a();
            Boolean F5 = B5.F("google_analytics_deferred_deep_link_enabled");
            if (F5 != null && F5.booleanValue()) {
                x22.b().q().a("Deferred Deep Link feature enabled.");
                x22.f().A(new Runnable() { // from class: r4.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1342n4.this.A();
                    }
                });
            }
            this.f16617a.O().o();
            this.f16459s = false;
            G2 H5 = x22.H();
            H5.h();
            String string = H5.p().getString("previous_os_version", null);
            H5.f16617a.C().k();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor edit = H5.p().edit();
                edit.putString("previous_os_version", str);
                edit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            x22.C().k();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            F("auto", "_ou", bundle);
        }
    }

    final PriorityQueue v0() {
        if (this.f16453m == null) {
            r4.X.a();
            this.f16453m = r4.W.a(Comparator.-CC.comparing(new Function() { // from class: r4.O
                @Override // java.util.function.Function
                public /* synthetic */ Function andThen(Function function) {
                    return Function.-CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(((zzov) obj).f16724b);
                }

                @Override // java.util.function.Function
                public /* synthetic */ java.util.function.Function compose(java.util.function.Function function) {
                    return Function.-CC.$default$compose(this, function);
                }
            }, new java.util.Comparator() { // from class: r4.P
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            }));
        }
        return this.f16453m;
    }

    final void w() {
        h();
        AbstractC1392v abstractC1392v = this.f16452l;
        if (abstractC1392v != null) {
            abstractC1392v.b();
        }
    }

    public final void x(String str, String str2, Bundle bundle) {
        X2 x22 = this.f16617a;
        long a5 = x22.d().a();
        AbstractC2546k.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", a5);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        x22.f().A(new Y3(this, bundle2));
    }

    public final void y() {
        X2 x22 = this.f16617a;
        if (!(x22.c().getApplicationContext() instanceof Application) || this.f16443c == null) {
            return;
        }
        ((Application) x22.c().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f16443c);
    }

    final void z() {
        C0922b7.b();
        X2 x22 = this.f16617a;
        if (x22.B().P(null, AbstractC1298h2.f16248X0)) {
            if (x22.f().E()) {
                x22.b().r().a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            x22.a();
            if (C1281f.a()) {
                x22.b().r().a("Cannot get trigger URIs from main thread");
                return;
            }
            i();
            x22.b().v().a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            x22.f().r(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.D3
                @Override // java.lang.Runnable
                public final void run() {
                    C1342n4 c1342n4 = C1342n4.this;
                    c1342n4.f16617a.O().v(atomicReference, c1342n4.f16617a.H().f15807p.a());
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                x22.b().r().a("Timed out waiting for get trigger URIs");
            } else {
                x22.f().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.E3
                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean contains;
                        C1342n4 c1342n4 = C1342n4.this;
                        c1342n4.h();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        List<zzov> list2 = list;
                        SparseArray r5 = c1342n4.f16617a.H().r();
                        for (zzov zzovVar : list2) {
                            int i5 = zzovVar.f16725c;
                            contains = r5.contains(i5);
                            if (!contains || ((Long) r5.get(i5)).longValue() < zzovVar.f16724b) {
                                c1342n4.v0().add(zzovVar);
                            }
                        }
                        c1342n4.I();
                    }
                });
            }
        }
    }
}
