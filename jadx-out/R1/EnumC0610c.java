package R1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: R1.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EnumC0610c {

    /* renamed from: b, reason: collision with root package name */
    public static final R1.EnumC0610c f3754b = new R1.EnumC0610c("NONE", 0, false);

    /* renamed from: c, reason: collision with root package name */
    public static final R1.EnumC0610c f3755c = new R1.EnumC0610c("FACEBOOK_APPLICATION_WEB", 1, true);

    /* renamed from: d, reason: collision with root package name */
    public static final R1.EnumC0610c f3756d = new R1.EnumC0610c("FACEBOOK_APPLICATION_NATIVE", 2, true);

    /* renamed from: e, reason: collision with root package name */
    public static final R1.EnumC0610c f3757e = new R1.EnumC0610c("FACEBOOK_APPLICATION_SERVICE", 3, true);

    /* renamed from: f, reason: collision with root package name */
    public static final R1.EnumC0610c f3758f = new R1.EnumC0610c("WEB_VIEW", 4, true);

    /* renamed from: g, reason: collision with root package name */
    public static final R1.EnumC0610c f3759g = new R1.EnumC0610c("CHROME_CUSTOM_TAB", 5, true);

    /* renamed from: h, reason: collision with root package name */
    public static final R1.EnumC0610c f3760h = new R1.EnumC0610c("TEST_USER", 6, true);

    /* renamed from: i, reason: collision with root package name */
    public static final R1.EnumC0610c f3761i = new R1.EnumC0610c("CLIENT_TOKEN", 7, true);

    /* renamed from: j, reason: collision with root package name */
    public static final R1.EnumC0610c f3762j = new R1.EnumC0610c("DEVICE_AUTH", 8, true);

    /* renamed from: k, reason: collision with root package name */
    public static final R1.EnumC0610c f3763k = new R1.EnumC0610c("INSTAGRAM_APPLICATION_WEB", 9, true);

    /* renamed from: l, reason: collision with root package name */
    public static final R1.EnumC0610c f3764l = new R1.EnumC0610c("INSTAGRAM_CUSTOM_CHROME_TAB", 10, true);

    /* renamed from: v, reason: collision with root package name */
    public static final R1.EnumC0610c f3765v = new R1.EnumC0610c("INSTAGRAM_WEB_VIEW", 11, true);

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ R1.EnumC0610c[] f3766w;

    /* renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f3767x;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f3768a;

    static {
        R1.EnumC0610c[] a9 = a();
        f3766w = a9;
        f3767x = y7.AbstractC3489b.a(a9);
    }

    private EnumC0610c(java.lang.String str, int i9, boolean z9) {
        this.f3768a = z9;
    }

    private static final /* synthetic */ R1.EnumC0610c[] a() {
        return new R1.EnumC0610c[]{f3754b, f3755c, f3756d, f3757e, f3758f, f3759g, f3760h, f3761i, f3762j, f3763k, f3764l, f3765v};
    }

    public static R1.EnumC0610c valueOf(java.lang.String str) {
        return (R1.EnumC0610c) java.lang.Enum.valueOf(R1.EnumC0610c.class, str);
    }

    public static R1.EnumC0610c[] values() {
        return (R1.EnumC0610c[]) f3766w.clone();
    }

    public final boolean b() {
        return this.f3768a;
    }
}
