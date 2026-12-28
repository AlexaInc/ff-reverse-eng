package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final k f2796b = new k("USER_DATA", 0, "user_data");

    /* renamed from: c, reason: collision with root package name */
    public static final k f2797c = new k("APP_DATA", 1, "app_data");

    /* renamed from: d, reason: collision with root package name */
    public static final k f2798d = new k("CUSTOM_DATA", 2, "custom_data");

    /* renamed from: e, reason: collision with root package name */
    public static final k f2799e = new k("CUSTOM_EVENTS", 3, "custom_events");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ k[] f2800f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2801g;

    /* renamed from: a, reason: collision with root package name */
    private final String f2802a;

    static {
        k[] a5 = a();
        f2800f = a5;
        f2801g = y7.b.a(a5);
    }

    private k(String str, int i5, String str2) {
        this.f2802a = str2;
    }

    private static final /* synthetic */ k[] a() {
        return new k[]{f2796b, f2797c, f2798d, f2799e};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f2800f.clone();
    }

    public final String b() {
        return this.f2802a;
    }
}
