package S1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final C f2355a = new C("EXPLICIT", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final C f2356b = new C("TIMER", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final C f2357c = new C("SESSION_CHANGE", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final C f2358d = new C("PERSISTED_EVENTS", 3);

    /* renamed from: e, reason: collision with root package name */
    public static final C f2359e = new C("EVENT_THRESHOLD", 4);

    /* renamed from: f, reason: collision with root package name */
    public static final C f2360f = new C("EAGER_FLUSHING_EVENT", 5);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ C[] f2361g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2362h;

    static {
        C[] a5 = a();
        f2361g = a5;
        f2362h = y7.b.a(a5);
    }

    private C(String str, int i5) {
    }

    private static final /* synthetic */ C[] a() {
        return new C[]{f2355a, f2356b, f2357c, f2358d, f2359e, f2360f};
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f2361g.clone();
    }
}
