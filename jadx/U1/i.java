package U1;

import com.appsflyer.AdRevenueScheme;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i {

    /* renamed from: W0, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2759W0;

    /* renamed from: Z, reason: collision with root package name */
    private static final /* synthetic */ i[] f2762Z;

    /* renamed from: a, reason: collision with root package name */
    private final String f2778a;

    /* renamed from: b, reason: collision with root package name */
    public static final i f2763b = new i("VALUE_TO_SUM", 0, "value");

    /* renamed from: c, reason: collision with root package name */
    public static final i f2764c = new i("EVENT_TIME", 1, "event_time");

    /* renamed from: d, reason: collision with root package name */
    public static final i f2765d = new i("EVENT_NAME", 2, "event_name");

    /* renamed from: e, reason: collision with root package name */
    public static final i f2766e = new i("CONTENT_IDS", 3, "content_ids");

    /* renamed from: f, reason: collision with root package name */
    public static final i f2767f = new i("CONTENTS", 4, "contents");

    /* renamed from: g, reason: collision with root package name */
    public static final i f2768g = new i("CONTENT_TYPE", 5, "content_type");

    /* renamed from: h, reason: collision with root package name */
    public static final i f2769h = new i("DESCRIPTION", 6, "description");

    /* renamed from: i, reason: collision with root package name */
    public static final i f2770i = new i("LEVEL", 7, "level");

    /* renamed from: j, reason: collision with root package name */
    public static final i f2771j = new i("MAX_RATING_VALUE", 8, "max_rating_value");

    /* renamed from: k, reason: collision with root package name */
    public static final i f2772k = new i("NUM_ITEMS", 9, "num_items");

    /* renamed from: l, reason: collision with root package name */
    public static final i f2773l = new i("PAYMENT_INFO_AVAILABLE", 10, "payment_info_available");

    /* renamed from: v, reason: collision with root package name */
    public static final i f2774v = new i("REGISTRATION_METHOD", 11, "registration_method");

    /* renamed from: w, reason: collision with root package name */
    public static final i f2775w = new i("SEARCH_STRING", 12, "search_string");

    /* renamed from: x, reason: collision with root package name */
    public static final i f2776x = new i("SUCCESS", 13, "success");

    /* renamed from: y, reason: collision with root package name */
    public static final i f2777y = new i("ORDER_ID", 14, "order_id");

    /* renamed from: X, reason: collision with root package name */
    public static final i f2760X = new i("AD_TYPE", 15, AdRevenueScheme.AD_TYPE);

    /* renamed from: Y, reason: collision with root package name */
    public static final i f2761Y = new i("CURRENCY", 16, "currency");

    static {
        i[] a5 = a();
        f2762Z = a5;
        f2759W0 = y7.b.a(a5);
    }

    private i(String str, int i5, String str2) {
        this.f2778a = str2;
    }

    private static final /* synthetic */ i[] a() {
        return new i[]{f2763b, f2764c, f2765d, f2766e, f2767f, f2768g, f2769h, f2770i, f2771j, f2772k, f2773l, f2774v, f2775w, f2776x, f2777y, f2760X, f2761Y};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f2762Z.clone();
    }

    public final String b() {
        return this.f2778a;
    }
}
