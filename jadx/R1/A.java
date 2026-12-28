package R1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public static final A f2201a = new A("GET", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final A f2202b = new A("POST", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final A f2203c = new A("DELETE", 2);

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ A[] f2204d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2205e;

    static {
        A[] a5 = a();
        f2204d = a5;
        f2205e = y7.b.a(a5);
    }

    private A(String str, int i5) {
    }

    private static final /* synthetic */ A[] a() {
        return new A[]{f2201a, f2202b, f2203c};
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f2204d.clone();
    }
}
