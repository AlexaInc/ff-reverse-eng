package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class n {

    /* renamed from: b, reason: collision with root package name */
    public static final U1.n f4905b = new U1.n("EVENT", 0, "event");

    /* renamed from: c, reason: collision with root package name */
    public static final U1.n f4906c = new U1.n("ACTION_SOURCE", 1, "action_source");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.n f4907d = new U1.n("APP", 2, "app");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.n f4908e = new U1.n("MOBILE_APP_INSTALL", 3, "MobileAppInstall");

    /* renamed from: f, reason: collision with root package name */
    public static final U1.n f4909f = new U1.n("INSTALL_EVENT_TIME", 4, "install_timestamp");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ U1.n[] f4910g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4911h;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4912a;

    static {
        U1.n[] a9 = a();
        f4910g = a9;
        f4911h = y7.AbstractC3489b.a(a9);
    }

    private n(java.lang.String str, int i9, java.lang.String str2) {
        this.f4912a = str2;
    }

    private static final /* synthetic */ U1.n[] a() {
        return new U1.n[]{f4905b, f4906c, f4907d, f4908e, f4909f};
    }

    public static U1.n valueOf(java.lang.String str) {
        return (U1.n) java.lang.Enum.valueOf(U1.n.class, str);
    }

    public static U1.n[] values() {
        return (U1.n[]) f4910g.clone();
    }

    public final java.lang.String b() {
        return this.f4912a;
    }
}
