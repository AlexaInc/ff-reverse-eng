package b3;

import e3.C1464a;
import e3.C1465b;
import e3.C1466c;
import e3.C1467d;
import e3.C1468e;
import e3.C1469f;

/* renamed from: b3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0556a implements H5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final H5.a f8968a = new C0556a();

    /* renamed from: b3.a$a, reason: collision with other inner class name */
    private static final class C0145a implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final C0145a f8969a = new C0145a();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f8970b = G5.c.a("window").b(J5.a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final G5.c f8971c = G5.c.a("logSourceMetrics").b(J5.a.b().c(2).a()).a();

        /* renamed from: d, reason: collision with root package name */
        private static final G5.c f8972d = G5.c.a("globalMetrics").b(J5.a.b().c(3).a()).a();

        /* renamed from: e, reason: collision with root package name */
        private static final G5.c f8973e = G5.c.a("appNamespace").b(J5.a.b().c(4).a()).a();

        private C0145a() {
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C1464a c1464a, G5.e eVar) {
            eVar.a(f8970b, c1464a.d());
            eVar.a(f8971c, c1464a.c());
            eVar.a(f8972d, c1464a.b());
            eVar.a(f8973e, c1464a.a());
        }
    }

    /* renamed from: b3.a$b */
    private static final class b implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final b f8974a = new b();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f8975b = G5.c.a("storageMetrics").b(J5.a.b().c(1).a()).a();

        private b() {
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C1465b c1465b, G5.e eVar) {
            eVar.a(f8975b, c1465b.a());
        }
    }

    /* renamed from: b3.a$c */
    private static final class c implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final c f8976a = new c();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f8977b = G5.c.a("eventsDroppedCount").b(J5.a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final G5.c f8978c = G5.c.a("reason").b(J5.a.b().c(3).a()).a();

        private c() {
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C1466c c1466c, G5.e eVar) {
            eVar.c(f8977b, c1466c.a());
            eVar.a(f8978c, c1466c.b());
        }
    }

    /* renamed from: b3.a$d */
    private static final class d implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final d f8979a = new d();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f8980b = G5.c.a("logSource").b(J5.a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final G5.c f8981c = G5.c.a("logEventDropped").b(J5.a.b().c(2).a()).a();

        private d() {
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C1467d c1467d, G5.e eVar) {
            eVar.a(f8980b, c1467d.b());
            eVar.a(f8981c, c1467d.a());
        }
    }

    /* renamed from: b3.a$e */
    private static final class e implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final e f8982a = new e();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f8983b = G5.c.d("clientMetrics");

        private e() {
        }

        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            android.support.v4.media.session.b.a(obj);
            b(null, (G5.e) obj2);
        }

        public void b(m mVar, G5.e eVar) {
            throw null;
        }
    }

    /* renamed from: b3.a$f */
    private static final class f implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final f f8984a = new f();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f8985b = G5.c.a("currentCacheSizeBytes").b(J5.a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final G5.c f8986c = G5.c.a("maxCacheSizeBytes").b(J5.a.b().c(2).a()).a();

        private f() {
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C1468e c1468e, G5.e eVar) {
            eVar.c(f8985b, c1468e.a());
            eVar.c(f8986c, c1468e.b());
        }
    }

    /* renamed from: b3.a$g */
    private static final class g implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final g f8987a = new g();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f8988b = G5.c.a("startMs").b(J5.a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final G5.c f8989c = G5.c.a("endMs").b(J5.a.b().c(2).a()).a();

        private g() {
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C1469f c1469f, G5.e eVar) {
            eVar.c(f8988b, c1469f.b());
            eVar.c(f8989c, c1469f.a());
        }
    }

    private C0556a() {
    }

    public void a(H5.b bVar) {
        bVar.a(m.class, e.f8982a);
        bVar.a(C1464a.class, C0145a.f8969a);
        bVar.a(C1469f.class, g.f8987a);
        bVar.a(C1467d.class, d.f8979a);
        bVar.a(C1466c.class, c.f8976a);
        bVar.a(C1465b.class, b.f8974a);
        bVar.a(C1468e.class, f.f8984a);
    }
}
