package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class l {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4864W0;

    /* renamed from: Z, reason: collision with root package name */
    private static final /* synthetic */ U1.l[] f4867Z;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4883a;

    /* renamed from: b, reason: collision with root package name */
    public static final U1.l f4868b = new U1.l("ANON_ID", 0, "anon_id");

    /* renamed from: c, reason: collision with root package name */
    public static final U1.l f4869c = new U1.l("FB_LOGIN_ID", 1, "fb_login_id");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.l f4870d = new U1.l("MAD_ID", 2, "madid");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.l f4871e = new U1.l("PAGE_ID", 3, "page_id");

    /* renamed from: f, reason: collision with root package name */
    public static final U1.l f4872f = new U1.l("PAGE_SCOPED_USER_ID", 4, "page_scoped_user_id");

    /* renamed from: g, reason: collision with root package name */
    public static final U1.l f4873g = new U1.l("USER_DATA", 5, "ud");

    /* renamed from: h, reason: collision with root package name */
    public static final U1.l f4874h = new U1.l("ADV_TE", 6, "advertiser_tracking_enabled");

    /* renamed from: i, reason: collision with root package name */
    public static final U1.l f4875i = new U1.l("APP_TE", 7, "application_tracking_enabled");

    /* renamed from: j, reason: collision with root package name */
    public static final U1.l f4876j = new U1.l("CONSIDER_VIEWS", 8, "consider_views");

    /* renamed from: k, reason: collision with root package name */
    public static final U1.l f4877k = new U1.l("DEVICE_TOKEN", 9, "device_token");

    /* renamed from: l, reason: collision with root package name */
    public static final U1.l f4878l = new U1.l("EXT_INFO", 10, "extInfo");

    /* renamed from: v, reason: collision with root package name */
    public static final U1.l f4879v = new U1.l("INCLUDE_DWELL_DATA", 11, "include_dwell_data");

    /* renamed from: w, reason: collision with root package name */
    public static final U1.l f4880w = new U1.l("INCLUDE_VIDEO_DATA", 12, "include_video_data");

    /* renamed from: x, reason: collision with root package name */
    public static final U1.l f4881x = new U1.l("INSTALL_REFERRER", 13, "install_referrer");

    /* renamed from: y, reason: collision with root package name */
    public static final U1.l f4882y = new U1.l("INSTALLER_PACKAGE", 14, "installer_package");

    /* renamed from: X, reason: collision with root package name */
    public static final U1.l f4865X = new U1.l("RECEIPT_DATA", 15, "receipt_data");

    /* renamed from: Y, reason: collision with root package name */
    public static final U1.l f4866Y = new U1.l("URL_SCHEMES", 16, "url_schemes");

    static {
        U1.l[] a9 = a();
        f4867Z = a9;
        f4864W0 = y7.AbstractC3489b.a(a9);
    }

    private l(java.lang.String str, int i9, java.lang.String str2) {
        this.f4883a = str2;
    }

    private static final /* synthetic */ U1.l[] a() {
        return new U1.l[]{f4868b, f4869c, f4870d, f4871e, f4872f, f4873g, f4874h, f4875i, f4876j, f4877k, f4878l, f4879v, f4880w, f4881x, f4882y, f4865X, f4866Y};
    }

    public static U1.l valueOf(java.lang.String str) {
        return (U1.l) java.lang.Enum.valueOf(U1.l.class, str);
    }

    public static U1.l[] values() {
        return (U1.l[]) f4867Z.clone();
    }

    public final java.lang.String b() {
        return this.f4883a;
    }
}
