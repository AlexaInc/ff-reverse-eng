package R1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public static final R1.B f3730a = new R1.B("REQUESTS", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final R1.B f3731b = new R1.B("INCLUDE_ACCESS_TOKENS", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final R1.B f3732c = new R1.B("INCLUDE_RAW_RESPONSES", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final R1.B f3733d = new R1.B("CACHE", 3);

    /* renamed from: e, reason: collision with root package name */
    public static final R1.B f3734e = new R1.B("APP_EVENTS", 4);

    /* renamed from: f, reason: collision with root package name */
    public static final R1.B f3735f = new R1.B("DEVELOPER_ERRORS", 5);

    /* renamed from: g, reason: collision with root package name */
    public static final R1.B f3736g = new R1.B("GRAPH_API_DEBUG_WARNING", 6);

    /* renamed from: h, reason: collision with root package name */
    public static final R1.B f3737h = new R1.B("GRAPH_API_DEBUG_INFO", 7);

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ R1.B[] f3738i;

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f3739j;

    static {
        R1.B[] a9 = a();
        f3738i = a9;
        f3739j = y7.AbstractC3489b.a(a9);
    }

    private B(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ R1.B[] a() {
        return new R1.B[]{f3730a, f3731b, f3732c, f3733d, f3734e, f3735f, f3736g, f3737h};
    }

    public static R1.B valueOf(java.lang.String str) {
        return (R1.B) java.lang.Enum.valueOf(R1.B.class, str);
    }

    public static R1.B[] values() {
        return (R1.B[]) f3738i.clone();
    }
}
