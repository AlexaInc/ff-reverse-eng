package S1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final S1.C f4028a = new S1.C("EXPLICIT", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final S1.C f4029b = new S1.C("TIMER", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final S1.C f4030c = new S1.C("SESSION_CHANGE", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final S1.C f4031d = new S1.C("PERSISTED_EVENTS", 3);

    /* renamed from: e, reason: collision with root package name */
    public static final S1.C f4032e = new S1.C("EVENT_THRESHOLD", 4);

    /* renamed from: f, reason: collision with root package name */
    public static final S1.C f4033f = new S1.C("EAGER_FLUSHING_EVENT", 5);

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ S1.C[] f4034g;

    /* renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4035h;

    static {
        S1.C[] a9 = a();
        f4034g = a9;
        f4035h = y7.AbstractC3489b.a(a9);
    }

    private C(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ S1.C[] a() {
        return new S1.C[]{f4028a, f4029b, f4030c, f4031d, f4032e, f4033f};
    }

    public static S1.C valueOf(java.lang.String str) {
        return (S1.C) java.lang.Enum.valueOf(S1.C.class, str);
    }

    public static S1.C[] values() {
        return (S1.C[]) f4034g.clone();
    }
}
