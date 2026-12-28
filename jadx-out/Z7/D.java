package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class D implements java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final Z7.B f6051a;

    /* renamed from: b, reason: collision with root package name */
    private final Z7.A f6052b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f6053c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6054d;

    /* renamed from: e, reason: collision with root package name */
    private final Z7.t f6055e;

    /* renamed from: f, reason: collision with root package name */
    private final Z7.u f6056f;

    /* renamed from: g, reason: collision with root package name */
    private final Z7.E f6057g;

    /* renamed from: h, reason: collision with root package name */
    private final Z7.D f6058h;

    /* renamed from: i, reason: collision with root package name */
    private final Z7.D f6059i;

    /* renamed from: j, reason: collision with root package name */
    private final Z7.D f6060j;

    /* renamed from: k, reason: collision with root package name */
    private final long f6061k;

    /* renamed from: l, reason: collision with root package name */
    private final long f6062l;

    /* renamed from: v, reason: collision with root package name */
    private final e8.C1939c f6063v;

    /* renamed from: w, reason: collision with root package name */
    private Z7.C0741d f6064w;

    public D(Z7.B request, Z7.A protocol, java.lang.String message, int i9, Z7.t tVar, Z7.u headers, Z7.E e9, Z7.D d9, Z7.D d10, Z7.D d11, long j9, long j10, e8.C1939c c1939c) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocol, "protocol");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
        this.f6051a = request;
        this.f6052b = protocol;
        this.f6053c = message;
        this.f6054d = i9;
        this.f6055e = tVar;
        this.f6056f = headers;
        this.f6057g = e9;
        this.f6058h = d9;
        this.f6059i = d10;
        this.f6060j = d11;
        this.f6061k = j9;
        this.f6062l = j10;
        this.f6063v = c1939c;
    }

    public static /* synthetic */ java.lang.String j(Z7.D d9, java.lang.String str, java.lang.String str2, int i9, java.lang.Object obj) {
        if ((i9 & 2) != 0) {
            str2 = null;
        }
        return d9.i(str, str2);
    }

    public final Z7.E a() {
        return this.f6057g;
    }

    public final Z7.C0741d b() {
        Z7.C0741d c0741d = this.f6064w;
        if (c0741d != null) {
            return c0741d;
        }
        Z7.C0741d b9 = Z7.C0741d.f6145n.b(this.f6056f);
        this.f6064w = b9;
        return b9;
    }

    public final Z7.D c() {
        return this.f6059i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Z7.E e9 = this.f6057g;
        if (e9 == null) {
            throw new java.lang.IllegalStateException("response is not eligible for a body and must not be closed");
        }
        e9.close();
    }

    public final java.util.List d() {
        java.lang.String str;
        Z7.u uVar = this.f6056f;
        int i9 = this.f6054d;
        if (i9 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i9 != 407) {
                return kotlin.collections.CollectionsKt.k();
            }
            str = "Proxy-Authenticate";
        }
        return f8.AbstractC1962e.a(uVar, str);
    }

    public final int e() {
        return this.f6054d;
    }

    public final e8.C1939c f() {
        return this.f6063v;
    }

    public final Z7.t g() {
        return this.f6055e;
    }

    public final java.lang.String h(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return j(this, name, null, 2, null);
    }

    public final java.lang.String i(java.lang.String name, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        java.lang.String b9 = this.f6056f.b(name);
        return b9 == null ? str : b9;
    }

    public final Z7.u k() {
        return this.f6056f;
    }

    public final java.util.List l(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return this.f6056f.h(name);
    }

    public final boolean m() {
        int i9 = this.f6054d;
        return 200 <= i9 && i9 < 300;
    }

    public final java.lang.String n() {
        return this.f6053c;
    }

    public final Z7.D o() {
        return this.f6058h;
    }

    public final Z7.D.a r() {
        return new Z7.D.a(this);
    }

    public final Z7.D s() {
        return this.f6060j;
    }

    public final Z7.A t() {
        return this.f6052b;
    }

    public java.lang.String toString() {
        return "Response{protocol=" + this.f6052b + ", code=" + this.f6054d + ", message=" + this.f6053c + ", url=" + this.f6051a.k() + '}';
    }

    public final long u() {
        return this.f6062l;
    }

    public final Z7.B x() {
        return this.f6051a;
    }

    public final long z() {
        return this.f6061k;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Z7.B f6065a;

        /* renamed from: b, reason: collision with root package name */
        private Z7.A f6066b;

        /* renamed from: c, reason: collision with root package name */
        private int f6067c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f6068d;

        /* renamed from: e, reason: collision with root package name */
        private Z7.t f6069e;

        /* renamed from: f, reason: collision with root package name */
        private Z7.u.a f6070f;

        /* renamed from: g, reason: collision with root package name */
        private Z7.E f6071g;

        /* renamed from: h, reason: collision with root package name */
        private Z7.D f6072h;

        /* renamed from: i, reason: collision with root package name */
        private Z7.D f6073i;

        /* renamed from: j, reason: collision with root package name */
        private Z7.D f6074j;

        /* renamed from: k, reason: collision with root package name */
        private long f6075k;

        /* renamed from: l, reason: collision with root package name */
        private long f6076l;

        /* renamed from: m, reason: collision with root package name */
        private e8.C1939c f6077m;

        public a() {
            this.f6067c = -1;
            this.f6070f = new Z7.u.a();
        }

        private final void e(Z7.D d9) {
            if (d9 != null && d9.a() != null) {
                throw new java.lang.IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void f(java.lang.String str, Z7.D d9) {
            if (d9 != null) {
                if (d9.a() != null) {
                    throw new java.lang.IllegalArgumentException((str + ".body != null").toString());
                }
                if (d9.o() != null) {
                    throw new java.lang.IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (d9.c() != null) {
                    throw new java.lang.IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (d9.s() == null) {
                    return;
                }
                throw new java.lang.IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        public Z7.D.a a(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            this.f6070f.a(name, value);
            return this;
        }

        public Z7.D.a b(Z7.E e9) {
            this.f6071g = e9;
            return this;
        }

        public Z7.D c() {
            int i9 = this.f6067c;
            if (i9 < 0) {
                throw new java.lang.IllegalStateException(("code < 0: " + this.f6067c).toString());
            }
            Z7.B b9 = this.f6065a;
            if (b9 == null) {
                throw new java.lang.IllegalStateException("request == null");
            }
            Z7.A a9 = this.f6066b;
            if (a9 == null) {
                throw new java.lang.IllegalStateException("protocol == null");
            }
            java.lang.String str = this.f6068d;
            if (str != null) {
                return new Z7.D(b9, a9, str, i9, this.f6069e, this.f6070f.f(), this.f6071g, this.f6072h, this.f6073i, this.f6074j, this.f6075k, this.f6076l, this.f6077m);
            }
            throw new java.lang.IllegalStateException("message == null");
        }

        public Z7.D.a d(Z7.D d9) {
            f("cacheResponse", d9);
            this.f6073i = d9;
            return this;
        }

        public Z7.D.a g(int i9) {
            this.f6067c = i9;
            return this;
        }

        public final int h() {
            return this.f6067c;
        }

        public Z7.D.a i(Z7.t tVar) {
            this.f6069e = tVar;
            return this;
        }

        public Z7.D.a j(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            this.f6070f.j(name, value);
            return this;
        }

        public Z7.D.a k(Z7.u headers) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
            this.f6070f = headers.e();
            return this;
        }

        public final void l(e8.C1939c deferredTrailers) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deferredTrailers, "deferredTrailers");
            this.f6077m = deferredTrailers;
        }

        public Z7.D.a m(java.lang.String message) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            this.f6068d = message;
            return this;
        }

        public Z7.D.a n(Z7.D d9) {
            f("networkResponse", d9);
            this.f6072h = d9;
            return this;
        }

        public Z7.D.a o(Z7.D d9) {
            e(d9);
            this.f6074j = d9;
            return this;
        }

        public Z7.D.a p(Z7.A protocol) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocol, "protocol");
            this.f6066b = protocol;
            return this;
        }

        public Z7.D.a q(long j9) {
            this.f6076l = j9;
            return this;
        }

        public Z7.D.a r(Z7.B request) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            this.f6065a = request;
            return this;
        }

        public Z7.D.a s(long j9) {
            this.f6075k = j9;
            return this;
        }

        public a(Z7.D response) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(response, "response");
            this.f6067c = -1;
            this.f6065a = response.x();
            this.f6066b = response.t();
            this.f6067c = response.e();
            this.f6068d = response.n();
            this.f6069e = response.g();
            this.f6070f = response.k().e();
            this.f6071g = response.a();
            this.f6072h = response.o();
            this.f6073i = response.c();
            this.f6074j = response.s();
            this.f6075k = response.z();
            this.f6076l = response.u();
            this.f6077m = response.f();
        }
    }
}
