package U1;

import com.appsflyer.AdRevenueScheme;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ m[] f2823W0;

    /* renamed from: X0, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2825X0;

    /* renamed from: b, reason: collision with root package name */
    public static final a f2828b;

    /* renamed from: a, reason: collision with root package name */
    private final String f2843a;

    /* renamed from: c, reason: collision with root package name */
    public static final m f2829c = new m("EVENT_TIME", 0, "_logTime");

    /* renamed from: d, reason: collision with root package name */
    public static final m f2830d = new m("EVENT_NAME", 1, "_eventName");

    /* renamed from: e, reason: collision with root package name */
    public static final m f2831e = new m("VALUE_TO_SUM", 2, "_valueToSum");

    /* renamed from: f, reason: collision with root package name */
    public static final m f2832f = new m("CONTENT_IDS", 3, "fb_content_id");

    /* renamed from: g, reason: collision with root package name */
    public static final m f2833g = new m("CONTENTS", 4, "fb_content");

    /* renamed from: h, reason: collision with root package name */
    public static final m f2834h = new m("CONTENT_TYPE", 5, "fb_content_type");

    /* renamed from: i, reason: collision with root package name */
    public static final m f2835i = new m("DESCRIPTION", 6, "fb_description");

    /* renamed from: j, reason: collision with root package name */
    public static final m f2836j = new m("LEVEL", 7, "fb_level");

    /* renamed from: k, reason: collision with root package name */
    public static final m f2837k = new m("MAX_RATING_VALUE", 8, "fb_max_rating_value");

    /* renamed from: l, reason: collision with root package name */
    public static final m f2838l = new m("NUM_ITEMS", 9, "fb_num_items");

    /* renamed from: v, reason: collision with root package name */
    public static final m f2839v = new m("PAYMENT_INFO_AVAILABLE", 10, "fb_payment_info_available");

    /* renamed from: w, reason: collision with root package name */
    public static final m f2840w = new m("REGISTRATION_METHOD", 11, "fb_registration_method");

    /* renamed from: x, reason: collision with root package name */
    public static final m f2841x = new m("SEARCH_STRING", 12, "fb_search_string");

    /* renamed from: y, reason: collision with root package name */
    public static final m f2842y = new m("SUCCESS", 13, "fb_success");

    /* renamed from: X, reason: collision with root package name */
    public static final m f2824X = new m("ORDER_ID", 14, "fb_order_id");

    /* renamed from: Y, reason: collision with root package name */
    public static final m f2826Y = new m("AD_TYPE", 15, AdRevenueScheme.AD_TYPE);

    /* renamed from: Z, reason: collision with root package name */
    public static final m f2827Z = new m("CURRENCY", 16, "fb_currency");

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a(String str) {
            Intrinsics.checkNotNullParameter(str, "rawValue");
            for (m mVar : m.values()) {
                if (Intrinsics.a(mVar.b(), str)) {
                    return mVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    static {
        m[] a5 = a();
        f2823W0 = a5;
        f2825X0 = y7.b.a(a5);
        f2828b = new a(null);
    }

    private m(String str, int i5, String str2) {
        this.f2843a = str2;
    }

    private static final /* synthetic */ m[] a() {
        return new m[]{f2829c, f2830d, f2831e, f2832f, f2833g, f2834h, f2835i, f2836j, f2837k, f2838l, f2839v, f2840w, f2841x, f2842y, f2824X, f2826Y, f2827Z};
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f2823W0.clone();
    }

    public final String b() {
        return this.f2843a;
    }
}
