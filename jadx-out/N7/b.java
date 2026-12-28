package N7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final N7.b f2907b = new N7.b("NANOSECONDS", 0, java.util.concurrent.TimeUnit.NANOSECONDS);

    /* renamed from: c, reason: collision with root package name */
    public static final N7.b f2908c = new N7.b("MICROSECONDS", 1, java.util.concurrent.TimeUnit.MICROSECONDS);

    /* renamed from: d, reason: collision with root package name */
    public static final N7.b f2909d = new N7.b("MILLISECONDS", 2, java.util.concurrent.TimeUnit.MILLISECONDS);

    /* renamed from: e, reason: collision with root package name */
    public static final N7.b f2910e = new N7.b("SECONDS", 3, java.util.concurrent.TimeUnit.SECONDS);

    /* renamed from: f, reason: collision with root package name */
    public static final N7.b f2911f = new N7.b("MINUTES", 4, java.util.concurrent.TimeUnit.MINUTES);

    /* renamed from: g, reason: collision with root package name */
    public static final N7.b f2912g = new N7.b("HOURS", 5, java.util.concurrent.TimeUnit.HOURS);

    /* renamed from: h, reason: collision with root package name */
    public static final N7.b f2913h = new N7.b("DAYS", 6, java.util.concurrent.TimeUnit.DAYS);

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ N7.b[] f2914i;

    /* renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f2915j;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.TimeUnit f2916a;

    static {
        N7.b[] a9 = a();
        f2914i = a9;
        f2915j = y7.AbstractC3489b.a(a9);
    }

    private b(java.lang.String str, int i9, java.util.concurrent.TimeUnit timeUnit) {
        this.f2916a = timeUnit;
    }

    private static final /* synthetic */ N7.b[] a() {
        return new N7.b[]{f2907b, f2908c, f2909d, f2910e, f2911f, f2912g, f2913h};
    }

    public static N7.b valueOf(java.lang.String str) {
        return (N7.b) java.lang.Enum.valueOf(N7.b.class, str);
    }

    public static N7.b[] values() {
        return (N7.b[]) f2914i.clone();
    }

    public final java.util.concurrent.TimeUnit b() {
        return this.f2916a;
    }
}
