package Q7;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Q7.a f3600a = new Q7.a("SUSPEND", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final Q7.a f3601b = new Q7.a("DROP_OLDEST", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final Q7.a f3602c = new Q7.a("DROP_LATEST", 2);

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ Q7.a[] f3603d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f3604e;

    static {
        Q7.a[] a9 = a();
        f3603d = a9;
        f3604e = y7.AbstractC3489b.a(a9);
    }

    private a(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ Q7.a[] a() {
        return new Q7.a[]{f3600a, f3601b, f3602c};
    }

    public static Q7.a valueOf(java.lang.String str) {
        return (Q7.a) java.lang.Enum.valueOf(Q7.a.class, str);
    }

    public static Q7.a[] values() {
        return (Q7.a[]) f3603d.clone();
    }
}
