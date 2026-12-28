package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2803W0;

    /* renamed from: Z, reason: collision with root package name */
    private static final /* synthetic */ l[] f2806Z;

    /* renamed from: a, reason: collision with root package name */
    private final String f2822a;

    /* renamed from: b, reason: collision with root package name */
    public static final l f2807b = new l("ANON_ID", 0, "anon_id");

    /* renamed from: c, reason: collision with root package name */
    public static final l f2808c = new l("FB_LOGIN_ID", 1, "fb_login_id");

    /* renamed from: d, reason: collision with root package name */
    public static final l f2809d = new l("MAD_ID", 2, "madid");

    /* renamed from: e, reason: collision with root package name */
    public static final l f2810e = new l("PAGE_ID", 3, "page_id");

    /* renamed from: f, reason: collision with root package name */
    public static final l f2811f = new l("PAGE_SCOPED_USER_ID", 4, "page_scoped_user_id");

    /* renamed from: g, reason: collision with root package name */
    public static final l f2812g = new l("USER_DATA", 5, "ud");

    /* renamed from: h, reason: collision with root package name */
    public static final l f2813h = new l("ADV_TE", 6, "advertiser_tracking_enabled");

    /* renamed from: i, reason: collision with root package name */
    public static final l f2814i = new l("APP_TE", 7, "application_tracking_enabled");

    /* renamed from: j, reason: collision with root package name */
    public static final l f2815j = new l("CONSIDER_VIEWS", 8, "consider_views");

    /* renamed from: k, reason: collision with root package name */
    public static final l f2816k = new l("DEVICE_TOKEN", 9, "device_token");

    /* renamed from: l, reason: collision with root package name */
    public static final l f2817l = new l("EXT_INFO", 10, "extInfo");

    /* renamed from: v, reason: collision with root package name */
    public static final l f2818v = new l("INCLUDE_DWELL_DATA", 11, "include_dwell_data");

    /* renamed from: w, reason: collision with root package name */
    public static final l f2819w = new l("INCLUDE_VIDEO_DATA", 12, "include_video_data");

    /* renamed from: x, reason: collision with root package name */
    public static final l f2820x = new l("INSTALL_REFERRER", 13, "install_referrer");

    /* renamed from: y, reason: collision with root package name */
    public static final l f2821y = new l("INSTALLER_PACKAGE", 14, "installer_package");

    /* renamed from: X, reason: collision with root package name */
    public static final l f2804X = new l("RECEIPT_DATA", 15, "receipt_data");

    /* renamed from: Y, reason: collision with root package name */
    public static final l f2805Y = new l("URL_SCHEMES", 16, "url_schemes");

    static {
        l[] a5 = a();
        f2806Z = a5;
        f2803W0 = y7.b.a(a5);
    }

    private l(String str, int i5, String str2) {
        this.f2822a = str2;
    }

    private static final /* synthetic */ l[] a() {
        return new l[]{f2807b, f2808c, f2809d, f2810e, f2811f, f2812g, f2813h, f2814i, f2815j, f2816k, f2817l, f2818v, f2819w, f2820x, f2821y, f2804X, f2805Y};
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f2806Z.clone();
    }

    public final String b() {
        return this.f2822a;
    }
}
