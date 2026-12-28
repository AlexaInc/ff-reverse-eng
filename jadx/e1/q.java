package e1;

import android.app.Activity;
import com.beetalk.sdk.B0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.account.security.model.SecurityVerifierBindInfo;
import com.beetalk.sdk.account.security.model.SwapTokenInfo;
import com.beetalk.sdk.helper.A;
import com.beetalk.sdk.helper.M;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.model.CommonResponse;
import g1.C1504a;
import h1.AbstractC1527a;
import h1.EnumC1528b;
import h1.c;
import java.util.Locale;
import java.util.concurrent.Callable;
import k1.C1678a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f18413a = new q();

    private q() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String A(h1.c cVar, String str, Locale locale, EnumC1528b enumC1528b) {
        String b5;
        Intrinsics.checkNotNullParameter(cVar, "$recipient");
        Intrinsics.checkNotNullParameter(str, "$region");
        Intrinsics.checkNotNullParameter(locale, "$locale");
        Intrinsics.checkNotNullParameter(enumC1528b, "$otpFlow");
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.b(h5);
        bVar.e(cVar);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        if (cVar instanceof c.b) {
            str = null;
        } else if (str.length() == 0) {
            str = A.a();
        }
        b5 = r.b(sVar.g(h5, str, f18413a.F(), locale, cVar, enumC1528b));
        return b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SecurityVerifierBindInfo C() {
        String h5 = t.h(X.M());
        b.f18383a.b(h5);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        g1.b f5 = sVar.f(h5, f18413a.F());
        if (f5.c()) {
            return new SecurityVerifierBindInfo(f5);
        }
        throw C1462a.f18382a.a(f5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String E(h1.c cVar, String str, Locale locale) {
        String b5;
        Intrinsics.checkNotNullParameter(cVar, "$recipient");
        Intrinsics.checkNotNullParameter(str, "$region");
        Intrinsics.checkNotNullParameter(locale, "$locale");
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.b(h5);
        bVar.e(cVar);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        if (cVar instanceof c.b) {
            str = null;
        } else if (str.length() == 0) {
            str = A.a();
        }
        b5 = r.b(sVar.m(h5, str, locale, cVar));
        return b5;
    }

    private final String F() {
        C0755s w5 = C0755s.w();
        if (!C0755s.j(w5)) {
            throw new W2.b(com.garena.pay.android.l.GOP_ERROR_TOKEN);
        }
        C1678a H5 = w5.H();
        Intrinsics.c(H5);
        String c5 = H5.c();
        Intrinsics.checkNotNullExpressionValue(c5, "getAuthToken(...)");
        return c5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String H(String str, h1.c cVar) {
        Intrinsics.checkNotNullParameter(str, "$otp");
        Intrinsics.checkNotNullParameter(cVar, "$recipient");
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.b(h5);
        bVar.h(str);
        bVar.e(cVar);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        g1.d n5 = sVar.n(h5, f18413a.F(), str, cVar);
        if (n5.c() && n5.d().length() == 0) {
            throw new W2.b(com.garena.pay.android.l.ERROR, "service respond empty security token");
        }
        if (n5.b().length() > 0) {
            throw C1462a.f18382a.a(n5);
        }
        if (n5.a() != com.beetalk.sdk.networking.s.SUCCESS.b()) {
            throw new W2.b(com.garena.pay.android.l.GOP_ERROR_SERVER, n5.b());
        }
        c.f18384a.g(n5.d());
        return "Success";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J(AbstractC1527a.b bVar, h1.c cVar) {
        String b5;
        Intrinsics.checkNotNullParameter(bVar, "$credential");
        Intrinsics.checkNotNullParameter(cVar, "$recipient");
        String h5 = t.h(X.M());
        b bVar2 = b.f18383a;
        bVar2.b(h5);
        bVar2.c(bVar);
        bVar2.e(cVar);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        g1.c o5 = sVar.o(h5, f18413a.F(), bVar, cVar);
        if (o5.c()) {
            c.f18384a.e(o5.d());
        }
        b5 = r.b(o5);
        return b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String L(AbstractC1527a.c cVar, h1.c cVar2) {
        String b5;
        Intrinsics.checkNotNullParameter(cVar, "$credential");
        Intrinsics.checkNotNullParameter(cVar2, "$recipient");
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.b(h5);
        bVar.c(cVar);
        bVar.e(cVar2);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        g1.c o5 = sVar.o(h5, f18413a.F(), cVar, cVar2);
        if (o5.c()) {
            c.f18384a.e(o5.d());
        }
        b5 = r.b(o5);
        return b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SwapTokenInfo N(String str, h1.c cVar) {
        Intrinsics.checkNotNullParameter(str, "$otp");
        Intrinsics.checkNotNullParameter(cVar, "$recipient");
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.h(str);
        bVar.e(cVar);
        bVar.b(h5);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        g1.e p5 = sVar.p(h5, str, cVar);
        if (!p5.c()) {
            throw C1462a.f18382a.a(p5);
        }
        SwapTokenInfo swapTokenInfo = new SwapTokenInfo(p5);
        c.f18384a.f(swapTokenInfo.a());
        return swapTokenInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o() {
        String b5;
        String h5 = t.h(X.M());
        b.f18383a.b(h5);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        b5 = r.b(sVar.a(h5, f18413a.F()));
        return b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(String str, h1.c cVar) {
        String b5;
        Intrinsics.checkNotNullParameter(str, "$secondaryPassword");
        Intrinsics.checkNotNullParameter(cVar, "$recipient");
        c cVar2 = c.f18384a;
        String c5 = cVar2.c();
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.b(h5);
        bVar.g(c5);
        bVar.f(str);
        bVar.e(cVar);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        CommonResponse b6 = sVar.b(h5, f18413a.F(), cVar, c5, str);
        if (b6.c()) {
            cVar2.g("");
        }
        b5 = r.b(b6);
        return b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String s(h1.c cVar) {
        String b5;
        Intrinsics.checkNotNullParameter(cVar, "$recipient");
        c cVar2 = c.f18384a;
        String c5 = cVar2.c();
        String a5 = cVar2.a();
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.b(h5);
        bVar.e(cVar);
        bVar.g(c5);
        bVar.d(a5);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        CommonResponse c6 = sVar.c(h5, f18413a.F(), a5, c5, cVar);
        if (c6.c()) {
            cVar2.d();
        }
        b5 = r.b(c6);
        return b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String u() {
        String b5;
        c cVar = c.f18384a;
        String a5 = cVar.a();
        String h5 = t.h(X.M());
        b bVar = b.f18383a;
        bVar.b(h5);
        bVar.d(a5);
        s sVar = s.f18414a;
        Intrinsics.c(h5);
        CommonResponse d5 = sVar.d(h5, f18413a.F(), a5);
        if (d5.c()) {
            cVar.e("");
        }
        b5 = r.b(d5);
        return b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(C0755s c0755s, C0755s.h hVar, Activity activity, g2.o oVar) {
        Intrinsics.checkNotNullParameter(hVar, "$callback");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(oVar, "it");
        if (oVar.u() || oVar.s()) {
            Exception q5 = oVar.q();
            W2.b bVar = q5 instanceof W2.b ? (W2.b) q5 : null;
            if (bVar == null) {
                com.garena.pay.android.l lVar = com.garena.pay.android.l.NETWORK_EXCEPTION;
                String message = q5 != null ? q5.getMessage() : null;
                bVar = new W2.b(lVar, message != null ? message : "");
            }
            if (c0755s == null) {
                c0755s = new C0755s.f().a();
            }
            B0 b02 = B0.CLOSED_WITH_ERROR;
            Integer b5 = bVar.a().b();
            Intrinsics.checkNotNullExpressionValue(b5, "getCode(...)");
            c0755s.g0(b02, b5.intValue());
            hVar.onSessionProcessed(c0755s, q5);
        } else {
            Object r5 = oVar.r();
            Intrinsics.c(r5);
            C1504a c1504a = (C1504a) r5;
            if (c1504a.b().length() > 0) {
                W2.b a5 = C1462a.f18382a.a(c1504a);
                if (a5.a() == com.garena.pay.android.l.ERROR_TOKEN_SESSION) {
                    C0755s.f0(null);
                    c0755s.J();
                }
                C0755s a6 = new C0755s.f().a();
                B0 b03 = B0.CLOSED_WITH_ERROR;
                Integer b6 = a5.a().b();
                Intrinsics.checkNotNullExpressionValue(b6, "getCode(...)");
                hVar.onSessionProcessed(a6.g0(b03, b6.intValue()), a5);
                return Unit.a;
            }
            Intrinsics.c(c0755s);
            com.beetalk.sdk.cache.k.q().l(c1504a.d(c0755s));
            c0755s.J();
            c.f18384a.f("");
            if (X.U(activity)) {
                X.e0(activity, hVar);
            } else {
                C0755s a7 = new C0755s.f().a();
                B0 b04 = B0.CLOSED_WITH_ERROR;
                Integer b7 = com.garena.pay.android.l.LOGIN_FAILED.b();
                Intrinsics.checkNotNullExpressionValue(b7, "getCode(...)");
                hVar.onSessionProcessed(a7.g0(b04, b7.intValue()), null);
            }
        }
        return Unit.a;
    }

    private final g2.o x(C0755s c0755s) {
        if (c0755s == null) {
            return g2.o.f18891j.r(new W2.b(com.garena.pay.android.l.ERROR_TOKEN_SESSION, "swap session doesn't exist"));
        }
        C1678a H5 = c0755s.H();
        final String c5 = H5 != null ? H5.c() : null;
        final String b5 = c.f18384a.b();
        final String h5 = t.h(X.M());
        return (c5 == null || c5.length() == 0) ? g2.o.f18891j.r(new W2.b(com.garena.pay.android.l.ERROR_TOKEN_SESSION, "invalid access token")) : b5.length() == 0 ? g2.o.f18891j.r(new W2.b(com.garena.pay.android.l.ERROR_IN_PARAMS, "invalid swap OpenID")) : (h5 == null || h5.length() == 0) ? g2.o.f18891j.r(new W2.b(com.garena.pay.android.l.ERROR_TOKEN_SESSION, "invalid AppID")) : g2.o.f18891j.j(new Callable() { // from class: e1.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1504a y5;
                y5 = q.y(b5, c5, h5);
                return y5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1504a y(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "$openId");
        return s.f18414a.e(str, str2, str3);
    }

    public final void B(Activity activity, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                SecurityVerifierBindInfo C5;
                C5 = q.C();
                return C5;
            }
        });
    }

    public final void D(Activity activity, final String str, final Locale locale, final h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String E5;
                E5 = q.E(h1.c.this, str, locale);
                return E5;
            }
        });
    }

    public final void G(Activity activity, final String str, final h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "otp");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String H5;
                H5 = q.H(str, cVar);
                return H5;
            }
        });
    }

    public final void I(Activity activity, final AbstractC1527a.b bVar, final h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bVar, "credential");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String J5;
                J5 = q.J(AbstractC1527a.b.this, cVar);
                return J5;
            }
        });
    }

    public final void K(Activity activity, final AbstractC1527a.c cVar, final h1.c cVar2, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cVar, "credential");
        Intrinsics.checkNotNullParameter(cVar2, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String L5;
                L5 = q.L(AbstractC1527a.c.this, cVar2);
                return L5;
            }
        });
    }

    public final void M(Activity activity, final String str, final h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "otp");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                SwapTokenInfo N5;
                N5 = q.N(str, cVar);
                return N5;
            }
        });
    }

    public final void n(Activity activity, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String o5;
                o5 = q.o();
                return o5;
            }
        });
    }

    public final void p(Activity activity, final h1.c cVar, final String str, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(str, "secondaryPassword");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String q5;
                q5 = q.q(str, cVar);
                return q5;
            }
        });
    }

    public final void r(Activity activity, final h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String s5;
                s5 = q.s(h1.c.this);
                return s5;
            }
        });
    }

    public final void t(Activity activity, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String u5;
                u5 = q.u();
                return u5;
            }
        });
    }

    public final void v(final Activity activity, final C0755s.h hVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(hVar, "callback");
        final C0755s n02 = X.n0();
        com.beetalk.sdk.exts.b.a(x(n02), new g2.f() { // from class: e1.f
            @Override // g2.f
            public final Object a(g2.o oVar) {
                Unit w5;
                w5 = q.w(C0755s.this, hVar, activity, oVar);
                return w5;
            }
        });
    }

    public final void z(Activity activity, final String str, final Locale locale, final h1.c cVar, final EnumC1528b enumC1528b, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(enumC1528b, "otpFlow");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        M.e(activity, eVar, new Callable() { // from class: e1.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String A5;
                A5 = q.A(h1.c.this, str, locale, enumC1528b);
                return A5;
            }
        });
    }
}
