package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static final n f2844b = new n("EVENT", 0, "event");

    /* renamed from: c, reason: collision with root package name */
    public static final n f2845c = new n("ACTION_SOURCE", 1, "action_source");

    /* renamed from: d, reason: collision with root package name */
    public static final n f2846d = new n("APP", 2, "app");

    /* renamed from: e, reason: collision with root package name */
    public static final n f2847e = new n("MOBILE_APP_INSTALL", 3, "MobileAppInstall");

    /* renamed from: f, reason: collision with root package name */
    public static final n f2848f = new n("INSTALL_EVENT_TIME", 4, "install_timestamp");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ n[] f2849g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2850h;

    /* renamed from: a, reason: collision with root package name */
    private final String f2851a;

    static {
        n[] a5 = a();
        f2849g = a5;
        f2850h = y7.b.a(a5);
    }

    private n(String str, int i5, String str2) {
        this.f2851a = str2;
    }

    private static final /* synthetic */ n[] a() {
        return new n[]{f2844b, f2845c, f2846d, f2847e, f2848f};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f2849g.clone();
    }

    public final String b() {
        return this.f2851a;
    }
}
