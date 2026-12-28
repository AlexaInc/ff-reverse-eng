package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ U1.b[] f4759W0;

    /* renamed from: X0, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4761X0;

    /* renamed from: b, reason: collision with root package name */
    public static final U1.b.a f4764b;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4779a;

    /* renamed from: c, reason: collision with root package name */
    public static final U1.b f4765c = new U1.b("ANON_ID", 0, "anon_id");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.b f4766d = new U1.b("APP_USER_ID", 1, "app_user_id");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.b f4767e = new U1.b("ADVERTISER_ID", 2, "advertiser_id");

    /* renamed from: f, reason: collision with root package name */
    public static final U1.b f4768f = new U1.b("PAGE_ID", 3, "page_id");

    /* renamed from: g, reason: collision with root package name */
    public static final U1.b f4769g = new U1.b("PAGE_SCOPED_USER_ID", 4, "page_scoped_user_id");

    /* renamed from: h, reason: collision with root package name */
    public static final U1.b f4770h = new U1.b("USER_DATA", 5, "ud");

    /* renamed from: i, reason: collision with root package name */
    public static final U1.b f4771i = new U1.b("ADV_TE", 6, "advertiser_tracking_enabled");

    /* renamed from: j, reason: collision with root package name */
    public static final U1.b f4772j = new U1.b("APP_TE", 7, "application_tracking_enabled");

    /* renamed from: k, reason: collision with root package name */
    public static final U1.b f4773k = new U1.b("CONSIDER_VIEWS", 8, "consider_views");

    /* renamed from: l, reason: collision with root package name */
    public static final U1.b f4774l = new U1.b("DEVICE_TOKEN", 9, "device_token");

    /* renamed from: v, reason: collision with root package name */
    public static final U1.b f4775v = new U1.b("EXT_INFO", 10, "extInfo");

    /* renamed from: w, reason: collision with root package name */
    public static final U1.b f4776w = new U1.b("INCLUDE_DWELL_DATA", 11, "include_dwell_data");

    /* renamed from: x, reason: collision with root package name */
    public static final U1.b f4777x = new U1.b("INCLUDE_VIDEO_DATA", 12, "include_video_data");

    /* renamed from: y, reason: collision with root package name */
    public static final U1.b f4778y = new U1.b("INSTALL_REFERRER", 13, "install_referrer");

    /* renamed from: X, reason: collision with root package name */
    public static final U1.b f4760X = new U1.b("INSTALLER_PACKAGE", 14, "installer_package");

    /* renamed from: Y, reason: collision with root package name */
    public static final U1.b f4762Y = new U1.b("RECEIPT_DATA", 15, "receipt_data");

    /* renamed from: Z, reason: collision with root package name */
    public static final U1.b f4763Z = new U1.b("URL_SCHEMES", 16, "url_schemes");

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U1.b a(java.lang.String rawValue) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (U1.b bVar : U1.b.values()) {
                if (kotlin.jvm.internal.Intrinsics.a(bVar.b(), rawValue)) {
                    return bVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    static {
        U1.b[] a9 = a();
        f4759W0 = a9;
        f4761X0 = y7.AbstractC3489b.a(a9);
        f4764b = new U1.b.a(null);
    }

    private b(java.lang.String str, int i9, java.lang.String str2) {
        this.f4779a = str2;
    }

    private static final /* synthetic */ U1.b[] a() {
        return new U1.b[]{f4765c, f4766d, f4767e, f4768f, f4769g, f4770h, f4771i, f4772j, f4773k, f4774l, f4775v, f4776w, f4777x, f4778y, f4760X, f4762Y, f4763Z};
    }

    public static U1.b valueOf(java.lang.String str) {
        return (U1.b) java.lang.Enum.valueOf(U1.b.class, str);
    }

    public static U1.b[] values() {
        return (U1.b[]) f4759W0.clone();
    }

    public final java.lang.String b() {
        return this.f4779a;
    }
}
