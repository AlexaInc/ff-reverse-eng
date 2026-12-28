package e5;

/* renamed from: e5.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1933b {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.logging.Logger f23539a = java.util.logging.Logger.getLogger(e5.AbstractC1933b.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicBoolean f23540b = new java.util.concurrent.atomic.AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: e5.b$b, reason: collision with other inner class name */
    public static abstract class EnumC0299b {

        /* renamed from: a, reason: collision with root package name */
        public static final e5.AbstractC1933b.EnumC0299b f23541a;

        /* renamed from: b, reason: collision with root package name */
        public static final e5.AbstractC1933b.EnumC0299b f23542b;

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ e5.AbstractC1933b.EnumC0299b[] f23543c;

        /* renamed from: e5.b$b$a */
        enum a extends e5.AbstractC1933b.EnumC0299b {
            a(java.lang.String str, int i9) {
                super(str, i9);
            }

            @Override // e5.AbstractC1933b.EnumC0299b
            public boolean a() {
                return !e5.AbstractC1933b.c();
            }
        }

        /* renamed from: e5.b$b$b, reason: collision with other inner class name */
        enum C0300b extends e5.AbstractC1933b.EnumC0299b {
            C0300b(java.lang.String str, int i9) {
                super(str, i9);
            }

            @Override // e5.AbstractC1933b.EnumC0299b
            public boolean a() {
                return !e5.AbstractC1933b.c() || e5.AbstractC1933b.b();
            }
        }

        static {
            e5.AbstractC1933b.EnumC0299b.a aVar = new e5.AbstractC1933b.EnumC0299b.a("ALGORITHM_NOT_FIPS", 0);
            f23541a = aVar;
            e5.AbstractC1933b.EnumC0299b.C0300b c0300b = new e5.AbstractC1933b.EnumC0299b.C0300b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            f23542b = c0300b;
            f23543c = new e5.AbstractC1933b.EnumC0299b[]{aVar, c0300b};
        }

        private EnumC0299b(java.lang.String str, int i9) {
        }

        public static e5.AbstractC1933b.EnumC0299b valueOf(java.lang.String str) {
            return (e5.AbstractC1933b.EnumC0299b) java.lang.Enum.valueOf(e5.AbstractC1933b.EnumC0299b.class, str);
        }

        public static e5.AbstractC1933b.EnumC0299b[] values() {
            return (e5.AbstractC1933b.EnumC0299b[]) f23543c.clone();
        }

        public abstract boolean a();
    }

    static java.lang.Boolean a() {
        try {
            return (java.lang.Boolean) java.lang.Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (java.lang.Exception unused) {
            f23539a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return java.lang.Boolean.FALSE;
        }
    }

    public static boolean b() {
        return a().booleanValue();
    }

    public static boolean c() {
        return e5.AbstractC1932a.a() || f23540b.get();
    }
}
