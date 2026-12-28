package U;

import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final r f2635a = new e(null, false);

    /* renamed from: b, reason: collision with root package name */
    public static final r f2636b = new e(null, true);

    /* renamed from: c, reason: collision with root package name */
    public static final r f2637c;

    /* renamed from: d, reason: collision with root package name */
    public static final r f2638d;

    /* renamed from: e, reason: collision with root package name */
    public static final r f2639e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f2640f;

    private static class a implements c {

        /* renamed from: b, reason: collision with root package name */
        static final a f2641b = new a(true);

        /* renamed from: a, reason: collision with root package name */
        private final boolean f2642a;

        private a(boolean z5) {
            this.f2642a = z5;
        }

        @Override // U.s.c
        public int a(CharSequence charSequence, int i5, int i6) {
            int i7 = i6 + i5;
            boolean z5 = false;
            while (i5 < i7) {
                int a5 = s.a(Character.getDirectionality(charSequence.charAt(i5)));
                if (a5 != 0) {
                    if (a5 != 1) {
                        continue;
                        i5++;
                    } else if (!this.f2642a) {
                        return 1;
                    }
                } else if (this.f2642a) {
                    return 0;
                }
                z5 = true;
                i5++;
            }
            if (z5) {
                return this.f2642a ? 1 : 0;
            }
            return 2;
        }
    }

    private static class b implements c {

        /* renamed from: a, reason: collision with root package name */
        static final b f2643a = new b();

        private b() {
        }

        @Override // U.s.c
        public int a(CharSequence charSequence, int i5, int i6) {
            int i7 = i6 + i5;
            int i8 = 2;
            while (i5 < i7 && i8 == 2) {
                i8 = s.b(Character.getDirectionality(charSequence.charAt(i5)));
                i5++;
            }
            return i8;
        }
    }

    private interface c {
        int a(CharSequence charSequence, int i5, int i6);
    }

    private static abstract class d implements r {

        /* renamed from: a, reason: collision with root package name */
        private final c f2644a;

        d(c cVar) {
            this.f2644a = cVar;
        }

        private boolean c(CharSequence charSequence, int i5, int i6) {
            int a5 = this.f2644a.a(charSequence, i5, i6);
            if (a5 == 0) {
                return true;
            }
            if (a5 != 1) {
                return b();
            }
            return false;
        }

        @Override // U.r
        public boolean a(CharSequence charSequence, int i5, int i6) {
            if (charSequence == null || i5 < 0 || i6 < 0 || charSequence.length() - i6 < i5) {
                throw new IllegalArgumentException();
            }
            return this.f2644a == null ? b() : c(charSequence, i5, i6);
        }

        protected abstract boolean b();
    }

    private static class e extends d {

        /* renamed from: b, reason: collision with root package name */
        private final boolean f2645b;

        e(c cVar, boolean z5) {
            super(cVar);
            this.f2645b = z5;
        }

        @Override // U.s.d
        protected boolean b() {
            return this.f2645b;
        }
    }

    private static class f extends d {

        /* renamed from: b, reason: collision with root package name */
        static final f f2646b = new f();

        f() {
            super(null);
        }

        @Override // U.s.d
        protected boolean b() {
            return t.a(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f2643a;
        f2637c = new e(bVar, false);
        f2638d = new e(bVar, true);
        f2639e = new e(a.f2641b, false);
        f2640f = f.f2646b;
    }

    static int a(int i5) {
        if (i5 != 0) {
            return (i5 == 1 || i5 == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i5) {
        if (i5 != 0) {
            if (i5 == 1 || i5 == 2) {
                return 0;
            }
            switch (i5) {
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
