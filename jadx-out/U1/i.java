package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class i {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4820W0;

    /* renamed from: Z, reason: collision with root package name */
    private static final /* synthetic */ U1.i[] f4823Z;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4839a;

    /* renamed from: b, reason: collision with root package name */
    public static final U1.i f4824b = new U1.i("VALUE_TO_SUM", 0, "value");

    /* renamed from: c, reason: collision with root package name */
    public static final U1.i f4825c = new U1.i("EVENT_TIME", 1, "event_time");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.i f4826d = new U1.i("EVENT_NAME", 2, "event_name");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.i f4827e = new U1.i("CONTENT_IDS", 3, "content_ids");

    /* renamed from: f, reason: collision with root package name */
    public static final U1.i f4828f = new U1.i("CONTENTS", 4, "contents");

    /* renamed from: g, reason: collision with root package name */
    public static final U1.i f4829g = new U1.i("CONTENT_TYPE", 5, "content_type");

    /* renamed from: h, reason: collision with root package name */
    public static final U1.i f4830h = new U1.i("DESCRIPTION", 6, "description");

    /* renamed from: i, reason: collision with root package name */
    public static final U1.i f4831i = new U1.i("LEVEL", 7, "level");

    /* renamed from: j, reason: collision with root package name */
    public static final U1.i f4832j = new U1.i("MAX_RATING_VALUE", 8, "max_rating_value");

    /* renamed from: k, reason: collision with root package name */
    public static final U1.i f4833k = new U1.i("NUM_ITEMS", 9, "num_items");

    /* renamed from: l, reason: collision with root package name */
    public static final U1.i f4834l = new U1.i("PAYMENT_INFO_AVAILABLE", 10, "payment_info_available");

    /* renamed from: v, reason: collision with root package name */
    public static final U1.i f4835v = new U1.i("REGISTRATION_METHOD", 11, "registration_method");

    /* renamed from: w, reason: collision with root package name */
    public static final U1.i f4836w = new U1.i("SEARCH_STRING", 12, "search_string");

    /* renamed from: x, reason: collision with root package name */
    public static final U1.i f4837x = new U1.i("SUCCESS", 13, "success");

    /* renamed from: y, reason: collision with root package name */
    public static final U1.i f4838y = new U1.i("ORDER_ID", 14, "order_id");

    /* renamed from: X, reason: collision with root package name */
    public static final U1.i f4821X = new U1.i("AD_TYPE", 15, com.appsflyer.AdRevenueScheme.AD_TYPE);

    /* renamed from: Y, reason: collision with root package name */
    public static final U1.i f4822Y = new U1.i("CURRENCY", 16, "currency");

    static {
        U1.i[] a9 = a();
        f4823Z = a9;
        f4820W0 = y7.AbstractC3489b.a(a9);
    }

    private i(java.lang.String str, int i9, java.lang.String str2) {
        this.f4839a = str2;
    }

    private static final /* synthetic */ U1.i[] a() {
        return new U1.i[]{f4824b, f4825c, f4826d, f4827e, f4828f, f4829g, f4830h, f4831i, f4832j, f4833k, f4834l, f4835v, f4836w, f4837x, f4838y, f4821X, f4822Y};
    }

    public static U1.i valueOf(java.lang.String str) {
        return (U1.i) java.lang.Enum.valueOf(U1.i.class, str);
    }

    public static U1.i[] values() {
        return (U1.i[]) f4823Z.clone();
    }

    public final java.lang.String b() {
        return this.f4839a;
    }
}
