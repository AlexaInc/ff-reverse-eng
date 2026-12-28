package com.beetalk.sdk.networking;

import Z7.B;
import Z7.z;
import co.datadome.sdk.DataDomeInterceptor;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.F;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n8.a;
import s7.p;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f10377a = new m();

    /* renamed from: b, reason: collision with root package name */
    private static final s7.i f10378b = s7.j.a(b.f10381b);

    /* renamed from: c, reason: collision with root package name */
    private static final com.beetalk.sdk.networking.interceptor.b f10379c = new com.beetalk.sdk.networking.interceptor.b();

    /* renamed from: d, reason: collision with root package name */
    private static final List f10380d = new ArrayList();

    @Metadata
    public static final class a implements Z7.n {
        a() {
        }

        public void a(Z7.v vVar, List list) {
            Intrinsics.checkNotNullParameter(vVar, "url");
            Intrinsics.checkNotNullParameter(list, "cookies");
        }

        public List b(Z7.v vVar) {
            Intrinsics.checkNotNullParameter(vVar, "url");
            if (A0.f10012f.contains(vVar.toString())) {
                String d5 = new com.beetalk.sdk.cache.i().d();
                Intrinsics.c(d5);
                if (d5.length() > 0) {
                    Z7.m c5 = Z7.m.j.c(vVar, d5);
                    List e5 = c5 != null ? CollectionsKt.e(c5) : null;
                    return e5 == null ? CollectionsKt.k() : e5;
                }
            }
            return CollectionsKt.k();
        }
    }

    @Metadata
    static final class b extends G7.n implements Function0<z> {

        /* renamed from: b, reason: collision with root package name */
        public static final b f10381b = new b();

        b() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final z invoke() {
            return new z.a().d(new Z7.c(new File(X.M().getCacheDir(), "msdk_http_cache"), 10485760L)).i(new Z7.p(g2.o.f18892k)).c();
        }
    }

    @Metadata
    static final class c extends G7.n implements Function0<z.a> {

        /* renamed from: b, reason: collision with root package name */
        public static final c f10382b = new c();

        c() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final z.a invoke() {
            return m.f10377a.l();
        }
    }

    @Metadata
    static final class d extends G7.n implements Function0<z.a> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.beetalk.sdk.networking.interceptor.e f10383b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.beetalk.sdk.networking.interceptor.e eVar) {
            super(0);
            this.f10383b = eVar;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final z.a invoke() {
            return m.f10377a.l().a(new com.beetalk.sdk.networking.interceptor.a(this.f10383b));
        }
    }

    private m() {
    }

    private final Z7.n f() {
        return new a();
    }

    private final Object g(String str) {
        try {
            p.a aVar = s7.p.b;
            if (!Z7.q.b.a(str).isEmpty()) {
                return s7.p.b(Boolean.TRUE);
            }
            return s7.p.b(s7.q.a(new IllegalStateException("Cannot access this domain: " + str)));
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            return s7.p.b(s7.q.a(th));
        }
    }

    private final z.a h(z.a aVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.P(60L, timeUnit);
        aVar.g(60L, timeUnit);
        aVar.a(new com.beetalk.sdk.networking.interceptor.f(t.f10446a.a().c()));
        aVar.a(new com.beetalk.sdk.networking.interceptor.d());
        aVar.a(new com.beetalk.sdk.networking.interceptor.c(f10379c));
        aVar.h(f10377a.f());
        return aVar;
    }

    public static /* synthetic */ z j(m mVar, boolean z5, String str, Function0 function0, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str = "";
        }
        if ((i5 & 4) != 0) {
            function0 = c.f10382b;
        }
        return mVar.i(z5, str, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        C0713k.a("OkHttp:" + com.beetalk.sdk.helper.t.D(str), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z.a l() {
        return h(m().H());
    }

    private final z m() {
        return (z) f10378b.getValue();
    }

    private final z o(boolean z5, com.beetalk.sdk.networking.interceptor.e eVar) {
        return j(this, z5, null, new d(eVar), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(String str, B b5) {
        Intrinsics.checkNotNullParameter(str, "$signatureKey");
        Intrinsics.checkNotNullParameter(b5, "it");
        String a5 = F.a(str, o.f(b5));
        Intrinsics.checkNotNullExpressionValue(a5, "HMAC256Digest(...)");
        return a5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(String str, B b5) {
        Intrinsics.checkNotNullParameter(str, "$signatureKey");
        Intrinsics.checkNotNullParameter(b5, "it");
        String a5 = F.a(str, o.e(b5, false, 1, null));
        Intrinsics.checkNotNullExpressionValue(a5, "HMAC256Digest(...)");
        return a5;
    }

    public final Object e(String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        try {
            p.a aVar = s7.p.b;
            Z7.v f5 = Z7.v.k.f(str);
            if (f5 == null) {
                return s7.p.b(s7.q.a(new IllegalStateException("Parse url failed")));
            }
            String i5 = f5.i();
            if (!s7.p.g(f10377a.g(i5))) {
                String a5 = f10379c.a(i5);
                if (a5 == null) {
                    return s7.p.b(s7.q.a(new IllegalStateException("Backup host not found")));
                }
                str = f5.k().g(a5).c().toString();
            }
            return s7.p.b(str);
        } catch (Throwable th) {
            p.a aVar2 = s7.p.b;
            return s7.p.b(s7.q.a(th));
        }
    }

    public final z i(boolean z5, String str, Function0 function0) {
        Intrinsics.checkNotNullParameter(str, "dataDomeUserAgent");
        Intrinsics.checkNotNullParameter(function0, "clientBuilderProvider");
        z.a aVar = (z.a) function0.invoke();
        if (z5) {
            DataDomeInterceptor a5 = new com.beetalk.sdk.networking.a(false, null, null, 7, null).a();
            Z7.n dataDomeCookieJar = a5.getDataDomeCookieJar(f10377a.f());
            Intrinsics.checkNotNullExpressionValue(dataDomeCookieJar, "getDataDomeCookieJar(...)");
            aVar.h(dataDomeCookieJar);
            aVar.a(a5);
            if (str.length() > 0) {
                aVar.a(new com.beetalk.sdk.networking.interceptor.f(str));
            }
        }
        n8.a aVar2 = new n8.a(new a.b() { // from class: com.beetalk.sdk.networking.j
            public final void log(String str2) {
                m.k(str2);
            }
        });
        aVar2.b(!A0.f10009c ? a.a.d : a.a.a);
        aVar.a(aVar2);
        ListIterator listIterator = f10380d.listIterator();
        while (listIterator.hasNext()) {
            aVar.a((Z7.w) listIterator.next());
        }
        return aVar.c();
    }

    public final z n(final String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "signatureKey");
        return o(z5, new com.beetalk.sdk.networking.interceptor.e() { // from class: com.beetalk.sdk.networking.k
            @Override // com.beetalk.sdk.networking.interceptor.e
            public final String a(B b5) {
                String p5;
                p5 = m.p(str, b5);
                return p5;
            }
        });
    }

    public final z q(final String str, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "signatureKey");
        return o(z5, new com.beetalk.sdk.networking.interceptor.e() { // from class: com.beetalk.sdk.networking.l
            @Override // com.beetalk.sdk.networking.interceptor.e
            public final String a(B b5) {
                String r5;
                r5 = m.r(str, b5);
                return r5;
            }
        });
    }
}
