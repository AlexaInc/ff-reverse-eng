package s7;

/* renamed from: s7.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C3243p implements java.io.Serializable {

    /* renamed from: b, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final s7.C3243p.a f30730b = new s7.C3243p.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f30731a;

    /* renamed from: s7.p$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: s7.p$b */
    public static final class b implements java.io.Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final java.lang.Throwable f30732a;

        public b(java.lang.Throwable exception) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(exception, "exception");
            this.f30732a = exception;
        }

        public boolean equals(java.lang.Object obj) {
            return (obj instanceof s7.C3243p.b) && kotlin.jvm.internal.Intrinsics.a(this.f30732a, ((s7.C3243p.b) obj).f30732a);
        }

        public int hashCode() {
            return this.f30732a.hashCode();
        }

        public java.lang.String toString() {
            return "Failure(" + this.f30732a + ')';
        }
    }

    private /* synthetic */ C3243p(java.lang.Object obj) {
        this.f30731a = obj;
    }

    public static final /* synthetic */ s7.C3243p a(java.lang.Object obj) {
        return new s7.C3243p(obj);
    }

    public static boolean c(java.lang.Object obj, java.lang.Object obj2) {
        return (obj2 instanceof s7.C3243p) && kotlin.jvm.internal.Intrinsics.a(obj, ((s7.C3243p) obj2).i());
    }

    public static final java.lang.Throwable d(java.lang.Object obj) {
        if (obj instanceof s7.C3243p.b) {
            return ((s7.C3243p.b) obj).f30732a;
        }
        return null;
    }

    public static int e(java.lang.Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean f(java.lang.Object obj) {
        return obj instanceof s7.C3243p.b;
    }

    public static final boolean g(java.lang.Object obj) {
        return !(obj instanceof s7.C3243p.b);
    }

    public static java.lang.String h(java.lang.Object obj) {
        if (obj instanceof s7.C3243p.b) {
            return ((s7.C3243p.b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(java.lang.Object obj) {
        return c(this.f30731a, obj);
    }

    public int hashCode() {
        return e(this.f30731a);
    }

    public final /* synthetic */ java.lang.Object i() {
        return this.f30731a;
    }

    public java.lang.String toString() {
        return h(this.f30731a);
    }

    public static java.lang.Object b(java.lang.Object obj) {
        return obj;
    }
}
