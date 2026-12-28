package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final U1.a.C0103a f4753a;

    /* renamed from: b, reason: collision with root package name */
    public static final U1.a f4754b = new U1.a("MOBILE_APP_INSTALL", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final U1.a f4755c = new U1.a("CUSTOM", 1);

    /* renamed from: d, reason: collision with root package name */
    public static final U1.a f4756d = new U1.a("OTHER", 2);

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ U1.a[] f4757e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f4758f;

    /* renamed from: U1.a$a, reason: collision with other inner class name */
    public static final class C0103a {
        public /* synthetic */ C0103a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U1.a a(java.lang.String rawValue) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            return kotlin.jvm.internal.Intrinsics.a(rawValue, "MOBILE_APP_INSTALL") ? U1.a.f4754b : kotlin.jvm.internal.Intrinsics.a(rawValue, "CUSTOM_APP_EVENTS") ? U1.a.f4755c : U1.a.f4756d;
        }

        private C0103a() {
        }
    }

    static {
        U1.a[] a9 = a();
        f4757e = a9;
        f4758f = y7.AbstractC3489b.a(a9);
        f4753a = new U1.a.C0103a(null);
    }

    private a(java.lang.String str, int i9) {
    }

    private static final /* synthetic */ U1.a[] a() {
        return new U1.a[]{f4754b, f4755c, f4756d};
    }

    public static U1.a valueOf(java.lang.String str) {
        return (U1.a) java.lang.Enum.valueOf(U1.a.class, str);
    }

    public static U1.a[] values() {
        return (U1.a[]) f4757e.clone();
    }
}
