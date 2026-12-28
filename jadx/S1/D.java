package S1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f2363a = new D("SUCCESS", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final D f2364b = new D("SERVER_ERROR", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final D f2365c = new D("NO_CONNECTIVITY", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final D f2366d = new D("UNKNOWN_ERROR", 3);

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ D[] f2367e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2368f;

    static {
        D[] a5 = a();
        f2367e = a5;
        f2368f = y7.b.a(a5);
    }

    private D(String str, int i5) {
    }

    private static final /* synthetic */ D[] a() {
        return new D[]{f2363a, f2364b, f2365c, f2366d};
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f2367e.clone();
    }
}
