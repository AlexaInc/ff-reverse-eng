package U;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final U.r f4696a = new U.s.e(null, false);

    /* renamed from: b, reason: collision with root package name */
    public static final U.r f4697b = new U.s.e(null, true);

    /* renamed from: c, reason: collision with root package name */
    public static final U.r f4698c;

    /* renamed from: d, reason: collision with root package name */
    public static final U.r f4699d;

    /* renamed from: e, reason: collision with root package name */
    public static final U.r f4700e;

    /* renamed from: f, reason: collision with root package name */
    public static final U.r f4701f;

    private static class a implements U.s.c {

        /* renamed from: b, reason: collision with root package name */
        static final U.s.a f4702b = new U.s.a(true);

        /* renamed from: a, reason: collision with root package name */
        private final boolean f4703a;

        private a(boolean z9) {
            this.f4703a = z9;
        }

        @Override // U.s.c
        public int a(java.lang.CharSequence charSequence, int i9, int i10) {
            int i11 = i10 + i9;
            boolean z9 = false;
            while (i9 < i11) {
                int a9 = U.s.a(java.lang.Character.getDirectionality(charSequence.charAt(i9)));
                if (a9 != 0) {
                    if (a9 != 1) {
                        continue;
                        i9++;
                    } else if (!this.f4703a) {
                        return 1;
                    }
                } else if (this.f4703a) {
                    return 0;
                }
                z9 = true;
                i9++;
            }
            if (z9) {
                return this.f4703a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements U.s.c {

        /* renamed from: a, reason: collision with root package name */
        static final U.s.b f4704a = new U.s.b();

        private b() {
        }

        @Override // U.s.c
        public int a(java.lang.CharSequence charSequence, int i9, int i10) {
            int i11 = i10 + i9;
            int i12 = 2;
            while (i9 < i11 && i12 == 2) {
                i12 = U.s.b(java.lang.Character.getDirectionality(charSequence.charAt(i9)));
                i9++;
            }
            return i12;
        }
    }

    private interface c {
        int a(java.lang.CharSequence charSequence, int i9, int i10);
    }

    private static abstract class d implements U.r {

        /* renamed from: a, reason: collision with root package name */
        private final U.s.c f4705a;

        d(U.s.c cVar) {
            this.f4705a = cVar;
        }

        private boolean c(java.lang.CharSequence charSequence, int i9, int i10) {
            int a9 = this.f4705a.a(charSequence, i9, i10);
            if (a9 == 0) {
                return true;
            }
            if (a9 != 1) {
                return b();
            }
            return false;
        }

        @Override // U.r
        public boolean a(java.lang.CharSequence charSequence, int i9, int i10) {
            if (charSequence == null || i9 < 0 || i10 < 0 || charSequence.length() - i10 < i9) {
                throw new java.lang.IllegalArgumentException();
            }
            return this.f4705a == null ? b() : c(charSequence, i9, i10);
        }

        protected abstract boolean b();
    }

    private static class e extends U.s.d {

        /* renamed from: b, reason: collision with root package name */
        private final boolean f4706b;

        e(U.s.c cVar, boolean z9) {
            super(cVar);
            this.f4706b = z9;
        }

        @Override // U.s.d
        protected boolean b() {
            return this.f4706b;
        }
    }

    private static class f extends U.s.d {

        /* renamed from: b, reason: collision with root package name */
        static final U.s.f f4707b = new U.s.f();

        f() {
            super(null);
        }

        @Override // U.s.d
        protected boolean b() {
            return U.t.a(java.util.Locale.getDefault()) == 1;
        }
    }

    static {
        U.s.b bVar = U.s.b.f4704a;
        f4698c = new U.s.e(bVar, false);
        f4699d = new U.s.e(bVar, true);
        f4700e = new U.s.e(U.s.a.f4702b, false);
        f4701f = U.s.f.f4707b;
    }

    static int a(int i9) {
        if (i9 != 0) {
            return (i9 == 1 || i9 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i9) {
        if (i9 != 0) {
            if (i9 == 1 || i9 == 2) {
                return 0;
            }
            switch (i9) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
