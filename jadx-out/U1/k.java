package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final U1.k f4857b = new U1.k("USER_DATA", 0, "user_data");

    /* renamed from: c, reason: collision with root package name */
    public static final U1.k f4858c = new U1.k("APP_DATA", 1, "app_data");

    /* renamed from: d, reason: collision with root package name */
    public static final U1.k f4859d = new U1.k("CUSTOM_DATA", 2, "custom_data");

    /* renamed from: e, reason: collision with root package name */
    public static final U1.k f4860e = new U1.k("CUSTOM_EVENTS", 3, "custom_events");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ U1.k[] f4861f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4862g;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f4863a;

    static {
        U1.k[] a9 = a();
        f4861f = a9;
        f4862g = y7.AbstractC3489b.a(a9);
    }

    private k(java.lang.String str, int i9, java.lang.String str2) {
        this.f4863a = str2;
    }

    private static final /* synthetic */ U1.k[] a() {
        return new U1.k[]{f4857b, f4858c, f4859d, f4860e};
    }

    public static U1.k valueOf(java.lang.String str) {
        return (U1.k) java.lang.Enum.valueOf(U1.k.class, str);
    }

    public static U1.k[] values() {
        return (U1.k[]) f4861f.clone();
    }

    public final java.lang.String b() {
        return this.f4863a;
    }
}
