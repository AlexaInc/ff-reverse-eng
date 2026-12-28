package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class T0 extends com.google.android.gms.internal.drive.AbstractC1216j0 {
    private static java.util.Map<java.lang.Object, com.google.android.gms.internal.drive.T0> zzrs = new j$.util.concurrent.ConcurrentHashMap();
    protected com.google.android.gms.internal.drive.U1 zzrq = com.google.android.gms.internal.drive.U1.h();
    private int zzrr = -1;

    public static abstract class a extends com.google.android.gms.internal.drive.AbstractC1219k0 {

        /* renamed from: a, reason: collision with root package name */
        private final com.google.android.gms.internal.drive.T0 f16976a;

        /* renamed from: b, reason: collision with root package name */
        protected com.google.android.gms.internal.drive.T0 f16977b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f16978c = false;

        protected a(com.google.android.gms.internal.drive.T0 t02) {
            this.f16976a = t02;
            this.f16977b = (com.google.android.gms.internal.drive.T0) t02.i(com.google.android.gms.internal.drive.T0.c.f16983d, null, null);
        }

        private static void h(com.google.android.gms.internal.drive.T0 t02, com.google.android.gms.internal.drive.T0 t03) {
            com.google.android.gms.internal.drive.A1.a().c(t02).c(t02, t03);
        }

        @Override // com.google.android.gms.internal.drive.InterfaceC1243s1
        public final /* synthetic */ com.google.android.gms.internal.drive.InterfaceC1238q1 a() {
            return this.f16976a;
        }

        public /* synthetic */ java.lang.Object clone() {
            com.google.android.gms.internal.drive.T0.a aVar = (com.google.android.gms.internal.drive.T0.a) this.f16976a.i(com.google.android.gms.internal.drive.T0.c.f16984e, null, null);
            aVar.f((com.google.android.gms.internal.drive.T0) o());
            return aVar;
        }

        @Override // com.google.android.gms.internal.drive.AbstractC1219k0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final com.google.android.gms.internal.drive.T0.a f(com.google.android.gms.internal.drive.T0 t02) {
            j();
            h(this.f16977b, t02);
            return this;
        }

        protected final void j() {
            if (this.f16978c) {
                com.google.android.gms.internal.drive.T0 t02 = (com.google.android.gms.internal.drive.T0) this.f16977b.i(com.google.android.gms.internal.drive.T0.c.f16983d, null, null);
                h(t02, this.f16977b);
                this.f16977b = t02;
                this.f16978c = false;
            }
        }

        @Override // com.google.android.gms.internal.drive.InterfaceC1240r1
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.internal.drive.T0 o() {
            if (this.f16978c) {
                return this.f16977b;
            }
            this.f16977b.p();
            this.f16978c = true;
            return this.f16977b;
        }

        /* renamed from: p, reason: merged with bridge method [inline-methods] */
        public final com.google.android.gms.internal.drive.T0 q() {
            com.google.android.gms.internal.drive.T0 t02 = (com.google.android.gms.internal.drive.T0) o();
            if (t02.h()) {
                return t02;
            }
            throw new com.google.android.gms.internal.drive.S1(t02);
        }
    }

    public static class b extends com.google.android.gms.internal.drive.AbstractC1222l0 {

        /* renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.internal.drive.T0 f16979b;

        public b(com.google.android.gms.internal.drive.T0 t02) {
            this.f16979b = t02;
        }
    }

    public enum c {

        /* renamed from: a, reason: collision with root package name */
        public static final int f16980a = 1;

        /* renamed from: b, reason: collision with root package name */
        public static final int f16981b = 2;

        /* renamed from: c, reason: collision with root package name */
        public static final int f16982c = 3;

        /* renamed from: d, reason: collision with root package name */
        public static final int f16983d = 4;

        /* renamed from: e, reason: collision with root package name */
        public static final int f16984e = 5;

        /* renamed from: f, reason: collision with root package name */
        public static final int f16985f = 6;

        /* renamed from: g, reason: collision with root package name */
        public static final int f16986g = 7;

        /* renamed from: h, reason: collision with root package name */
        private static final /* synthetic */ int[] f16987h = {1, 2, 3, 4, 5, 6, 7};

        /* renamed from: i, reason: collision with root package name */
        public static final int f16988i = 1;

        /* renamed from: j, reason: collision with root package name */
        public static final int f16989j = 2;

        /* renamed from: k, reason: collision with root package name */
        private static final /* synthetic */ int[] f16990k = {1, 2};

        /* renamed from: l, reason: collision with root package name */
        public static final int f16991l = 1;

        /* renamed from: m, reason: collision with root package name */
        public static final int f16992m = 2;

        /* renamed from: n, reason: collision with root package name */
        private static final /* synthetic */ int[] f16993n = {1, 2};

        public static int[] a() {
            return (int[]) f16987h.clone();
        }
    }

    protected static java.lang.Object j(com.google.android.gms.internal.drive.InterfaceC1238q1 interfaceC1238q1, java.lang.String str, java.lang.Object[] objArr) {
        return new com.google.android.gms.internal.drive.B1(interfaceC1238q1, str, objArr);
    }

    static java.lang.Object k(java.lang.reflect.Method method, java.lang.Object obj, java.lang.Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            java.lang.Throwable cause = e10.getCause();
            if (cause instanceof java.lang.RuntimeException) {
                throw ((java.lang.RuntimeException) cause);
            }
            if (cause instanceof java.lang.Error) {
                throw ((java.lang.Error) cause);
            }
            throw new java.lang.RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static void l(java.lang.Class cls, com.google.android.gms.internal.drive.T0 t02) {
        zzrs.put(cls, t02);
    }

    protected static final boolean n(com.google.android.gms.internal.drive.T0 t02, boolean z9) {
        byte byteValue = ((java.lang.Byte) t02.i(com.google.android.gms.internal.drive.T0.c.f16980a, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e9 = com.google.android.gms.internal.drive.A1.a().c(t02).e(t02);
        if (z9) {
            t02.i(com.google.android.gms.internal.drive.T0.c.f16981b, e9 ? t02 : null, null);
        }
        return e9;
    }

    static com.google.android.gms.internal.drive.T0 r(java.lang.Class cls) {
        com.google.android.gms.internal.drive.T0 t02 = zzrs.get(cls);
        if (t02 == null) {
            try {
                java.lang.Class.forName(cls.getName(), true, cls.getClassLoader());
                t02 = zzrs.get(cls);
            } catch (java.lang.ClassNotFoundException e9) {
                throw new java.lang.IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (t02 != null) {
            return t02;
        }
        com.google.android.gms.internal.drive.T0 t03 = (com.google.android.gms.internal.drive.T0) ((com.google.android.gms.internal.drive.T0) com.google.android.gms.internal.drive.a2.x(cls)).i(com.google.android.gms.internal.drive.T0.c.f16985f, null, null);
        if (t03 == null) {
            throw new java.lang.IllegalStateException();
        }
        zzrs.put(cls, t03);
        return t03;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1243s1
    public final /* synthetic */ com.google.android.gms.internal.drive.InterfaceC1238q1 a() {
        return (com.google.android.gms.internal.drive.T0) i(com.google.android.gms.internal.drive.T0.c.f16985f, null, null);
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1238q1
    public final void b(com.google.android.gms.internal.drive.D0 d02) {
        com.google.android.gms.internal.drive.A1.a().b(getClass()).b(this, com.google.android.gms.internal.drive.F0.P(d02));
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1238q1
    public final int c() {
        if (this.zzrr == -1) {
            this.zzrr = com.google.android.gms.internal.drive.A1.a().c(this).a(this);
        }
        return this.zzrr;
    }

    @Override // com.google.android.gms.internal.drive.InterfaceC1238q1
    public final /* synthetic */ com.google.android.gms.internal.drive.InterfaceC1240r1 d() {
        com.google.android.gms.internal.drive.T0.a aVar = (com.google.android.gms.internal.drive.T0.a) i(com.google.android.gms.internal.drive.T0.c.f16984e, null, null);
        aVar.f(this);
        return aVar;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (((com.google.android.gms.internal.drive.T0) i(com.google.android.gms.internal.drive.T0.c.f16985f, null, null)).getClass().isInstance(obj)) {
            return com.google.android.gms.internal.drive.A1.a().c(this).equals(this, (com.google.android.gms.internal.drive.T0) obj);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1216j0
    final int f() {
        return this.zzrr;
    }

    @Override // com.google.android.gms.internal.drive.AbstractC1216j0
    final void g(int i9) {
        this.zzrr = i9;
    }

    public final boolean h() {
        return n(this, true);
    }

    public int hashCode() {
        int i9 = this.zzne;
        if (i9 != 0) {
            return i9;
        }
        int hashCode = com.google.android.gms.internal.drive.A1.a().c(this).hashCode(this);
        this.zzne = hashCode;
        return hashCode;
    }

    protected abstract java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2);

    protected final void p() {
        com.google.android.gms.internal.drive.A1.a().c(this).d(this);
    }

    protected final com.google.android.gms.internal.drive.T0.a q() {
        return (com.google.android.gms.internal.drive.T0.a) i(com.google.android.gms.internal.drive.T0.c.f16984e, null, null);
    }

    public java.lang.String toString() {
        return com.google.android.gms.internal.drive.AbstractC1246t1.a(this, super.toString());
    }
}
