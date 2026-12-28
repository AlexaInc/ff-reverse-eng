package com.beetalk.sdk;

import android.app.Activity;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import h1.AbstractC1527a;
import h1.EnumC1528b;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* renamed from: com.beetalk.sdk.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0689b {

    /* renamed from: a, reason: collision with root package name */
    public static final C0689b f10147a = new C0689b();

    private C0689b() {
    }

    public static final void b(Activity activity, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.n(activity, eVar);
    }

    public static final void c(Activity activity, h1.c cVar, String str, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(str, "secondaryPassword");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.p(activity, cVar, str, eVar);
    }

    public static final void d(Activity activity, h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.r(activity, cVar, eVar);
    }

    public static final void e(Activity activity, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.t(activity, eVar);
    }

    public static final void f(Activity activity, String str, h1.c cVar, EnumC1528b enumC1528b, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(enumC1528b, "otpFlow");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        h(activity, str, null, cVar, enumC1528b, eVar, 4, null);
    }

    public static final void g(Activity activity, String str, Locale locale, h1.c cVar, EnumC1528b enumC1528b, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(enumC1528b, "otpFlow");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q qVar = e1.q.f18413a;
        if (locale == null) {
            locale = com.beetalk.sdk.helper.A.d();
        }
        Locale locale2 = locale;
        Intrinsics.c(locale2);
        qVar.z(activity, str, locale2, cVar, enumC1528b, eVar);
    }

    public static /* synthetic */ void h(Activity activity, String str, Locale locale, h1.c cVar, EnumC1528b enumC1528b, X.e eVar, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str = "";
        }
        if ((i5 & 4) != 0) {
            locale = null;
        }
        g(activity, str, locale, cVar, enumC1528b, eVar);
    }

    public static final void i(Activity activity, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.B(activity, eVar);
    }

    public static final void j(Activity activity, String str, h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        l(activity, str, null, cVar, eVar, 4, null);
    }

    public static final void k(Activity activity, String str, Locale locale, h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q qVar = e1.q.f18413a;
        if (locale == null) {
            locale = com.beetalk.sdk.helper.A.d();
        }
        Locale locale2 = locale;
        Intrinsics.c(locale2);
        qVar.D(activity, str, locale2, cVar, eVar);
    }

    public static /* synthetic */ void l(Activity activity, String str, Locale locale, h1.c cVar, X.e eVar, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str = "";
        }
        if ((i5 & 4) != 0) {
            locale = null;
        }
        k(activity, str, locale, cVar, eVar);
    }

    public static final void m(Activity activity, final C0755s.h hVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(hVar, "callback");
        e1.q.f18413a.v(activity, new C0755s.h() { // from class: com.beetalk.sdk.a
            @Override // com.beetalk.sdk.C0755s.h
            public final void onSessionProcessed(C0755s c0755s, Exception exc) {
                C0689b.n(C0755s.h.this, c0755s, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(C0755s.h hVar, C0755s c0755s, Exception exc) {
        Intrinsics.checkNotNullParameter(hVar, "$callback");
        hVar.onSessionProcessed(c0755s, exc);
        if (c0755s.G().c()) {
            C0755s.m(null);
        }
    }

    public static final void o(Activity activity, String str, h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "otp");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.G(activity, str, cVar, eVar);
    }

    public static final void p(Activity activity, AbstractC1527a.b bVar, h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bVar, "credential");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.I(activity, bVar, cVar, eVar);
    }

    public static final void q(Activity activity, AbstractC1527a.c cVar, h1.c cVar2, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cVar, "credential");
        Intrinsics.checkNotNullParameter(cVar2, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.K(activity, cVar, cVar2, eVar);
    }

    public static final void r(Activity activity, String str, h1.c cVar, X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "otp");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        e1.q.f18413a.M(activity, str, cVar, eVar);
    }
}
