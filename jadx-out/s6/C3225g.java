package s6;

/* renamed from: s6.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class C3225g {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f30682a;

    /* renamed from: s6.g$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private java.util.List f30683a;

        public s6.C3225g b() {
            return new s6.C3225g(this);
        }

        public s6.C3225g.b c(java.util.List list) {
            this.f30683a = list;
            return this;
        }
    }

    /* renamed from: s6.g$c */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f30684a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f30685b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f30686c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f30687d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f30688e;

        /* renamed from: f, reason: collision with root package name */
        private final java.lang.String f30689f;

        /* renamed from: g, reason: collision with root package name */
        private final java.lang.String f30690g;

        /* renamed from: s6.g$c$a */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            private java.lang.String f30691a;

            /* renamed from: b, reason: collision with root package name */
            private java.lang.String f30692b;

            /* renamed from: c, reason: collision with root package name */
            private java.lang.String f30693c;

            /* renamed from: d, reason: collision with root package name */
            private java.lang.String f30694d;

            /* renamed from: e, reason: collision with root package name */
            private java.lang.String f30695e;

            /* renamed from: f, reason: collision with root package name */
            private java.lang.String f30696f;

            /* renamed from: g, reason: collision with root package name */
            private java.lang.String f30697g;

            public s6.C3225g.c.a h(java.lang.String str) {
                this.f30692b = str;
                return this;
            }

            public s6.C3225g.c i() {
                return new s6.C3225g.c(this);
            }

            public s6.C3225g.c.a j(java.lang.String str) {
                this.f30695e = str;
                return this;
            }

            public s6.C3225g.c.a k(java.lang.String str) {
                this.f30694d = str;
                return this;
            }

            public s6.C3225g.c.a l(java.lang.String str) {
                this.f30691a = str;
                return this;
            }

            public s6.C3225g.c.a m(java.lang.String str) {
                this.f30693c = str;
                return this;
            }

            public s6.C3225g.c.a n(java.lang.String str) {
                this.f30696f = str;
                return this;
            }

            public s6.C3225g.c.a o(java.lang.String str) {
                this.f30697g = str;
                return this;
            }
        }

        public java.lang.String a() {
            return this.f30688e;
        }

        public java.lang.String b() {
            return this.f30687d;
        }

        public java.lang.String c() {
            return this.f30689f;
        }

        public java.lang.String d() {
            return this.f30690g;
        }

        public java.lang.String toString() {
            return "JWK{keyType='" + this.f30684a + "', algorithm='" + this.f30685b + "', use='" + this.f30686c + "', keyId='" + this.f30687d + "', curve='" + this.f30688e + "', x='" + this.f30689f + "', y='" + this.f30690g + "'}";
        }

        private c(s6.C3225g.c.a aVar) {
            this.f30684a = aVar.f30691a;
            this.f30685b = aVar.f30692b;
            this.f30686c = aVar.f30693c;
            this.f30687d = aVar.f30694d;
            this.f30688e = aVar.f30695e;
            this.f30689f = aVar.f30696f;
            this.f30690g = aVar.f30697g;
        }
    }

    public s6.C3225g.c a(java.lang.String str) {
        for (s6.C3225g.c cVar : this.f30682a) {
            if (android.text.TextUtils.equals(cVar.b(), str)) {
                return cVar;
            }
        }
        return null;
    }

    public java.lang.String toString() {
        return "JWKSet{keys=" + this.f30682a + '}';
    }

    private C3225g(s6.C3225g.b bVar) {
        this.f30682a = bVar.f30683a;
    }
}
