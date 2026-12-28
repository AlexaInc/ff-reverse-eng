package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.AbstractC0252a f15813a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.g f15814b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15815c;

    /* renamed from: com.google.android.gms.common.api.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0252a extends com.google.android.gms.common.api.a.e {
        public com.google.android.gms.common.api.a.f a(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, java.lang.Object obj, com.google.android.gms.common.api.c.a aVar, com.google.android.gms.common.api.c.b bVar) {
            return b(context, looper, c3512d, obj, aVar, bVar);
        }

        public com.google.android.gms.common.api.a.f b(android.content.Context context, android.os.Looper looper, z3.C3512d c3512d, java.lang.Object obj, x3.InterfaceC3422e interfaceC3422e, x3.InterfaceC3427j interfaceC3427j) {
            throw new java.lang.UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public interface b {
    }

    public static class c {
    }

    public interface d {

        /* renamed from: q, reason: collision with root package name */
        public static final com.google.android.gms.common.api.a.d.b f15816q = new com.google.android.gms.common.api.a.d.b(null);

        /* renamed from: com.google.android.gms.common.api.a$d$a, reason: collision with other inner class name */
        public interface InterfaceC0253a extends com.google.android.gms.common.api.a.d {
            com.google.android.gms.auth.api.signin.GoogleSignInAccount V0();
        }

        public static final class b implements com.google.android.gms.common.api.a.d {
            /* synthetic */ b(w3.k kVar) {
            }
        }
    }

    public static abstract class e {
    }

    public interface f extends com.google.android.gms.common.api.a.b {
        java.util.Set a();

        void b(com.google.android.gms.common.internal.InterfaceC1179e interfaceC1179e, java.util.Set set);

        void c(java.lang.String str);

        boolean d();

        java.lang.String e();

        void f(com.google.android.gms.common.internal.AbstractC1176b.c cVar);

        void g();

        void h(com.google.android.gms.common.internal.AbstractC1176b.e eVar);

        boolean i();

        boolean j();

        int k();

        com.google.android.gms.common.Feature[] l();

        java.lang.String m();

        boolean n();
    }

    public static final class g extends com.google.android.gms.common.api.a.c {
    }

    public a(java.lang.String str, com.google.android.gms.common.api.a.AbstractC0252a abstractC0252a, com.google.android.gms.common.api.a.g gVar) {
        z3.AbstractC3519k.m(abstractC0252a, "Cannot construct an Api with a null ClientBuilder");
        z3.AbstractC3519k.m(gVar, "Cannot construct an Api with a null ClientKey");
        this.f15815c = str;
        this.f15813a = abstractC0252a;
        this.f15814b = gVar;
    }

    public final com.google.android.gms.common.api.a.AbstractC0252a a() {
        return this.f15813a;
    }

    public final com.google.android.gms.common.api.a.c b() {
        return this.f15814b;
    }

    public final java.lang.String c() {
        return this.f15815c;
    }
}
