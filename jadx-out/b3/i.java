package b3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class i {

    public static abstract class a {
        public final b3.i.a a(java.lang.String str, int i9) {
            e().put(str, java.lang.String.valueOf(i9));
            return this;
        }

        public final b3.i.a b(java.lang.String str, long j9) {
            e().put(str, java.lang.String.valueOf(j9));
            return this;
        }

        public final b3.i.a c(java.lang.String str, java.lang.String str2) {
            e().put(str, str2);
            return this;
        }

        public abstract b3.i d();

        protected abstract java.util.Map e();

        protected abstract b3.i.a f(java.util.Map map);

        public abstract b3.i.a g(java.lang.Integer num);

        public abstract b3.i.a h(b3.h hVar);

        public abstract b3.i.a i(long j9);

        public abstract b3.i.a j(byte[] bArr);

        public abstract b3.i.a k(byte[] bArr);

        public abstract b3.i.a l(java.lang.Integer num);

        public abstract b3.i.a m(java.lang.String str);

        public abstract b3.i.a n(java.lang.String str);

        public abstract b3.i.a o(long j9);
    }

    public static b3.i.a a() {
        return new b3.C0895b.C0210b().f(new java.util.HashMap());
    }

    public final java.lang.String b(java.lang.String str) {
        java.lang.String str2 = (java.lang.String) c().get(str);
        return str2 == null ? "" : str2;
    }

    protected abstract java.util.Map c();

    public abstract java.lang.Integer d();

    public abstract b3.h e();

    public abstract long f();

    public abstract byte[] g();

    public abstract byte[] h();

    public final int i(java.lang.String str) {
        java.lang.String str2 = (java.lang.String) c().get(str);
        if (str2 == null) {
            return 0;
        }
        return java.lang.Integer.valueOf(str2).intValue();
    }

    public final long j(java.lang.String str) {
        java.lang.String str2 = (java.lang.String) c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return java.lang.Long.valueOf(str2).longValue();
    }

    public final java.util.Map k() {
        return j$.util.DesugarCollections.unmodifiableMap(c());
    }

    public abstract java.lang.Integer l();

    public abstract java.lang.String m();

    public abstract java.lang.String n();

    public abstract long o();

    public b3.i.a p() {
        return new b3.C0895b.C0210b().n(n()).g(d()).l(l()).m(m()).j(g()).k(h()).h(e()).i(f()).o(o()).f(new java.util.HashMap(c()));
    }
}
