package com.google.firebase.messaging;

/* renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1861a implements H5.a {

    /* renamed from: a, reason: collision with root package name */
    public static final H5.a f22367a = new com.google.firebase.messaging.C1861a();

    /* renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0275a implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final com.google.firebase.messaging.C1861a.C0275a f22368a = new com.google.firebase.messaging.C1861a.C0275a();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f22369b = G5.c.a("projectNumber").b(J5.a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final G5.c f22370c = G5.c.a("messageId").b(J5.a.b().c(2).a()).a();

        /* renamed from: d, reason: collision with root package name */
        private static final G5.c f22371d = G5.c.a("instanceId").b(J5.a.b().c(3).a()).a();

        /* renamed from: e, reason: collision with root package name */
        private static final G5.c f22372e = G5.c.a("messageType").b(J5.a.b().c(4).a()).a();

        /* renamed from: f, reason: collision with root package name */
        private static final G5.c f22373f = G5.c.a("sdkPlatform").b(J5.a.b().c(5).a()).a();

        /* renamed from: g, reason: collision with root package name */
        private static final G5.c f22374g = G5.c.a("packageName").b(J5.a.b().c(6).a()).a();

        /* renamed from: h, reason: collision with root package name */
        private static final G5.c f22375h = G5.c.a("collapseKey").b(J5.a.b().c(7).a()).a();

        /* renamed from: i, reason: collision with root package name */
        private static final G5.c f22376i = G5.c.a("priority").b(J5.a.b().c(8).a()).a();

        /* renamed from: j, reason: collision with root package name */
        private static final G5.c f22377j = G5.c.a("ttl").b(J5.a.b().c(9).a()).a();

        /* renamed from: k, reason: collision with root package name */
        private static final G5.c f22378k = G5.c.a("topic").b(J5.a.b().c(10).a()).a();

        /* renamed from: l, reason: collision with root package name */
        private static final G5.c f22379l = G5.c.a("bulkId").b(J5.a.b().c(11).a()).a();

        /* renamed from: m, reason: collision with root package name */
        private static final G5.c f22380m = G5.c.a("event").b(J5.a.b().c(12).a()).a();

        /* renamed from: n, reason: collision with root package name */
        private static final G5.c f22381n = G5.c.a("analyticsLabel").b(J5.a.b().c(13).a()).a();

        /* renamed from: o, reason: collision with root package name */
        private static final G5.c f22382o = G5.c.a("campaignId").b(J5.a.b().c(14).a()).a();

        /* renamed from: p, reason: collision with root package name */
        private static final G5.c f22383p = G5.c.a("composerLabel").b(J5.a.b().c(15).a()).a();

        private C0275a() {
        }

        @Override // G5.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Q5.a aVar, G5.e eVar) {
            eVar.c(f22369b, aVar.l());
            eVar.a(f22370c, aVar.h());
            eVar.a(f22371d, aVar.g());
            eVar.a(f22372e, aVar.i());
            eVar.a(f22373f, aVar.m());
            eVar.a(f22374g, aVar.j());
            eVar.a(f22375h, aVar.d());
            eVar.d(f22376i, aVar.k());
            eVar.d(f22377j, aVar.o());
            eVar.a(f22378k, aVar.n());
            eVar.c(f22379l, aVar.b());
            eVar.a(f22380m, aVar.f());
            eVar.a(f22381n, aVar.a());
            eVar.c(f22382o, aVar.c());
            eVar.a(f22383p, aVar.e());
        }
    }

    /* renamed from: com.google.firebase.messaging.a$b */
    private static final class b implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final com.google.firebase.messaging.C1861a.b f22384a = new com.google.firebase.messaging.C1861a.b();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f22385b = G5.c.a("messagingClientEvent").b(J5.a.b().c(1).a()).a();

        private b() {
        }

        @Override // G5.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Q5.b bVar, G5.e eVar) {
            eVar.a(f22385b, bVar.a());
        }
    }

    /* renamed from: com.google.firebase.messaging.a$c */
    private static final class c implements G5.d {

        /* renamed from: a, reason: collision with root package name */
        static final com.google.firebase.messaging.C1861a.c f22386a = new com.google.firebase.messaging.C1861a.c();

        /* renamed from: b, reason: collision with root package name */
        private static final G5.c f22387b = G5.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // G5.d
        public /* bridge */ /* synthetic */ void a(java.lang.Object obj, java.lang.Object obj2) {
            android.support.v4.media.session.b.a(obj);
            b(null, (G5.e) obj2);
        }

        public void b(com.google.firebase.messaging.O o9, G5.e eVar) {
            throw null;
        }
    }

    private C1861a() {
    }

    @Override // H5.a
    public void a(H5.b bVar) {
        bVar.a(com.google.firebase.messaging.O.class, com.google.firebase.messaging.C1861a.c.f22386a);
        bVar.a(Q5.b.class, com.google.firebase.messaging.C1861a.b.f22384a);
        bVar.a(Q5.a.class, com.google.firebase.messaging.C1861a.C0275a.f22368a);
    }
}
