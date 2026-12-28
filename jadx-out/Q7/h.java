package Q7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final Q7.h.b f3657b = new Q7.h.b(null);

    /* renamed from: c, reason: collision with root package name */
    private static final Q7.h.c f3658c = new Q7.h.c();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f3659a;

    public static final class a extends Q7.h.c {

        /* renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f3660a;

        public a(java.lang.Throwable th) {
            this.f3660a = th;
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof Q7.h.a) && kotlin.jvm.internal.Intrinsics.a(this.f3660a, ((Q7.h.a) obj).f3660a);
        }

        public int hashCode() {
            java.lang.Throwable th = this.f3660a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // Q7.h.c
        public java.lang.String toString() {
            return "Closed(" + this.f3660a + ')';
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final java.lang.Object a(java.lang.Throwable th) {
            return Q7.h.c(new Q7.h.a(th));
        }

        public final java.lang.Object b() {
            return Q7.h.c(Q7.h.f3658c);
        }

        public final java.lang.Object c(java.lang.Object obj) {
            return Q7.h.c(obj);
        }

        private b() {
        }
    }

    public static class c {
        public java.lang.String toString() {
            return "Failed";
        }
    }

    private /* synthetic */ h(java.lang.Object obj) {
        this.f3659a = obj;
    }

    public static final /* synthetic */ Q7.h b(java.lang.Object obj) {
        return new Q7.h(obj);
    }

    public static boolean d(java.lang.Object obj, java.lang.Object obj2) {
        return (obj2 instanceof Q7.h) && kotlin.jvm.internal.Intrinsics.a(obj, ((Q7.h) obj2).k());
    }

    public static final java.lang.Throwable e(java.lang.Object obj) {
        Q7.h.a aVar = obj instanceof Q7.h.a ? (Q7.h.a) obj : null;
        if (aVar != null) {
            return aVar.f3660a;
        }
        return null;
    }

    public static final java.lang.Object f(java.lang.Object obj) {
        if (obj instanceof Q7.h.c) {
            return null;
        }
        return obj;
    }

    public static int g(java.lang.Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean h(java.lang.Object obj) {
        return obj instanceof Q7.h.a;
    }

    public static final boolean i(java.lang.Object obj) {
        return !(obj instanceof Q7.h.c);
    }

    public static java.lang.String j(java.lang.Object obj) {
        if (obj instanceof Q7.h.a) {
            return ((Q7.h.a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(java.lang.Object obj) {
        return d(this.f3659a, obj);
    }

    public int hashCode() {
        return g(this.f3659a);
    }

    public final /* synthetic */ java.lang.Object k() {
        return this.f3659a;
    }

    public java.lang.String toString() {
        return j(this.f3659a);
    }

    public static java.lang.Object c(java.lang.Object obj) {
        return obj;
    }
}
