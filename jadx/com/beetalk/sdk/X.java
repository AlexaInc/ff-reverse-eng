package com.beetalk.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0688a0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.model.RecallToken;
import com.beetalk.sdk.plugin.impl.fb.d;
import com.garena.android.share.model.ShareContent;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.r;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import k1.C1678a;
import k1.b;
import n1.C2199b;
import p1.C2266c;
import q1.C2290b;
import r1.C2322s;
import t1.C2369a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class X {

    /* renamed from: a, reason: collision with root package name */
    private static volatile Context f10109a;

    /* renamed from: b, reason: collision with root package name */
    private static String f10110b;

    /* renamed from: c, reason: collision with root package name */
    private static String f10111c;

    /* renamed from: d, reason: collision with root package name */
    private static String f10112d;

    class a implements C0755s.h {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f10113a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f10114b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ C2266c f10115c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ C0755s.h f10116d;

        a(boolean z5, Activity activity, C2266c c2266c, C0755s.h hVar) {
            this.f10113a = z5;
            this.f10114b = activity;
            this.f10115c = c2266c;
            this.f10116d = hVar;
        }

        @Override // com.beetalk.sdk.C0755s.h
        public void onSessionProcessed(C0755s c0755s, Exception exc) {
            if (c0755s == null) {
                this.f10116d.onSessionProcessed(null, exc);
                return;
            }
            int i5 = d.f10120a[c0755s.G().ordinal()];
            if (i5 != 1 && i5 != 2) {
                this.f10116d.onSessionProcessed(c0755s, exc);
            } else if (com.garena.pay.android.l.e(c0755s.y()) && this.f10113a) {
                X.q0(this.f10114b, c0755s, this.f10115c, this.f10116d);
            } else {
                this.f10116d.onSessionProcessed(c0755s, exc);
            }
        }
    }

    class b extends d.c {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10117c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f10118d;

        b(String str, String str2) {
            this.f10117c = str;
            this.f10118d = str2;
            this.f10511a = str;
            this.f10512b = str2;
        }
    }

    class c implements com.beetalk.sdk.plugin.b<Object> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f10119a;

        c(i iVar) {
            this.f10119a = iVar;
        }

        @Override // com.beetalk.sdk.plugin.b
        public void onPluginResult(Object obj) {
            com.beetalk.sdk.plugin.f fVar = (com.beetalk.sdk.plugin.f) obj;
            C2290b c2290b = new C2290b();
            c2290b.f22866b = 1;
            c2290b.f22865a = fVar.f10496d;
            c2290b.f22867c = fVar.f10494b;
            this.f10119a.onPluginResult(c2290b);
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10120a;

        static {
            int[] iArr = new int[B0.values().length];
            f10120a = iArr;
            try {
                iArr[B0.CLOSED_WITH_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10120a[B0.INSPECTION_WITH_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface e<T> extends com.beetalk.sdk.plugin.b<T> {
    }

    public interface f extends com.beetalk.sdk.plugin.b<b.C0229b> {
    }

    public interface g extends com.beetalk.sdk.plugin.b<b.e> {
    }

    public interface h extends com.beetalk.sdk.plugin.b<b.f> {
    }

    public interface i extends com.beetalk.sdk.plugin.b<C2290b> {
    }

    public interface j extends com.beetalk.sdk.plugin.b<b.c> {
    }

    public interface k extends com.beetalk.sdk.plugin.b<b.i> {
    }

    public interface l {
    }

    public static void A(Activity activity, String str, String str2, com.beetalk.sdk.plugin.b bVar) {
        com.beetalk.sdk.plugin.c.k().n(activity, "facebook.invite", new b(str, str2), bVar);
    }

    private static C0755s.h A0(Activity activity, C2266c c2266c, C0755s.h hVar, boolean z5) {
        return new a(z5, activity, c2266c, hVar);
    }

    public static void B(A0.e eVar) {
        A0.h0(eVar);
    }

    private static C0755s.h B0(Activity activity, C2266c c2266c, C0755s.h hVar) {
        return A0(activity, c2266c, hVar, false);
    }

    public static void C(Activity activity, C2199b c2199b, com.beetalk.sdk.plugin.b bVar) {
        com.beetalk.sdk.plugin.c.k().n(activity, "facebook.share", c2199b, bVar);
    }

    public static void D(Activity activity, ShareContent shareContent, com.beetalk.sdk.plugin.b bVar) {
        com.beetalk.sdk.plugin.c.k().n(activity, "tiktok.share", shareContent, bVar);
    }

    public static void E(Activity activity, com.beetalk.sdk.vk.e eVar, com.beetalk.sdk.plugin.b bVar) {
        com.beetalk.sdk.plugin.c.k().n(activity, "vk.share", eVar, bVar);
    }

    public static void F(final Activity activity, final com.beetalk.sdk.registration.model.c cVar, final e eVar) {
        c1.i.f9285k.execute(new Runnable() { // from class: com.beetalk.sdk.Q
            @Override // java.lang.Runnable
            public final void run() {
                com.beetalk.sdk.registration.M.s(activity, cVar, eVar);
            }
        });
    }

    public static void G(Activity activity, String str, String str2, e eVar) {
        com.beetalk.sdk.account.h.j(activity, str, str2, eVar);
    }

    public static void H() {
        c1.i.d(new Callable() { // from class: com.beetalk.sdk.O
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return X.b();
            }
        }, c1.i.f9285k);
    }

    public static void I(boolean z5) {
        D2.a.f344a.f(z5);
    }

    public static String J() {
        String str = f10110b;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        C0755s w5 = C0755s.w();
        if (w5 != null) {
            str = w5.r();
        }
        if (TextUtils.isEmpty(str)) {
            str = com.beetalk.sdk.helper.t.h(f10109a);
        }
        if (!TextUtils.isEmpty(str)) {
            r0(str);
        }
        return str;
    }

    public static int K() {
        try {
            return Integer.parseInt(J());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static String L() {
        C0755s w5;
        String str = f10112d;
        if (TextUtils.isEmpty(str)) {
            str = com.beetalk.sdk.helper.t.j();
        }
        if (TextUtils.isEmpty(str) && (w5 = C0755s.w()) != null) {
            str = w5.s();
        }
        if (!TextUtils.isEmpty(str)) {
            s0(str);
        }
        return str;
    }

    public static Context M() {
        return f10109a;
    }

    public static Integer N() {
        return com.beetalk.sdk.helper.t.k(f10109a);
    }

    public static void O(Activity activity, e eVar) {
        C2322s.b(activity, eVar);
    }

    public static void P(final e eVar) {
        com.beetalk.sdk.deviceId.g.h().l(new c1.g() { // from class: com.beetalk.sdk.W
            @Override // c1.g
            public final Object a(c1.i iVar) {
                return X.f(X.e.this, iVar);
            }
        }, c1.i.f9285k);
    }

    public static String Q() {
        return f10111c;
    }

    public static String R() {
        return com.beetalk.sdk.cache.a.s().c();
    }

    public static String S() {
        return com.beetalk.sdk.cache.a.s().f();
    }

    public static void T(final Activity activity, final String str, final e eVar) {
        c1.i.f9285k.execute(new Runnable() { // from class: com.beetalk.sdk.V
            @Override // java.lang.Runnable
            public final void run() {
                com.beetalk.sdk.registration.M.H(activity, str, eVar);
            }
        });
    }

    public static boolean U(Activity activity) {
        String J5 = J();
        if (TextUtils.isEmpty(J5)) {
            C0713k.a("Invalid appId, do you forget to invoke GGPlatform.setAppId() ? ", new Object[0]);
            return false;
        }
        String L5 = L();
        if (TextUtils.isEmpty(L5)) {
            C0713k.a("Invalid appKey, do you forget to invoke GGPlatform.setAppKey() ? ", new Object[0]);
            return false;
        }
        com.beetalk.sdk.cache.k kVar = new com.beetalk.sdk.cache.k(activity);
        C1678a h5 = kVar.h();
        if (h5 != null && !TextUtils.isEmpty(h5.c())) {
            int f5 = h5.f();
            if (f5 == 0) {
                if (h5.i() != 4) {
                    kVar.a();
                    return false;
                }
                h5.s(4);
                h5.u(4);
                kVar.l(h5);
                f5 = 4;
            }
            C0755s.i c5 = C0755s.i.c(f5);
            if (c5 == null) {
                kVar.a();
                return false;
            }
            C0755s a5 = new C0755s.f(activity).b(J5).c(L5).d(EnumC0695e.LEGACY_ENABLED).g(c5).a();
            if (a5.G() == B0.TOKEN_AVAILABLE) {
                a0(a5);
                return true;
            }
        }
        return false;
    }

    public static void V(Activity activity, String str, String str2, e eVar) {
        com.beetalk.sdk.account.h.f(activity, str, str2, eVar);
    }

    public static void W(final Activity activity, final String str, final e eVar) {
        c1.i.f9285k.execute(new Runnable() { // from class: com.beetalk.sdk.U
            @Override // java.lang.Runnable
            public final void run() {
                com.beetalk.sdk.registration.M.K(activity, str, eVar);
            }
        });
    }

    public static void X(Activity activity, int i5, int i6, Intent intent) {
        C0755s Z4 = C0755s.Z(i5, null);
        if (Z4 != null) {
            Z4.T(activity, i5, i6, intent);
        } else if (C0755s.w() != null) {
            C0755s.w().T(activity, i5, i6, intent);
        } else {
            C0713k.a("onActivityResult: no available session", new Object[0]);
        }
    }

    public static void Y(Activity activity, e eVar) {
        C2322s.a(activity, eVar);
    }

    public static void Z(Context context) {
        f10109a = context.getApplicationContext();
        Context context2 = f10109a;
        C0713k.j(context2);
        ExecutorService executorService = c1.i.f9283i;
        com.facebook.e.X(executorService);
        com.beetalk.sdk.vk.h.c(context2, false);
        com.twitter.sdk.android.core.l.i(new r.a(context2).d(new com.twitter.sdk.android.core.c(3)).e(new TwitterAuthConfig(com.beetalk.sdk.helper.t.p(context2), com.beetalk.sdk.helper.t.q(context2))).c(executorService).b(A0.f10008b).a());
        com.beetalk.sdk.plugin.impl.tiktok.c.a(context);
    }

    public static void a0(C0755s c0755s) {
        C0755s.e0(c0755s);
    }

    public static /* synthetic */ Object b() {
        com.beetalk.sdk.registration.M.y();
        return null;
    }

    public static void b0(C0755s c0755s) {
        C0755s.c0(c0755s);
    }

    public static void c0(C0755s c0755s) {
        C0755s.d0(c0755s);
    }

    public static /* synthetic */ Object d(Activity activity, com.beetalk.sdk.registration.model.i iVar, com.beetalk.sdk.registration.O o5) {
        com.beetalk.sdk.registration.M.N(activity, iVar, o5);
        return null;
    }

    public static void d0(C0755s c0755s) {
        C0755s.f0(c0755s);
    }

    public static void e0(Activity activity, C0755s.h hVar) {
        C0755s w5 = C0755s.w();
        if (w5 == null) {
            g0(hVar);
            return;
        }
        C2266c c2266c = new C2266c(w5.F());
        C0755s.h z02 = z0(activity, c2266c, hVar);
        if (com.beetalk.sdk.helper.t.s()) {
            f0(activity, c2266c, z02);
            return;
        }
        C0755s w6 = C0755s.w();
        if (w6 != null) {
            w6.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.NETWORK_EXCEPTION.b().intValue());
            z02.onSessionProcessed(w6, null);
        }
    }

    public static /* synthetic */ Object f(e eVar, c1.i iVar) {
        if (!iVar.z()) {
            eVar.onPluginResult((String) iVar.v());
            return null;
        }
        C0713k.b(iVar.u());
        eVar.onPluginResult("");
        return null;
    }

    public static void f0(Activity activity, C2266c c2266c, C0755s.h hVar) {
        com.beetalk.sdk.deviceId.g.l();
        C0755s.Q(activity, c2266c, hVar);
    }

    private static void g0(C0755s.h hVar) {
        if (hVar != null) {
            C0755s a5 = new C0755s.f(M()).a();
            a5.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
            hVar.onSessionProcessed(a5, new Exception("session is null"));
        }
    }

    public static void h0(final Activity activity, final com.beetalk.sdk.registration.model.i iVar, final com.beetalk.sdk.registration.O o5) {
        c1.i.d(new Callable() { // from class: com.beetalk.sdk.S
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return X.d(activity, iVar, o5);
            }
        }, c1.i.f9285k);
    }

    public static void i0(boolean z5) {
        com.beetalk.sdk.registration.M.T(z5);
    }

    public static void j() {
        A0.d0(true);
    }

    public static void j0(Activity activity, e eVar) {
        C2322s.c(activity, eVar);
    }

    public static A0.e k() {
        return A0.s();
    }

    public static void k0(Activity activity, String str, boolean z5, e eVar) {
        C2322s.d(activity, str, z5, eVar);
    }

    public static String l() {
        return "4.0.44";
    }

    public static void l0(final Activity activity, final String str, final e eVar) {
        c1.i.f9285k.execute(new Runnable() { // from class: com.beetalk.sdk.P
            @Override // java.lang.Runnable
            public final void run() {
                com.beetalk.sdk.registration.M.V(activity, str, eVar);
            }
        });
    }

    public static void m(Activity activity, C0755s.h hVar) {
        C0755s u5 = C0755s.u();
        if (u5 == null) {
            g0(hVar);
        } else {
            n(activity, new C2266c(u5.F()), hVar);
        }
    }

    public static void m0(Activity activity, RecallToken recallToken, C0755s.h hVar) {
        C2322s.e(activity, recallToken, hVar);
    }

    public static void n(Activity activity, C2266c c2266c, C0755s.h hVar) {
        C0755s.O(activity, c2266c, B0(activity, c2266c, hVar));
    }

    public static C0755s n0() {
        C0755s x5 = C0755s.x();
        if (x5 != null && x5.G() == B0.TOKEN_AVAILABLE) {
            return x5;
        }
        C0755s.f0(null);
        String J5 = J();
        if (TextUtils.isEmpty(J5)) {
            C0713k.a("Invalid appId, do you forget to invoke GGPlatform.setAppId() ? ", new Object[0]);
            return null;
        }
        String L5 = L();
        if (TextUtils.isEmpty(L5)) {
            C0713k.a("Invalid appKey, do you forget to invoke GGPlatform.setAppKey() ? ", new Object[0]);
            return null;
        }
        com.beetalk.sdk.cache.k t5 = com.beetalk.sdk.cache.k.t();
        C1678a h5 = t5.h();
        if (h5 != null && h5.m()) {
            C0755s.i c5 = C0755s.i.c(h5.f());
            if (c5 == null) {
                t5.a();
                return null;
            }
            C0755s a5 = new C0755s.f().b(J5).c(L5).e(t5).d(EnumC0695e.LEGACY_ENABLED).g(c5).a();
            if (a5.G() == B0.TOKEN_AVAILABLE) {
                C0755s.f0(a5);
                return a5;
            }
        }
        return null;
    }

    public static void o(Activity activity, C0755s.h hVar) {
        C0755s v5 = C0755s.v();
        if (v5 == null) {
            g0(hVar);
        } else {
            p(activity, new C2266c(v5.F()), hVar);
        }
    }

    public static void o0(Activity activity, e eVar) {
        com.beetalk.sdk.account.h.i(activity, eVar);
    }

    public static void p(Activity activity, C2266c c2266c, C0755s.h hVar) {
        C0755s.P(activity, "normal", c2266c, B0(activity, c2266c, hVar));
    }

    public static void p0(Activity activity, e eVar) {
        C2322s.f(activity, eVar);
    }

    public static void q(Activity activity, C0755s.h hVar) {
        C0755s x5 = C0755s.x();
        if (x5 == null) {
            g0(hVar);
        } else {
            r(activity, new C2266c(x5.F()), hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q0(Activity activity, C0755s c0755s, C2266c c2266c, C0755s.h hVar) {
        C0713k.c("ndk_login_auth_callback error %s", c0755s.G().toString());
        C0755s.f fVar = new C0755s.f(activity);
        fVar.c(c0755s.s()).d(c0755s.B()).b(c0755s.r()).g(c0755s.F()).f(c0755s.E());
        C0755s.e0(fVar.a());
        C0755s.q(activity, hVar, c2266c, c0755s.A());
    }

    public static void r(Activity activity, C2266c c2266c, C0755s.h hVar) {
        C0755s.S(activity, "account_swap", c2266c, B0(activity, c2266c, hVar));
    }

    public static void r0(String str) {
        f10110b = str;
    }

    public static boolean s(Context context, int i5) {
        if (i5 == 1) {
            return com.beetalk.sdk.helper.t.u("com.garena.gas", context) || com.beetalk.sdk.helper.t.u("com.garena.gaslite", context);
        }
        if (i5 == 3) {
            return com.beetalk.sdk.helper.t.u("com.facebook.katana", context);
        }
        if (i5 == 11) {
            return com.beetalk.sdk.helper.t.u("com.twitter.android", context);
        }
        if (i5 == 5) {
            return com.beetalk.sdk.helper.t.u("com.vkontakte.android", context);
        }
        if (i5 == 6) {
            return com.beetalk.sdk.helper.t.u("jp.naver.line.android", context);
        }
        if (i5 == 15) {
            return com.beetalk.sdk.helper.t.u("com.zhiliaoapp.musically", context) || com.beetalk.sdk.helper.t.u("com.ss.android.ugc.trill", context);
        }
        if (i5 != 16) {
            return false;
        }
        return com.beetalk.sdk.helper.t.u("com.google.android.youtube", context);
    }

    public static void s0(String str) {
        f10112d = str;
    }

    public static int t(Activity activity, int i5) {
        if (i5 == 1) {
            return com.beetalk.sdk.helper.t.u("com.garena.gas", activity) ? com.beetalk.sdk.helper.t.m(activity, "com.garena.gas") : com.beetalk.sdk.helper.t.m(activity, "com.garena.gaslite");
        }
        if (i5 == 3) {
            return com.beetalk.sdk.helper.t.m(activity, "com.facebook.katana");
        }
        if (i5 == 11) {
            return com.beetalk.sdk.helper.t.m(activity, "com.twitter.android");
        }
        if (i5 == 5) {
            return com.beetalk.sdk.helper.t.m(activity, "com.vkontakte.android");
        }
        if (i5 != 6) {
            return 0;
        }
        return com.beetalk.sdk.helper.t.m(activity, "jp.naver.line.android");
    }

    public static void t0(boolean z5) {
        com.beetalk.sdk.deviceId.g.o(z5);
    }

    public static String u(Context context) {
        C0755s v5 = C0755s.v();
        if (v5 != null) {
            v5.t().a();
            C0755s.d0(null);
            com.beetalk.sdk.cache.k kVar = new com.beetalk.sdk.cache.k(context);
            v5.b0(kVar);
            C0755s.e0(v5);
            kVar.l(v5.H());
        } else {
            C0755s.k();
        }
        com.beetalk.sdk.cache.a.s().p();
        return com.beetalk.sdk.cache.g.s(context).b();
    }

    public static void u0(String str) {
        f10111c = str;
    }

    public static void v(Activity activity, String str, String str2, String str3, String str4, com.beetalk.sdk.plugin.b bVar) {
        com.beetalk.sdk.plugin.c.k().n(activity, "facebook.game.message", new C2369a.C0252a().k(str).j(str2).i(str3).h(str4).g(), bVar);
    }

    public static void v0(final com.beetalk.sdk.registration.model.a aVar) {
        c1.i.f9285k.execute(new Runnable() { // from class: com.beetalk.sdk.T
            @Override // java.lang.Runnable
            public final void run() {
                com.beetalk.sdk.registration.M.W(com.beetalk.sdk.registration.model.a.this);
            }
        });
    }

    public static void w(Activity activity, C0688a0 c0688a0, com.beetalk.sdk.plugin.b bVar) {
        if (C0755s.w().F() == C0755s.i.GARENA) {
            com.beetalk.sdk.plugin.c.k().n(activity, "gas.share.text", c0688a0, bVar);
        }
    }

    public static void w0(Activity activity, e eVar) {
        C2322s.g(activity, eVar);
    }

    public static void x(Activity activity, C2199b c2199b, com.beetalk.sdk.plugin.b bVar) {
        com.beetalk.sdk.plugin.c.k().n(activity, "facebook.share.fallback", c2199b, bVar);
    }

    public static void x0(Activity activity, String str, String str2, e eVar) {
        com.beetalk.sdk.account.h.h(activity, str, str2, eVar);
    }

    public static void y(Activity activity, int i5, String str, String str2, String str3, String str4, String str5, String str6, i iVar) {
        int parseInt = Integer.parseInt(C0755s.w().r());
        if (C0755s.w().D().intValue() != 1) {
            C0713k.c("Unsupported Platform Chosen", new Object[0]);
        } else {
            com.beetalk.sdk.plugin.c.k().n(activity, "gas.share.url", new C0688a0.a(parseInt).e(Integer.valueOf(i5)).c(str5).d(str).f(str3).g(str2).a(), new c(iVar));
        }
    }

    public static void y0(Activity activity, String str, String str2, e eVar) {
        com.beetalk.sdk.account.h.k(activity, str, str2, eVar);
    }

    public static void z(Activity activity, N n5, com.beetalk.sdk.plugin.b bVar) {
        if (C0755s.w().F() == C0755s.i.GARENA) {
            com.beetalk.sdk.plugin.c.k().n(activity, "gas.share.photo", n5, bVar);
        }
    }

    private static C0755s.h z0(Activity activity, C2266c c2266c, C0755s.h hVar) {
        return A0(activity, c2266c, hVar, true);
    }
}
