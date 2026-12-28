package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class m {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ U1.m[] f4884W0;

    /* renamed from: X0, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4886X0;

    /* renamed from: b, reason: collision with root package name */
    public static final U1.m.a f4889b;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4904a;

    /* renamed from: c, reason: collision with root package name */
    public static final U1.m f4890c = new U1.m("EVENT_TIME", 0, "_logTime");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.m f4891d = new U1.m("EVENT_NAME", 1, "_eventName");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.m f4892e = new U1.m("VALUE_TO_SUM", 2, "_valueToSum");

    /* renamed from: f, reason: collision with root package name */
    public static final U1.m f4893f = new U1.m("CONTENT_IDS", 3, "fb_content_id");

    /* renamed from: g, reason: collision with root package name */
    public static final U1.m f4894g = new U1.m("CONTENTS", 4, "fb_content");

    /* renamed from: h, reason: collision with root package name */
    public static final U1.m f4895h = new U1.m("CONTENT_TYPE", 5, "fb_content_type");

    /* renamed from: i, reason: collision with root package name */
    public static final U1.m f4896i = new U1.m("DESCRIPTION", 6, "fb_description");

    /* renamed from: j, reason: collision with root package name */
    public static final U1.m f4897j = new U1.m("LEVEL", 7, "fb_level");

    /* renamed from: k, reason: collision with root package name */
    public static final U1.m f4898k = new U1.m("MAX_RATING_VALUE", 8, "fb_max_rating_value");

    /* renamed from: l, reason: collision with root package name */
    public static final U1.m f4899l = new U1.m("NUM_ITEMS", 9, "fb_num_items");

    /* renamed from: v, reason: collision with root package name */
    public static final U1.m f4900v = new U1.m("PAYMENT_INFO_AVAILABLE", 10, "fb_payment_info_available");

    /* renamed from: w, reason: collision with root package name */
    public static final U1.m f4901w = new U1.m("REGISTRATION_METHOD", 11, "fb_registration_method");

    /* renamed from: x, reason: collision with root package name */
    public static final U1.m f4902x = new U1.m("SEARCH_STRING", 12, "fb_search_string");

    /* renamed from: y, reason: collision with root package name */
    public static final U1.m f4903y = new U1.m("SUCCESS", 13, "fb_success");

    /* renamed from: X, reason: collision with root package name */
    public static final U1.m f4885X = new U1.m("ORDER_ID", 14, "fb_order_id");

    /* renamed from: Y, reason: collision with root package name */
    public static final U1.m f4887Y = new U1.m("AD_TYPE", 15, com.appsflyer.AdRevenueScheme.AD_TYPE);

    /* renamed from: Z, reason: collision with root package name */
    public static final U1.m f4888Z = new U1.m("CURRENCY", 16, "fb_currency");

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U1.m a(java.lang.String rawValue) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            for (U1.m mVar : U1.m.values()) {
                if (kotlin.jvm.internal.Intrinsics.a(mVar.b(), rawValue)) {
                    return mVar;
                }
            }
            return null;
        }

        private a() {
        }
    }

    static {
        U1.m[] a9 = a();
        f4884W0 = a9;
        f4886X0 = y7.AbstractC3489b.a(a9);
        f4889b = new U1.m.a(null);
    }

    private m(java.lang.String str, int i9, java.lang.String str2) {
        this.f4904a = str2;
    }

    private static final /* synthetic */ U1.m[] a() {
        return new U1.m[]{f4890c, f4891d, f4892e, f4893f, f4894g, f4895h, f4896i, f4897j, f4898k, f4899l, f4900v, f4901w, f4902x, f4903y, f4885X, f4887Y, f4888Z};
    }

    public static U1.m valueOf(java.lang.String str) {
        return (U1.m) java.lang.Enum.valueOf(U1.m.class, str);
    }

    public static U1.m[] values() {
        return (U1.m[]) f4884W0.clone();
    }

    public final java.lang.String b() {
        return this.f4904a;
    }
}
