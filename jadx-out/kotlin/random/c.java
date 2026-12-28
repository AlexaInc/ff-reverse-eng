package kotlin.random;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.random.c.a f27373a = new kotlin.random.c.a(null);

    /* renamed from: b, reason: collision with root package name */
    private static final kotlin.random.c f27374b = z7.AbstractC3527b.f33104a.b();

    public static final class a extends kotlin.random.c implements java.io.Serializable {

        /* renamed from: kotlin.random.c$a$a, reason: collision with other inner class name */
        private static final class C0344a implements java.io.Serializable {

            /* renamed from: a, reason: collision with root package name */
            @org.jetbrains.annotations.NotNull
            public static final kotlin.random.c.a.C0344a f27375a = new kotlin.random.c.a.C0344a();
            private static final long serialVersionUID = 0;

            private C0344a() {
            }

            private final java.lang.Object readResolve() {
                return kotlin.random.c.f27373a;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final java.lang.Object writeReplace() {
            return kotlin.random.c.a.C0344a.f27375a;
        }

        @Override // kotlin.random.c
        public int b(int i9) {
            return kotlin.random.c.f27374b.b(i9);
        }

        @Override // kotlin.random.c
        public int c() {
            return kotlin.random.c.f27374b.c();
        }

        @Override // kotlin.random.c
        public int d(int i9) {
            return kotlin.random.c.f27374b.d(i9);
        }

        @Override // kotlin.random.c
        public int e(int i9, int i10) {
            return kotlin.random.c.f27374b.e(i9, i10);
        }

        private a() {
        }
    }

    public abstract int b(int i9);

    public int c() {
        return b(32);
    }

    public int d(int i9) {
        return e(0, i9);
    }

    public int e(int i9, int i10) {
        int c9;
        int i11;
        int i12;
        kotlin.random.d.b(i9, i10);
        int i13 = i10 - i9;
        if (i13 > 0 || i13 == Integer.MIN_VALUE) {
            if (((-i13) & i13) == i13) {
                i12 = b(kotlin.random.d.c(i13));
            } else {
                do {
                    c9 = c() >>> 1;
                    i11 = c9 % i13;
                } while ((c9 - i11) + (i13 - 1) < 0);
                i12 = i11;
            }
            return i9 + i12;
        }
        while (true) {
            int c10 = c();
            if (i9 <= c10 && c10 < i10) {
                return c10;
            }
        }
    }
}
