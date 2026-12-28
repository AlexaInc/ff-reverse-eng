package U1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ b[] f2698W0;

    /* renamed from: X0, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2700X0;

    /* renamed from: b, reason: collision with root package name */
    public static final a f2703b;

    /* renamed from: a, reason: collision with root package name */
    private final String f2718a;

    /* renamed from: c, reason: collision with root package name */
    public static final b f2704c = new b("ANON_ID", 0, "anon_id");

    /* renamed from: d, reason: collision with root package name */
    public static final b f2705d = new b("APP_USER_ID", 1, "app_user_id");

    /* renamed from: e, reason: collision with root package name */
    public static final b f2706e = new b("ADVERTISER_ID", 2, "advertiser_id");

    /* renamed from: f, reason: collision with root package name */
    public static final b f2707f = new b("PAGE_ID", 3, "page_id");

    /* renamed from: g, reason: collision with root package name */
    public static final b f2708g = new b("PAGE_SCOPED_USER_ID", 4, "page_scoped_user_id");

    /* renamed from: h, reason: collision with root package name */
    public static final b f2709h = new b("USER_DATA", 5, "ud");

    /* renamed from: i, reason: collision with root package name */
    public static final b f2710i = new b("ADV_TE", 6, "advertiser_tracking_enabled");

    /* renamed from: j, reason: collision with root package name */
    public static final b f2711j = new b("APP_TE", 7, "application_tracking_enabled");

    /* renamed from: k, reason: collision with root package name */
    public static final b f2712k = new b("CONSIDER_VIEWS", 8, "consider_views");

    /* renamed from: l, reason: collision with root package name */
    public static final b f2713l = new b("DEVICE_TOKEN", 9, "device_token");

    /* renamed from: v, reason: collision with root package name */
    public static final b f2714v = new b("EXT_INFO", 10, "extInfo");

    /* renamed from: w, reason: collision with root package name */
    public static final b f2715w = new b("INCLUDE_DWELL_DATA", 11, "include_dwell_data");

    /* renamed from: x, reason: collision with root package name */
    public static final b f2716x = new b("INCLUDE_VIDEO_DATA", 12, "include_video_data");

    /* renamed from: y, reason: collision with root package name */
    public static final b f2717y = new b("INSTALL_REFERRER", 13, "install_referrer");

    /* renamed from: X, reason: collision with root package name */
    public static final b f2699X = new b("INSTALLER_PACKAGE", 14, "installer_package");

    /* renamed from: Y, reason: collision with root package name */
    public static final b f2701Y = new b("RECEIPT_DATA", 15, "receipt_data");

    /* renamed from: Z, reason: collision with root package name */
    public static final b f2702Z = new b("URL_SCHEMES", 16, "url_schemes");

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(String str) {
            Intrinsics.checkNotNullParameter(str, "rawValue");
            for (b bVar : b.values()) {
                if (Intrinsics.a(bVar.b(), str)) {
                    return bVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    static {
        b[] a5 = a();
        f2698W0 = a5;
        f2700X0 = y7.b.a(a5);
        f2703b = new a(null);
    }

    private b(String str, int i5, String str2) {
        this.f2718a = str2;
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{f2704c, f2705d, f2706e, f2707f, f2708g, f2709h, f2710i, f2711j, f2712k, f2713l, f2714v, f2715w, f2716x, f2717y, f2699X, f2701Y, f2702Z};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f2698W0.clone();
    }

    public final String b() {
        return this.f2718a;
    }
}
