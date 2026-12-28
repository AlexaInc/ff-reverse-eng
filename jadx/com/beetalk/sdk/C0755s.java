package com.beetalk.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.beetalk.sdk.C0693d;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.helper.C0713k;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import k1.C1678a;
import m1.C2166a;
import n1.C2198a;
import p1.C2266c;
import p3.AbstractC2280a;
import w3.AbstractC2442e;

/* renamed from: com.beetalk.sdk.s, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0755s {

    /* renamed from: o, reason: collision with root package name */
    private static volatile C0755s f10766o;

    /* renamed from: p, reason: collision with root package name */
    private static volatile C0755s f10767p;

    /* renamed from: q, reason: collision with root package name */
    private static volatile C0755s f10768q;

    /* renamed from: r, reason: collision with root package name */
    private static volatile C0755s f10769r;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f10770a;

    /* renamed from: b, reason: collision with root package name */
    private final List f10771b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f10772c;

    /* renamed from: d, reason: collision with root package name */
    private com.beetalk.sdk.cache.l f10773d;

    /* renamed from: e, reason: collision with root package name */
    private final EnumC0695e f10774e;

    /* renamed from: f, reason: collision with root package name */
    private volatile B0 f10775f;

    /* renamed from: g, reason: collision with root package name */
    private final String f10776g;

    /* renamed from: h, reason: collision with root package name */
    private String f10777h;

    /* renamed from: i, reason: collision with root package name */
    private i f10778i;

    /* renamed from: j, reason: collision with root package name */
    private C1678a f10779j;

    /* renamed from: k, reason: collision with root package name */
    private volatile int f10780k;

    /* renamed from: l, reason: collision with root package name */
    private final int f10781l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10782m;

    /* renamed from: n, reason: collision with root package name */
    public int f10783n;

    /* renamed from: com.beetalk.sdk.s$a */
    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10784a;

        a(Context context) {
            this.f10784a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                new WebView(this.f10784a).clearCache(true);
            } catch (Throwable unused) {
            }
            try {
                CookieManager.getInstance().removeAllCookies(null);
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: com.beetalk.sdk.s$b */
    class b implements AbstractC2442e.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f10785a;

        b(g gVar) {
            this.f10785a = gVar;
        }

        @Override // w3.AbstractC2442e.a
        public void a(Status status) {
            g gVar = this.f10785a;
            if (gVar != null) {
                gVar.onComplete();
            }
        }
    }

    /* renamed from: com.beetalk.sdk.s$c */
    class c implements c1.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f10786a;

        c(h hVar) {
            this.f10786a = hVar;
        }

        private void c(final Exception exc) {
            Executor executor = c1.i.f9285k;
            final h hVar = this.f10786a;
            executor.execute(new Runnable() { // from class: com.beetalk.sdk.t
                @Override // java.lang.Runnable
                public final void run() {
                    hVar.onSessionProcessed(C0755s.this, exc);
                }
            });
        }

        @Override // c1.g
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Void a(c1.i iVar) {
            if (iVar.z()) {
                Exception u5 = iVar.u();
                if (u5 instanceof W2.b) {
                    C0755s.this.g0(B0.INSPECTION_WITH_ERROR, ((W2.b) u5).a().b().intValue());
                    c(u5);
                } else {
                    C0755s.this.g0(B0.INSPECTION_WITH_ERROR, com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue());
                    c(u5);
                }
            } else if (iVar.x()) {
                C0755s.this.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue());
                c(null);
            } else {
                C0755s.this.f10779j = (C1678a) iVar.v();
                C0755s.this.g0(B0.TOKEN_AVAILABLE, com.garena.pay.android.l.SUCCESS.b().intValue());
                c(null);
            }
            return null;
        }
    }

    /* renamed from: com.beetalk.sdk.s$d */
    class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Exception f10788a;

        /* renamed from: com.beetalk.sdk.s$d$a */
        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ h f10790a;

            a(h hVar) {
                this.f10790a = hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                h hVar = this.f10790a;
                d dVar = d.this;
                hVar.onSessionProcessed(C0755s.this, dVar.f10788a);
            }
        }

        d(Exception exc) {
            this.f10788a = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = C0755s.this.f10771b.iterator();
            while (it.hasNext()) {
                C0755s.a0(C0755s.this.f10770a, new a((h) it.next()));
            }
        }
    }

    /* renamed from: com.beetalk.sdk.s$e */
    static /* synthetic */ class e {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10792a;

        static {
            int[] iArr = new int[B0.values().length];
            f10792a = iArr;
            try {
                iArr[B0.OPENING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10792a[B0.TOKEN_AVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.beetalk.sdk.s$g */
    public interface g {
        void onComplete();
    }

    /* renamed from: com.beetalk.sdk.s$h */
    public interface h {
        void onSessionProcessed(C0755s c0755s, Exception exc);
    }

    /* renamed from: com.beetalk.sdk.s$i */
    public enum i {
        GARENA(1),
        FACEBOOK(3),
        GUEST(4),
        VK(5),
        LINE(6),
        GOOGLE(8),
        TWITTER(11),
        EMAIL(13),
        PLAY_GAMES(14),
        HW(7),
        APPLE(10);


        /* renamed from: a, reason: collision with root package name */
        private int f10812a;

        i(int i5) {
            this.f10812a = i5;
        }

        public static i c(int i5) {
            switch (i5) {
                case 1:
                    return GARENA;
                case 2:
                case 9:
                case 12:
                default:
                    return null;
                case 3:
                    return FACEBOOK;
                case 4:
                    return GUEST;
                case 5:
                    return VK;
                case 6:
                    return LINE;
                case 7:
                    return HW;
                case 8:
                    return GOOGLE;
                case 10:
                    return APPLE;
                case 11:
                    return TWITTER;
                case 13:
                    return EMAIL;
                case 14:
                    return PLAY_GAMES;
            }
        }

        public int b() {
            return this.f10812a;
        }
    }

    private void I(h hVar, C0697f c0697f) {
        B.j(this, c0697f).k(new c(hVar));
    }

    private static boolean K(C0755s c0755s) {
        i F5 = c0755s.F();
        return F5 == i.HW || F5 == i.APPLE;
    }

    private static boolean L(C0755s c0755s) {
        if (c0755s != null) {
            return c0755s.f10775f == B0.OPENING || c0755s.f10775f == B0.TOKEN_AVAILABLE;
        }
        return false;
    }

    public static boolean M() {
        C1678a H5;
        C0755s w5 = w();
        return (w5 == null || (H5 = w5.H()) == null || !H5.m()) ? false : true;
    }

    public static void O(Activity activity, C2266c c2266c, h hVar) {
        C0755s u5 = u();
        if (u5 != null) {
            C0697f c0697f = new C0697f(activity, hVar, 56301, "", "app_platform_bind", c2266c);
            u5.b0(com.beetalk.sdk.cache.k.s());
            R(hVar, c0697f, u5);
        } else if (hVar != null) {
            C0755s a5 = new f(X.M()).a();
            a5.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
            hVar.onSessionProcessed(a5, new Exception("session is null"));
        }
    }

    public static void P(Activity activity, String str, C2266c c2266c, h hVar) {
        C0697f c0697f = new C0697f(activity, hVar, 56300, "", str, c2266c);
        C0755s v5 = v();
        if (v5 != null) {
            v5.b0(com.beetalk.sdk.cache.k.r());
            R(hVar, c0697f, v5);
        } else if (hVar != null) {
            C0755s a5 = new f(X.M()).a();
            a5.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
            hVar.onSessionProcessed(a5, new Exception("session is null"));
        }
    }

    public static void Q(Activity activity, C2266c c2266c, h hVar) {
        C0755s w5 = w();
        if (w5 != null) {
            R(hVar, new C0697f(activity, hVar, 56221, "", w5.A(), c2266c), w5);
        } else if (hVar != null) {
            C0755s a5 = new f(X.M()).a();
            a5.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
            hVar.onSessionProcessed(a5, new Exception("session is null"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void R(h hVar, C0697f c0697f, C0755s c0755s) {
        if (K(c0755s)) {
            if (hVar != null) {
                c0755s.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
                hVar.onSessionProcessed(c0755s, new Exception("Huawei Login & Apple Login is not supported"));
                return;
            }
            return;
        }
        if (!L(c0755s)) {
            U(hVar, c0697f, c0755s);
            return;
        }
        int i5 = e.f10792a[c0755s.f10775f.ordinal()];
        if (i5 == 1) {
            hVar.onSessionProcessed(c0755s, new C2166a("Session is awaiting fulfillment. Please destroy before requesting for a new Session"));
        } else {
            if (i5 != 2) {
                return;
            }
            c0755s.I(hVar, c0697f);
        }
    }

    public static void S(Activity activity, String str, C2266c c2266c, final h hVar) {
        final C0755s x5 = x();
        if (x5 == null) {
            if (hVar != null) {
                C0755s a5 = new f(X.M()).a();
                a5.g0(B0.CLOSED_WITH_ERROR, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
                hVar.onSessionProcessed(a5, new Exception("session is null"));
                return;
            }
            return;
        }
        x5.b0(com.beetalk.sdk.cache.k.t());
        x5.J();
        final C0697f c0697f = new C0697f(activity, hVar, 56302, "", str, c2266c);
        final h hVar2 = new h() { // from class: com.beetalk.sdk.q
            @Override // com.beetalk.sdk.C0755s.h
            public final void onSessionProcessed(C0755s c0755s, Exception exc) {
                C0755s.b(C0755s.h.this, c0755s, exc);
            }
        };
        m(new g() { // from class: com.beetalk.sdk.r
            @Override // com.beetalk.sdk.C0755s.g
            public final void onComplete() {
                C0755s.R(C0755s.h.this, c0697f, x5);
            }
        });
    }

    private static void U(h hVar, C0697f c0697f, C0755s c0755s) {
        B0 b02;
        synchronized (c0755s.f10772c) {
            try {
                B0 b03 = c0755s.f10775f;
                B0 b04 = B0.CREATED;
                if (b03 == b04) {
                    c0755s.f10775f = B0.OPENING;
                }
                if (hVar != null) {
                    c0755s.f10771b.add(hVar);
                }
                b02 = B0.OPENING;
                c0755s.V(b04, b02, null);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0755s.f10775f == b02) {
            c0697f.j(c0755s);
            c0755s.p(c0697f);
        }
    }

    private void V(B0 b02, B0 b03, Exception exc) {
        synchronized (this.f10771b) {
            try {
                if (b02 == b03) {
                    return;
                }
                a0(this.f10770a, new d(exc));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void W() {
        if (f10766o == null) {
            return;
        }
        f10766o.X();
    }

    public static boolean Y(C0693d.c cVar) {
        int f5 = cVar.f();
        return f5 == 56301 || f5 == 56302;
    }

    public static C0755s Z(int i5, C0755s c0755s) {
        return i5 == 56301 ? u() : i5 == 56300 ? v() : i5 == 56302 ? x() : c0755s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a0(Handler handler, Runnable runnable) {
        if (handler != null) {
            handler.post(runnable);
        }
    }

    public static /* synthetic */ void b(h hVar, C0755s c0755s, Exception exc) {
        hVar.onSessionProcessed(c0755s, exc);
        if (c0755s.G().c()) {
            m(null);
        }
    }

    public static /* synthetic */ Object c(C0755s c0755s) {
        C1678a c1678a = c0755s.f10779j;
        if (c1678a != null) {
            String c5 = c1678a.c();
            if (!TextUtils.isEmpty(c5)) {
                com.beetalk.sdk.networking.service.j.v(c5, c0755s.f10779j.l());
            }
        }
        return null;
    }

    public static synchronized void c0(C0755s c0755s) {
        synchronized (C0755s.class) {
            f10768q = c0755s;
        }
    }

    public static synchronized void d0(C0755s c0755s) {
        synchronized (C0755s.class) {
            f10767p = c0755s;
        }
    }

    public static synchronized void e0(C0755s c0755s) {
        synchronized (C0755s.class) {
            f10766o = c0755s;
        }
    }

    public static synchronized void f0(C0755s c0755s) {
        synchronized (C0755s.class) {
            f10769r = c0755s;
        }
    }

    private boolean h(C0697f c0697f) {
        Intent z5 = c0697f.f().z(c0697f);
        if (!c0697f.f().h0(z5)) {
            return false;
        }
        c0697f.b().startActivityForResult(z5, c0697f.e());
        return true;
    }

    private boolean h0(Intent intent) {
        return (X.M().getPackageManager() == null ? null : X.M().getPackageManager().resolveActivity(intent, 0)) != null;
    }

    public static boolean i() {
        return j(w());
    }

    public static boolean j(C0755s c0755s) {
        C1678a H5;
        return (c0755s == null || (H5 = c0755s.H()) == null || TextUtils.isEmpty(H5.c())) ? false : true;
    }

    public static synchronized boolean k() {
        boolean l5;
        synchronized (C0755s.class) {
            l5 = l(null);
        }
        return l5;
    }

    public static synchronized boolean l(g gVar) {
        boolean m5;
        synchronized (C0755s.class) {
            try {
                if (f10766o != null) {
                    f10766o.N();
                    f10766o.J();
                    f10766o = null;
                }
            } catch (Throwable unused) {
            }
            try {
                if (f10767p != null) {
                    f10767p.J();
                    f10767p = null;
                }
            } catch (Throwable unused2) {
            }
            try {
                if (f10768q != null) {
                    f10768q.J();
                    f10768q = null;
                }
            } catch (Throwable unused3) {
            }
            try {
                com.beetalk.sdk.cache.i iVar = new com.beetalk.sdk.cache.i();
                iVar.a();
                iVar.b();
            } catch (Throwable unused4) {
            }
            try {
                com.beetalk.sdk.cache.e.d().c();
            } catch (Throwable unused5) {
            }
            m5 = m(gVar);
        }
        return m5;
    }

    static boolean m(g gVar) {
        Context M5 = X.M();
        try {
            if (com.facebook.e.F()) {
                C2198a.a(M5);
            }
        } catch (Throwable unused) {
        }
        try {
            com.twitter.sdk.android.core.u.f().g().a();
        } catch (Throwable unused2) {
        }
        try {
            com.beetalk.sdk.vk.h.d();
        } catch (Throwable unused3) {
        }
        try {
            o1.c.b(M5);
        } catch (Throwable unused4) {
        }
        e1.c.f18384a.d();
        new Handler(Looper.getMainLooper()).post(new a(M5));
        F2.a a5 = com.garena.pay.android.helper.a.a(X.M());
        if (!a5.h()) {
            com.garena.pay.android.helper.a.b(a5);
            if (gVar == null) {
                return true;
            }
            gVar.onComplete();
            return true;
        }
        com.google.android.gms.auth.api.signin.b i5 = j0.i(M5);
        if (i5 == null) {
            return true;
        }
        C0713k.a("Start to sign out Google account.", new Object[0]);
        AbstractC2280a.f22825d.a(i5.g()).c(new b(gVar));
        return true;
    }

    public static synchronized boolean n(g gVar) {
        boolean m5;
        synchronized (C0755s.class) {
            f10769r = null;
            com.beetalk.sdk.cache.k.t().a();
            m5 = m(gVar);
        }
        return m5;
    }

    public static synchronized boolean o(g gVar) {
        boolean m5;
        synchronized (C0755s.class) {
            try {
                if (f10767p != null) {
                    f10767p.J();
                    f10767p = null;
                }
                m5 = m(gVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return m5;
    }

    private void p(C0697f c0697f) {
        c0697f.g(this.f10776g);
        c0697f.i(this.f10781l);
        c0697f.h(this.f10777h);
        if (h(c0697f)) {
            return;
        }
        synchronized (C0755s.class) {
            B0 b02 = c0697f.f().f10775f;
            c0697f.f().f10775f = B0.CLOSED_WITH_ERROR;
            c0697f.f().V(b02, c0697f.f().f10775f, new C2166a("Failed to Validate the authenticity of the internal package.Did you forget to include the BTLoginActivity in your AndroidManifest.xml"));
        }
    }

    public static C0755s q(Activity activity, h hVar, C2266c c2266c, String str) {
        C0697f c0697f = new C0697f(activity, hVar, 56221, "", str, c2266c);
        c0697f.j(f10766o);
        f10766o.f10771b.add(hVar);
        com.beetalk.sdk.helper.N.a(Integer.valueOf(f10766o.f10771b.size()), 1, "[forceOpenSession] Callback Array Size");
        f10766o.f10775f = B0.OPENING;
        f10766o.p(c0697f);
        return f10766o;
    }

    public static synchronized C0755s u() {
        C0755s c0755s;
        synchronized (C0755s.class) {
            c0755s = f10768q;
        }
        return c0755s;
    }

    public static synchronized C0755s v() {
        C0755s c0755s;
        synchronized (C0755s.class) {
            c0755s = f10767p;
        }
        return c0755s;
    }

    public static synchronized C0755s w() {
        C0755s c0755s;
        synchronized (C0755s.class) {
            c0755s = f10766o;
        }
        return c0755s;
    }

    public static synchronized C0755s x() {
        C0755s c0755s;
        synchronized (C0755s.class) {
            c0755s = f10769r;
        }
        return c0755s;
    }

    private Intent z(C0697f c0697f) {
        Intent intent = new Intent();
        intent.setClass(X.M(), BTLoginActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("request_extra", c0697f.c());
        intent.putExtras(bundle);
        return intent;
    }

    public String A() {
        return this.f10781l == 56302 ? "account_swap" : "normal";
    }

    public EnumC0695e B() {
        return this.f10774e;
    }

    public String C() {
        return H() != null ? H().h() : "";
    }

    public Integer D() {
        return Integer.valueOf(F().b());
    }

    public int E() {
        return this.f10781l;
    }

    public i F() {
        return this.f10778i;
    }

    public B0 G() {
        return this.f10775f;
    }

    public C1678a H() {
        return this.f10779j;
    }

    public void J() {
        com.beetalk.sdk.cache.l lVar = this.f10773d;
        if (lVar != null) {
            lVar.a();
        }
    }

    public void N() {
        this.f10775f = B0.CLOSED;
        c1.i.f(new Callable() { // from class: com.beetalk.sdk.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0755s.c(C0755s.this);
            }
        });
    }

    final void T(Activity activity, int i5, int i6, Intent intent) {
        C0693d.e eVar;
        C1678a c1678a;
        com.beetalk.sdk.helper.N.b(activity, "currentActivity");
        C0713k.a("onActivityResult", new Object[0]);
        if (i5 != this.f10781l) {
            return;
        }
        W2.b bVar = null;
        if (intent == null || i6 != -1) {
            if (i6 == 0) {
                synchronized (C0755s.class) {
                    B0 b02 = this.f10775f;
                    try {
                        eVar = (C0693d.e) intent.getExtras().getSerializable("auth_result");
                    } catch (NullPointerException e5) {
                        C0713k.b(e5);
                        eVar = null;
                    }
                    if (eVar == null || eVar.f10205d != C0693d.e.f10201h) {
                        int intValue = eVar == null ? com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue() : eVar.f10205d;
                        if (intValue == com.garena.pay.android.l.ACCESS_TOKEN_INVALID_GRANT.b().intValue()) {
                            X();
                        }
                        g0(B0.CLOSED_WITH_ERROR, intValue);
                        com.garena.pay.android.l c5 = com.garena.pay.android.l.c(intValue);
                        String str = eVar == null ? "" : eVar.f10208g;
                        bVar = !TextUtils.isEmpty(str) ? new W2.b(c5, c5.d(), str) : new W2.b(c5);
                    } else {
                        g0(B0.CLOSED, com.garena.pay.android.l.USER_CANCELLED.b().intValue());
                    }
                    V(b02, this.f10775f, bVar);
                }
                return;
            }
            return;
        }
        synchronized (C0755s.class) {
            try {
                C0713k.a("onActivityResult: success", new Object[0]);
                B0 b03 = this.f10775f;
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    return;
                }
                C0693d.e eVar2 = (C0693d.e) extras.getSerializable("auth_result");
                if (eVar2 != null && (c1678a = eVar2.f10203b) != null) {
                    i c6 = i.c(c1678a.f());
                    if (c6 == null) {
                        B0 b04 = B0.CLOSED_WITH_ERROR;
                        g0(b04, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
                        V(b03, b04, new Exception("Unsupported platform"));
                        return;
                    }
                    this.f10778i = c6;
                    C1678a c1678a2 = eVar2.f10203b;
                    this.f10779j = c1678a2;
                    c1678a2.t(c1678a2.h());
                    this.f10773d.l(this.f10779j);
                    if (this.f10778i == i.GUEST) {
                        this.f10773d.k(this.f10779j);
                    }
                    B0 b05 = B0.TOKEN_AVAILABLE;
                    g0(b05, com.garena.pay.android.l.SUCCESS.b().intValue());
                    V(b03, b05, null);
                }
            } finally {
            }
        }
    }

    void X() {
        C1678a c1678a = this.f10779j;
        if (c1678a != null) {
            c1678a.p("");
            this.f10779j.q(0);
            this.f10779j.r(0);
            this.f10775f = B0.CLOSED_WITH_ERROR;
            this.f10780k = com.garena.pay.android.l.ACCESS_TOKEN_INVALID_GRANT.b().intValue();
        }
        com.beetalk.sdk.cache.l lVar = this.f10773d;
        if (lVar != null) {
            lVar.m("com.garena.msdk.token");
            if (this.f10778i == i.GUEST) {
                this.f10773d.n();
            }
        }
    }

    public void b0(com.beetalk.sdk.cache.l lVar) {
        this.f10773d = lVar;
    }

    public synchronized C0755s g0(B0 b02, int i5) {
        this.f10775f = b02;
        this.f10780k = i5;
        return this;
    }

    public String r() {
        return this.f10776g;
    }

    public String s() {
        return this.f10777h;
    }

    public com.beetalk.sdk.cache.l t() {
        return this.f10773d;
    }

    public int y() {
        return this.f10780k;
    }

    private C0755s(Context context, String str, String str2, EnumC0695e enumC0695e, int i5, i iVar, com.beetalk.sdk.cache.l lVar) {
        this.f10772c = new Object();
        this.f10780k = com.garena.pay.android.l.UNKNOWN_ERROR.b().intValue();
        this.f10782m = false;
        this.f10783n = 3600;
        if (context != null && TextUtils.isEmpty(str)) {
            str = X.J();
        }
        lVar = lVar == null ? new com.beetalk.sdk.cache.k(context) : lVar;
        this.f10773d = lVar;
        C1678a h5 = lVar.h();
        if (h5 != null && h5.f() == iVar.b() && h5.m()) {
            this.f10779j = h5;
        }
        com.beetalk.sdk.helper.N.b(str, "applicationId");
        this.f10776g = str;
        this.f10777h = str2;
        this.f10774e = enumC0695e;
        this.f10770a = new Handler(Looper.getMainLooper());
        this.f10771b = new ArrayList();
        this.f10781l = i5;
        this.f10778i = iVar;
        this.f10775f = this.f10779j != null ? B0.TOKEN_AVAILABLE : B0.CREATED;
    }

    /* renamed from: com.beetalk.sdk.s$f */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        private final Context f10793a;

        /* renamed from: b, reason: collision with root package name */
        private String f10794b;

        /* renamed from: c, reason: collision with root package name */
        private String f10795c;

        /* renamed from: d, reason: collision with root package name */
        private EnumC0695e f10796d;

        /* renamed from: e, reason: collision with root package name */
        private com.beetalk.sdk.cache.l f10797e;

        /* renamed from: f, reason: collision with root package name */
        private int f10798f;

        /* renamed from: g, reason: collision with root package name */
        private i f10799g;

        public f(Context context) {
            this.f10797e = null;
            this.f10798f = 56221;
            this.f10799g = i.GARENA;
            this.f10793a = context;
        }

        public C0755s a() {
            com.beetalk.sdk.cache.l lVar = this.f10797e;
            if (lVar == null) {
                switch (this.f10798f) {
                    case 56300:
                        lVar = com.beetalk.sdk.cache.k.r();
                        break;
                    case 56301:
                        lVar = com.beetalk.sdk.cache.k.s();
                        break;
                    case 56302:
                        lVar = com.beetalk.sdk.cache.k.t();
                        lVar.a();
                        break;
                }
            }
            return new C0755s(this.f10793a, this.f10794b, this.f10795c, this.f10796d, this.f10798f, this.f10799g, lVar);
        }

        public f b(String str) {
            this.f10794b = str;
            return this;
        }

        public f c(String str) {
            this.f10795c = str;
            return this;
        }

        public f d(EnumC0695e enumC0695e) {
            this.f10796d = enumC0695e;
            return this;
        }

        public f e(com.beetalk.sdk.cache.l lVar) {
            this.f10797e = lVar;
            return this;
        }

        public f f(int i5) {
            this.f10798f = i5;
            return this;
        }

        public f g(i iVar) {
            this.f10799g = iVar;
            return this;
        }

        public f() {
            this.f10797e = null;
            this.f10798f = 56221;
            this.f10799g = i.GARENA;
            this.f10793a = X.M();
        }
    }
}
