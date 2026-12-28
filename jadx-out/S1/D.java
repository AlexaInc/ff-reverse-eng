package S1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final S1.D f4036a = new S1.D("SUCCESS", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final S1.D f4037b = new S1.D("SERVER_ERROR", 1);

    /* renamed from: c, reason: collision with root package name */
    public static final S1.D f4038c = new S1.D("NO_CONNECTIVITY", 2);

    /* renamed from: d, reason: collision with root package name */
    public static final S1.D f4039d = new S1.D("UNKNOWN_ERROR", 3);

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ S1.D[] f4040e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4041f;

    static {
        S1.D[] a9 = a();
        f4040e = a9;
        f4041f = y7.AbstractC3489b.a(a9);
    }

    private D(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ S1.D[] a() {
        return new S1.D[]{f4036a, f4037b, f4038c, f4039d};
    }

    public static S1.D valueOf(java.lang.String str) {
        return (S1.D) java.lang.Enum.valueOf(S1.D.class, str);
    }

    public static S1.D[] values() {
        return (S1.D[]) f4040e.clone();
    }
}
