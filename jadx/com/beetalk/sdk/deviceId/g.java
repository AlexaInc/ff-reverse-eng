package com.beetalk.sdk.deviceId;

import android.content.Context;
import android.content.SharedPreferences;
import c1.i;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.google.gson.Gson;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import l1.InterfaceC1977b;
import s7.p;
import s7.q;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f10218a = new g();

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f10219b = new AtomicBoolean(true);

    private g() {
    }

    private final String d() {
        return e().a();
    }

    private final l1.c e() {
        String string = k().getString(j(), "");
        String str = string != null ? string : "";
        Gson gson = com.beetalk.sdk.networking.h.f10358f;
        Intrinsics.checkNotNullExpressionValue(gson, "GLOBAL_GSON");
        Object cVar = new l1.c();
        if (str.length() != 0) {
            try {
                cVar = gson.fromJson(str, l1.c.class);
            } catch (Exception unused) {
            }
        }
        return (l1.c) cVar;
    }

    public static final String f() {
        if (!f10219b.get()) {
            return "";
        }
        String d5 = f10218a.d();
        i.f(new Callable() { // from class: com.beetalk.sdk.deviceId.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Unit g5;
                g5 = g.g();
                return g5;
            }
        });
        return d5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g() {
        Object b5;
        g gVar = f10218a;
        synchronized (gVar) {
            if (gVar.d().length() <= 0) {
                try {
                    p.a aVar = p.b;
                    b5 = p.b(InterfaceC1977b.f20656a.a());
                } catch (Throwable th) {
                    p.a aVar2 = p.b;
                    b5 = p.b(q.a(th));
                }
                if (p.f(b5)) {
                    b5 = null;
                }
                l1.c cVar = (l1.c) b5;
                if (cVar != null) {
                    f10218a.n(cVar);
                }
            }
        }
        return Unit.a;
    }

    public static final i h() {
        if (!f10219b.get()) {
            i t5 = i.t("");
            Intrinsics.checkNotNullExpressionValue(t5, "forResult(...)");
            return t5;
        }
        String d5 = f10218a.d();
        if (d5.length() <= 0) {
            d5 = null;
        }
        if (d5 != null) {
            i t6 = i.t(d5);
            Intrinsics.checkNotNullExpressionValue(t6, "forResult(...)");
            return t6;
        }
        i f5 = i.f(new Callable() { // from class: com.beetalk.sdk.deviceId.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String i5;
                i5 = g.i();
                return i5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(f5, "callInBackground(...)");
        return f5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i() {
        String d5;
        g gVar = f10218a;
        synchronized (gVar) {
            try {
                d5 = gVar.d();
                if (d5.length() <= 0) {
                    d5 = null;
                }
                if (d5 == null) {
                    l1.c a5 = InterfaceC1977b.f20656a.a();
                    if (a5 != null) {
                        gVar.n(a5);
                    }
                    String a6 = a5 != null ? a5.a() : null;
                    d5 = a6 == null ? "" : a6;
                }
            } finally {
            }
        }
        return d5;
    }

    private final String j() {
        return X.k().b() ? "deviceId" : "deviceId.sandbox";
    }

    private final SharedPreferences k() {
        Context M5 = X.M();
        Intrinsics.checkNotNullExpressionValue(M5, "getApplicationContext(...)");
        return com.beetalk.sdk.exts.e.a(M5, "com.garena.msdk.SERVICE_PREF");
    }

    public static final void l() {
        if (f10219b.get()) {
            i.f(new Callable() { // from class: com.beetalk.sdk.deviceId.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Unit m5;
                    m5 = g.m();
                    return m5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m() {
        g gVar = f10218a;
        synchronized (gVar) {
            try {
                l1.c e5 = gVar.e();
                if (e5.b() > System.currentTimeMillis() / 1000) {
                    C0713k.i("too early to refresh device id, skip", new Object[0]);
                } else {
                    String a5 = e5.a();
                    if (a5.length() == 0) {
                        C0713k.i("device id is empty, skip to refresh device id", new Object[0]);
                    } else {
                        l1.c b5 = InterfaceC1977b.f20656a.b(a5);
                        if (b5 == null) {
                            C0713k.a("refresh device id failed", new Object[0]);
                        } else {
                            gVar.n(b5);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.a;
    }

    private final void n(l1.c cVar) {
        SharedPreferences.Editor edit = k().edit();
        String j5 = f10218a.j();
        Gson gson = com.beetalk.sdk.networking.h.f10358f;
        Intrinsics.checkNotNullExpressionValue(gson, "GLOBAL_GSON");
        edit.putString(j5, com.beetalk.sdk.exts.h.b(gson, cVar));
        edit.apply();
    }

    public static final void o(boolean z5) {
        f10219b.set(z5);
    }
}
