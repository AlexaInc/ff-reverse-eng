package O6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b extends M6.a implements H6.o {

    /* renamed from: j, reason: collision with root package name */
    public static final O6.b.a f3059j = new O6.b.a(null);

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f3060a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f3061b;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f3062c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f3063d;

    /* renamed from: e, reason: collision with root package name */
    private volatile H6.l.n f3064e;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f3065f;

    /* renamed from: g, reason: collision with root package name */
    private volatile boolean f3066g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f3067h;

    /* renamed from: i, reason: collision with root package name */
    private final java.util.LinkedHashMap f3068i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(java.lang.String method, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        this.f3060a = method;
        this.f3061b = str;
        this.f3064e = H6.l.n.METHOD;
        this.f3068i = new java.util.LinkedHashMap();
    }

    protected H6.x.a b(H6.l config) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        return new H6.x.a();
    }

    @Override // M6.a
    protected java.lang.Object onExecute(H6.p manager) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manager, "manager");
        H6.l h9 = manager.h();
        java.lang.String str = this.f3061b;
        if (str == null) {
            str = h9.u();
        }
        this.f3068i.put("lang", h9.k());
        this.f3068i.put("device_id", h9.h().getValue());
        java.lang.String str2 = (java.lang.String) h9.i().getValue();
        if (str2 != null) {
            this.f3068i.put("external_device_id", str2);
        }
        this.f3068i.put("v", str);
        return manager.f(b(h9).d(this.f3068i).v(this.f3060a).x(this.f3064e).z(str).w(this.f3063d).a(this.f3062c).y(this.f3065f).g(this.f3066g).f(this.f3067h).e(), this);
    }

    public /* synthetic */ b(java.lang.String str, java.lang.String str2, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i9 & 2) != 0 ? null : str2);
    }
}
