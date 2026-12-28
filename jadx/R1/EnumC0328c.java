package R1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: R1.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC0328c {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0328c f2230b = new EnumC0328c("NONE", 0, false);

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0328c f2231c = new EnumC0328c("FACEBOOK_APPLICATION_WEB", 1, true);

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0328c f2232d = new EnumC0328c("FACEBOOK_APPLICATION_NATIVE", 2, true);

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC0328c f2233e = new EnumC0328c("FACEBOOK_APPLICATION_SERVICE", 3, true);

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC0328c f2234f = new EnumC0328c("WEB_VIEW", 4, true);

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC0328c f2235g = new EnumC0328c("CHROME_CUSTOM_TAB", 5, true);

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC0328c f2236h = new EnumC0328c("TEST_USER", 6, true);

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC0328c f2237i = new EnumC0328c("CLIENT_TOKEN", 7, true);

    /* renamed from: j, reason: collision with root package name */
    public static final EnumC0328c f2238j = new EnumC0328c("DEVICE_AUTH", 8, true);

    /* renamed from: k, reason: collision with root package name */
    public static final EnumC0328c f2239k = new EnumC0328c("INSTAGRAM_APPLICATION_WEB", 9, true);

    /* renamed from: l, reason: collision with root package name */
    public static final EnumC0328c f2240l = new EnumC0328c("INSTAGRAM_CUSTOM_CHROME_TAB", 10, true);

    /* renamed from: v, reason: collision with root package name */
    public static final EnumC0328c f2241v = new EnumC0328c("INSTAGRAM_WEB_VIEW", 11, true);

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ EnumC0328c[] f2242w;

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2243x;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f2244a;

    static {
        EnumC0328c[] a5 = a();
        f2242w = a5;
        f2243x = y7.b.a(a5);
    }

    private EnumC0328c(String str, int i5, boolean z5) {
        this.f2244a = z5;
    }

    private static final /* synthetic */ EnumC0328c[] a() {
        return new EnumC0328c[]{f2230b, f2231c, f2232d, f2233e, f2234f, f2235g, f2236h, f2237i, f2238j, f2239k, f2240l, f2241v};
    }

    public static EnumC0328c valueOf(String str) {
        return (EnumC0328c) Enum.valueOf(EnumC0328c.class, str);
    }

    public static EnumC0328c[] values() {
        return (EnumC0328c[]) f2242w.clone();
    }

    public final boolean b() {
        return this.f2244a;
    }
}
