package g8;

/* renamed from: g8.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2009a {

    /* renamed from: c, reason: collision with root package name */
    public static final g8.C2009a.C0318a f24220c = new g8.C2009a.C0318a(null);

    /* renamed from: a, reason: collision with root package name */
    private final o8.InterfaceC3067g f24221a;

    /* renamed from: b, reason: collision with root package name */
    private long f24222b;

    /* renamed from: g8.a$a, reason: collision with other inner class name */
    public static final class C0318a {
        public /* synthetic */ C0318a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0318a() {
        }
    }

    public C2009a(o8.InterfaceC3067g source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        this.f24221a = source;
        this.f24222b = 262144L;
    }

    public final Z7.u a() {
        Z7.u.a aVar = new Z7.u.a();
        while (true) {
            java.lang.String b9 = b();
            if (b9.length() == 0) {
                return aVar.f();
            }
            aVar.c(b9);
        }
    }

    public final java.lang.String b() {
        java.lang.String C02 = this.f24221a.C0(this.f24222b);
        this.f24222b -= C02.length();
        return C02;
    }
}
