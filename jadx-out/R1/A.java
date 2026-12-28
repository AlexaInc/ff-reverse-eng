package R1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public static final R1.A f3725a = new R1.A("GET", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final R1.A f3726b = new R1.A("POST", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final R1.A f3727c = new R1.A("DELETE", 2);

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ R1.A[] f3728d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f3729e;

    static {
        R1.A[] a9 = a();
        f3728d = a9;
        f3729e = y7.AbstractC3489b.a(a9);
    }

    private A(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ R1.A[] a() {
        return new R1.A[]{f3725a, f3726b, f3727c};
    }

    public static R1.A valueOf(java.lang.String str) {
        return (R1.A) java.lang.Enum.valueOf(R1.A.class, str);
    }

    public static R1.A[] values() {
        return (R1.A[]) f3728d.clone();
    }
}
