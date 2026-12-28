package com.beetalk.sdk.registration;

import android.app.Activity;
import android.os.Build;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.networking.model.LocaleRegion;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import x1.C2452a;
import y1.C2509b;
import y1.C2510c;

@Metadata
/* renamed from: com.beetalk.sdk.registration.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0744i {

    /* renamed from: a, reason: collision with root package name */
    public static final a f10686a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private static com.beetalk.sdk.registration.model.a f10687b;

    @Metadata
    /* renamed from: com.beetalk.sdk.registration.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(com.beetalk.sdk.registration.model.a aVar) {
            C0744i.f10687b = aVar;
        }

        private a() {
        }
    }

    private final void j(Activity activity, final X.e eVar) {
        if (Build.VERSION.SDK_INT < 23) {
            eVar.onPluginResult(F2.a.b(com.garena.pay.android.l.UNSUPPORTED_API, "Can not use age signal APIs below Android 6"));
        } else {
            new C0749n(activity, f10687b).g(new X.e() { // from class: com.beetalk.sdk.registration.d
                @Override // com.beetalk.sdk.plugin.b
                public final void onPluginResult(Object obj) {
                    C0744i.k(X.e.this, (F2.a) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(X.e eVar, F2.a aVar) {
        Intrinsics.checkNotNullParameter(eVar, "$callback");
        if (aVar.h()) {
            com.beetalk.sdk.registration.model.a aVar2 = (com.beetalk.sdk.registration.model.a) aVar.j();
            C0713k.a("Check Google Age Signals success - " + (aVar2 != null ? aVar2.a() : null) + " " + (aVar2 != null ? aVar2.b() : null), Boolean.FALSE);
        } else {
            C0713k.a("Check Google Age Signals failed - " + aVar.d() + " " + aVar.e().getLocalizedMessage(), Boolean.FALSE);
        }
        eVar.onPluginResult(aVar);
    }

    private final void l(Activity activity, final String str, final X.e eVar) {
        j(activity, new X.e() { // from class: com.beetalk.sdk.registration.e
            @Override // com.beetalk.sdk.plugin.b
            public final void onPluginResult(Object obj) {
                C0744i.m(str, eVar, (F2.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(final String str, final X.e eVar, F2.a aVar) {
        Intrinsics.checkNotNullParameter(str, "$region");
        Intrinsics.checkNotNullParameter(eVar, "$callback");
        final com.beetalk.sdk.registration.model.a aVar2 = aVar.h() ? (com.beetalk.sdk.registration.model.a) aVar.j() : new com.beetalk.sdk.registration.model.a(4, null, null);
        com.beetalk.sdk.exts.b.a(g2.o.f18891j.j(new Callable() { // from class: com.beetalk.sdk.registration.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Unit n5;
                n5 = C0744i.n(str, aVar2);
                return n5;
            }
        }).n(new g2.f() { // from class: com.beetalk.sdk.registration.g
            @Override // g2.f
            public final Object a(g2.o oVar) {
                g2.o o5;
                o5 = C0744i.o(str, oVar);
                return o5;
            }
        }, g2.o.f18892k), new g2.f() { // from class: com.beetalk.sdk.registration.h
            @Override // g2.f
            public final Object a(g2.o oVar) {
                Unit p5;
                p5 = C0744i.p(X.e.this, aVar2, oVar);
                return p5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(String str, com.beetalk.sdk.registration.model.a aVar) {
        Intrinsics.checkNotNullParameter(str, "$region");
        C2452a.f23868a.a(str, aVar.a(), aVar.b(), aVar.c());
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g2.o o(String str, g2.o oVar) {
        Intrinsics.checkNotNullParameter(str, "$region");
        Intrinsics.checkNotNullParameter(oVar, "it");
        return com.beetalk.sdk.exts.b.c(oVar) ? g2.o.f18891j.s(x1.b.e(x1.b.f23869a, str, null, 2, null)) : g2.o.f18891j.r(oVar.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(X.e eVar, com.beetalk.sdk.registration.model.a aVar, g2.o oVar) {
        Intrinsics.checkNotNullParameter(eVar, "$callback");
        Intrinsics.checkNotNullParameter(oVar, "it");
        C2510c c2510c = (C2510c) oVar.r();
        if (!com.beetalk.sdk.exts.b.c(oVar) || c2510c == null) {
            eVar.onPluginResult(F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, oVar.q()));
        } else {
            com.beetalk.sdk.registration.model.j jVar = new com.beetalk.sdk.registration.model.j(c2510c);
            Intrinsics.c(aVar);
            eVar.onPluginResult(F2.a.i(new com.beetalk.sdk.registration.model.h(jVar, aVar)));
        }
        return Unit.a;
    }

    private final boolean q(String str) {
        return LocaleRegion.INSTANCE.a(str, LocaleRegion.US, LocaleRegion.BR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2509b s(String str) {
        Intrinsics.checkNotNullParameter(str, "$region");
        x1.b bVar = x1.b.f23869a;
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return x1.b.b(bVar, upperCase, null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(C0744i c0744i, Activity activity, String str, X.e eVar, g2.o oVar) {
        Intrinsics.checkNotNullParameter(c0744i, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(str, "$region");
        Intrinsics.checkNotNullParameter(eVar, "$callback");
        Intrinsics.checkNotNullParameter(oVar, "it");
        if (com.beetalk.sdk.exts.b.c(oVar)) {
            C2509b c2509b = (C2509b) oVar.r();
            if (c2509b == null || !c2509b.i()) {
                eVar.onPluginResult(F2.a.b(com.garena.pay.android.l.UNSUPPORTED_API, "google switch is off"));
            } else {
                c0744i.l(activity, str, eVar);
            }
        } else {
            eVar.onPluginResult(F2.a.a(com.garena.pay.android.l.GOP_ERROR_SERVER, oVar.q()));
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(X.e eVar, F2.a aVar) {
        Object a5;
        Intrinsics.checkNotNullParameter(eVar, "$callback");
        if (aVar.h()) {
            Object j5 = aVar.j();
            Intrinsics.checkNotNullExpressionValue(j5, "unwrap(...)");
            a5 = F2.a.i(new com.beetalk.sdk.registration.model.h(null, (com.beetalk.sdk.registration.model.a) j5, 1, null));
        } else {
            a5 = F2.a.a(aVar.d(), aVar.e());
        }
        eVar.onPluginResult(a5);
    }

    public final void r(final Activity activity, final String str, final X.e eVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(eVar, "callback");
        if (!q(str)) {
            eVar.onPluginResult(F2.a.b(com.garena.pay.android.l.UNSUPPORTED_API, "region is not supported"));
        } else if (LocaleRegion.INSTANCE.a(str, LocaleRegion.BR)) {
            com.beetalk.sdk.exts.b.a(g2.o.f18891j.j(new Callable() { // from class: com.beetalk.sdk.registration.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C2509b s5;
                    s5 = C0744i.s(str);
                    return s5;
                }
            }), new g2.f() { // from class: com.beetalk.sdk.registration.b
                @Override // g2.f
                public final Object a(g2.o oVar) {
                    Unit t5;
                    t5 = C0744i.t(C0744i.this, activity, str, eVar, oVar);
                    return t5;
                }
            });
        } else {
            j(activity, new X.e() { // from class: com.beetalk.sdk.registration.c
                @Override // com.beetalk.sdk.plugin.b
                public final void onPluginResult(Object obj) {
                    C0744i.u(X.e.this, (F2.a) obj);
                }
            });
        }
    }
}
