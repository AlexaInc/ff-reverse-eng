package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static final o f2852b = new o("URL", 0, "endpoint");

    /* renamed from: c, reason: collision with root package name */
    public static final o f2853c = new o("ENABLED", 1, "is_enabled");

    /* renamed from: d, reason: collision with root package name */
    public static final o f2854d = new o("DATASETID", 2, "dataset_id");

    /* renamed from: e, reason: collision with root package name */
    public static final o f2855e = new o("ACCESSKEY", 3, "access_key");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ o[] f2856f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2857g;

    /* renamed from: a, reason: collision with root package name */
    private final String f2858a;

    static {
        o[] a5 = a();
        f2856f = a5;
        f2857g = y7.b.a(a5);
    }

    private o(String str, int i5, String str2) {
        this.f2858a = str2;
    }

    private static final /* synthetic */ o[] a() {
        return new o[]{f2852b, f2853c, f2854d, f2855e};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f2856f.clone();
    }

    public final String b() {
        return this.f2858a;
    }
}
