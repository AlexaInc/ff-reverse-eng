package O0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a implements O0.h {

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.Set f2917c = new java.util.HashSet();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f2918a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f2919b;

    /* renamed from: O0.a$a, reason: collision with other inner class name */
    private static class C0052a {

        /* renamed from: a, reason: collision with root package name */
        static final java.util.Set f2920a = new java.util.HashSet(java.util.Arrays.asList(O0.n.d().a()));
    }

    public static class b extends O0.a {
        b(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return android.os.Build.VERSION.SDK_INT >= 23;
        }
    }

    public static class c extends O0.a {
        c(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return android.os.Build.VERSION.SDK_INT >= 24;
        }
    }

    public static class d extends O0.a {
        d(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return false;
        }
    }

    public static class e extends O0.a {
        e(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return android.os.Build.VERSION.SDK_INT >= 26;
        }
    }

    public static class f extends O0.a {
        f(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return android.os.Build.VERSION.SDK_INT >= 27;
        }
    }

    public static class g extends O0.a {
        g(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return android.os.Build.VERSION.SDK_INT >= 28;
        }
    }

    public static class h extends O0.a {
        h(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return android.os.Build.VERSION.SDK_INT >= 29;
        }
    }

    public static class i extends O0.a {
        i(java.lang.String str, java.lang.String str2) {
            super(str, str2);
        }

        @Override // O0.a
        public final boolean b() {
            return android.os.Build.VERSION.SDK_INT >= 33;
        }
    }

    a(java.lang.String str, java.lang.String str2) {
        this.f2918a = str;
        this.f2919b = str2;
        f2917c.add(this);
    }

    public static java.util.Set d() {
        return j$.util.DesugarCollections.unmodifiableSet(f2917c);
    }

    @Override // O0.h
    public java.lang.String a() {
        return this.f2918a;
    }

    public abstract boolean b();

    public boolean c() {
        return r8.a.b(O0.a.C0052a.f2920a, this.f2919b);
    }

    @Override // O0.h
    public boolean isSupported() {
        return b() || c();
    }
}
