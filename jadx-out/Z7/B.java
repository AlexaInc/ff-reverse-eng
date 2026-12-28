package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    private final Z7.v f6031a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f6032b;

    /* renamed from: c, reason: collision with root package name */
    private final Z7.u f6033c;

    /* renamed from: d, reason: collision with root package name */
    private final Z7.C f6034d;

    /* renamed from: e, reason: collision with root package name */
    private final java.util.Map f6035e;

    /* renamed from: f, reason: collision with root package name */
    private Z7.C0741d f6036f;

    public B(Z7.v url, java.lang.String method, Z7.u headers, Z7.C c9, java.util.Map tags) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tags, "tags");
        this.f6031a = url;
        this.f6032b = method;
        this.f6033c = headers;
        this.f6034d = c9;
        this.f6035e = tags;
    }

    public final Z7.C a() {
        return this.f6034d;
    }

    public final Z7.C0741d b() {
        Z7.C0741d c0741d = this.f6036f;
        if (c0741d != null) {
            return c0741d;
        }
        Z7.C0741d b9 = Z7.C0741d.f6145n.b(this.f6033c);
        this.f6036f = b9;
        return b9;
    }

    public final java.util.Map c() {
        return this.f6035e;
    }

    public final java.lang.String d(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return this.f6033c.b(name);
    }

    public final Z7.u e() {
        return this.f6033c;
    }

    public final java.util.List f(java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return this.f6033c.h(name);
    }

    public final boolean g() {
        return this.f6031a.j();
    }

    public final java.lang.String h() {
        return this.f6032b;
    }

    public final Z7.B.a i() {
        return new Z7.B.a(this);
    }

    public final java.lang.Object j(java.lang.Class type) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
        return type.cast(this.f6035e.get(type));
    }

    public final Z7.v k() {
        return this.f6031a;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f6032b);
        sb.append(", url=");
        sb.append(this.f6031a);
        if (this.f6033c.size() != 0) {
            sb.append(", headers=[");
            int i9 = 0;
            for (java.lang.Object obj : this.f6033c) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    kotlin.collections.CollectionsKt.u();
                }
                kotlin.Pair pair = (kotlin.Pair) obj;
                java.lang.String str = (java.lang.String) pair.a();
                java.lang.String str2 = (java.lang.String) pair.b();
                if (i9 > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i9 = i10;
            }
            sb.append(']');
        }
        if (!this.f6035e.isEmpty()) {
            sb.append(", tags=");
            sb.append(this.f6035e);
        }
        sb.append('}');
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private Z7.v f6037a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f6038b;

        /* renamed from: c, reason: collision with root package name */
        private Z7.u.a f6039c;

        /* renamed from: d, reason: collision with root package name */
        private Z7.C f6040d;

        /* renamed from: e, reason: collision with root package name */
        private java.util.Map f6041e;

        public a() {
            this.f6041e = new java.util.LinkedHashMap();
            this.f6038b = "GET";
            this.f6039c = new Z7.u.a();
        }

        public Z7.B.a a(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            this.f6039c.a(name, value);
            return this;
        }

        public Z7.B b() {
            Z7.v vVar = this.f6037a;
            if (vVar != null) {
                return new Z7.B(vVar, this.f6038b, this.f6039c.f(), this.f6040d, a8.d.U(this.f6041e));
            }
            throw new java.lang.IllegalStateException("url == null");
        }

        public Z7.B.a c(Z7.C0741d cacheControl) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
            java.lang.String c0741d = cacheControl.toString();
            return c0741d.length() == 0 ? i("Cache-Control") : e("Cache-Control", c0741d);
        }

        public Z7.B.a d() {
            return g("GET", null);
        }

        public Z7.B.a e(java.lang.String name, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            this.f6039c.j(name, value);
            return this;
        }

        public Z7.B.a f(Z7.u headers) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
            this.f6039c = headers.e();
            return this;
        }

        public Z7.B.a g(java.lang.String method, Z7.C c9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
            if (method.length() <= 0) {
                throw new java.lang.IllegalArgumentException("method.isEmpty() == true");
            }
            if (c9 == null) {
                if (f8.C1963f.e(method)) {
                    throw new java.lang.IllegalArgumentException(("method " + method + " must have a request body.").toString());
                }
            } else if (!f8.C1963f.b(method)) {
                throw new java.lang.IllegalArgumentException(("method " + method + " must not have a request body.").toString());
            }
            this.f6038b = method;
            this.f6040d = c9;
            return this;
        }

        public Z7.B.a h(Z7.C body) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return g("POST", body);
        }

        public Z7.B.a i(java.lang.String name) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            this.f6039c.i(name);
            return this;
        }

        public Z7.B.a j(java.lang.Class type, java.lang.Object obj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
            if (obj == null) {
                this.f6041e.remove(type);
                return this;
            }
            if (this.f6041e.isEmpty()) {
                this.f6041e = new java.util.LinkedHashMap();
            }
            java.util.Map map = this.f6041e;
            java.lang.Object cast = type.cast(obj);
            kotlin.jvm.internal.Intrinsics.c(cast);
            map.put(type, cast);
            return this;
        }

        public Z7.B.a k(Z7.v url) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            this.f6037a = url;
            return this;
        }

        public Z7.B.a l(java.lang.String url) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            if (kotlin.text.StringsKt.H(url, "ws:", true)) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder();
                sb.append("http:");
                java.lang.String substring = url.substring(3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                sb.append(substring);
                url = sb.toString();
            } else if (kotlin.text.StringsKt.H(url, "wss:", true)) {
                java.lang.StringBuilder sb2 = new java.lang.StringBuilder();
                sb2.append("https:");
                java.lang.String substring2 = url.substring(4);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                sb2.append(substring2);
                url = sb2.toString();
            }
            return k(Z7.v.f6366k.d(url));
        }

        public a(Z7.B request) {
            java.util.Map v9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            this.f6041e = new java.util.LinkedHashMap();
            this.f6037a = request.k();
            this.f6038b = request.h();
            this.f6040d = request.a();
            if (request.c().isEmpty()) {
                v9 = new java.util.LinkedHashMap();
            } else {
                v9 = kotlin.collections.F.v(request.c());
            }
            this.f6041e = v9;
            this.f6039c = request.e().e();
        }
    }
}
