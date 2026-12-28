package R1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public static final B f2206a = new B("REQUESTS", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final B f2207b = new B("INCLUDE_ACCESS_TOKENS", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final B f2208c = new B("INCLUDE_RAW_RESPONSES", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final B f2209d = new B("CACHE", 3);

    /* renamed from: e, reason: collision with root package name */
    public static final B f2210e = new B("APP_EVENTS", 4);

    /* renamed from: f, reason: collision with root package name */
    public static final B f2211f = new B("DEVELOPER_ERRORS", 5);

    /* renamed from: g, reason: collision with root package name */
    public static final B f2212g = new B("GRAPH_API_DEBUG_WARNING", 6);

    /* renamed from: h, reason: collision with root package name */
    public static final B f2213h = new B("GRAPH_API_DEBUG_INFO", 7);

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ B[] f2214i;

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2215j;

    static {
        B[] a5 = a();
        f2214i = a5;
        f2215j = y7.b.a(a5);
    }

    private B(String str, int i5) {
    }

    private static final /* synthetic */ B[] a() {
        return new B[]{f2206a, f2207b, f2208c, f2209d, f2210e, f2211f, f2212g, f2213h};
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f2214i.clone();
    }
}
