package q5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f30257a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f30258b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f30259c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30260d;

    /* renamed from: e, reason: collision with root package name */
    private final int f30261e;

    /* renamed from: f, reason: collision with root package name */
    private final q5.h f30262f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.Set f30263g;

    public static /* synthetic */ java.lang.Object a(java.lang.Object obj, q5.e eVar) {
        return obj;
    }

    public static /* synthetic */ java.lang.Object b(java.lang.Object obj, q5.e eVar) {
        return obj;
    }

    public static q5.c.b c(java.lang.Class cls) {
        return new q5.c.b(cls, new java.lang.Class[0]);
    }

    public static q5.c.b d(java.lang.Class cls, java.lang.Class... clsArr) {
        return new q5.c.b(cls, clsArr);
    }

    public static q5.c.b e(q5.t tVar) {
        return new q5.c.b(tVar, new q5.t[0]);
    }

    public static q5.c.b f(q5.t tVar, q5.t... tVarArr) {
        return new q5.c.b(tVar, tVarArr);
    }

    public static q5.c l(final java.lang.Object obj, java.lang.Class cls) {
        return m(cls).f(new q5.h() { // from class: q5.a
            @Override // q5.h
            public final java.lang.Object a(q5.e eVar) {
                return q5.c.b(obj, eVar);
            }
        }).d();
    }

    public static q5.c.b m(java.lang.Class cls) {
        return c(cls).g();
    }

    public static q5.c q(final java.lang.Object obj, java.lang.Class cls, java.lang.Class... clsArr) {
        return d(cls, clsArr).f(new q5.h() { // from class: q5.b
            @Override // q5.h
            public final java.lang.Object a(q5.e eVar) {
                return q5.c.a(obj, eVar);
            }
        }).d();
    }

    public java.util.Set g() {
        return this.f30259c;
    }

    public q5.h h() {
        return this.f30262f;
    }

    public java.lang.String i() {
        return this.f30257a;
    }

    public java.util.Set j() {
        return this.f30258b;
    }

    public java.util.Set k() {
        return this.f30263g;
    }

    public boolean n() {
        return this.f30260d == 1;
    }

    public boolean o() {
        return this.f30260d == 2;
    }

    public boolean p() {
        return this.f30261e == 0;
    }

    public q5.c r(q5.h hVar) {
        return new q5.c(this.f30257a, this.f30258b, this.f30259c, this.f30260d, this.f30261e, hVar, this.f30263g);
    }

    public java.lang.String toString() {
        return "Component<" + java.util.Arrays.toString(this.f30258b.toArray()) + ">{" + this.f30260d + ", type=" + this.f30261e + ", deps=" + java.util.Arrays.toString(this.f30259c.toArray()) + "}";
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f30264a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.Set f30265b;

        /* renamed from: c, reason: collision with root package name */
        private final java.util.Set f30266c;

        /* renamed from: d, reason: collision with root package name */
        private int f30267d;

        /* renamed from: e, reason: collision with root package name */
        private int f30268e;

        /* renamed from: f, reason: collision with root package name */
        private q5.h f30269f;

        /* renamed from: g, reason: collision with root package name */
        private final java.util.Set f30270g;

        /* JADX INFO: Access modifiers changed from: private */
        public q5.c.b g() {
            this.f30268e = 1;
            return this;
        }

        private q5.c.b i(int i9) {
            q5.s.d(this.f30267d == 0, "Instantiation type has already been set.");
            this.f30267d = i9;
            return this;
        }

        private void j(q5.t tVar) {
            q5.s.a(!this.f30265b.contains(tVar), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public q5.c.b b(q5.n nVar) {
            q5.s.c(nVar, "Null dependency");
            j(nVar.c());
            this.f30266c.add(nVar);
            return this;
        }

        public q5.c.b c() {
            return i(1);
        }

        public q5.c d() {
            q5.s.d(this.f30269f != null, "Missing required property: factory.");
            return new q5.c(this.f30264a, new java.util.HashSet(this.f30265b), new java.util.HashSet(this.f30266c), this.f30267d, this.f30268e, this.f30269f, this.f30270g);
        }

        public q5.c.b e() {
            return i(2);
        }

        public q5.c.b f(q5.h hVar) {
            this.f30269f = (q5.h) q5.s.c(hVar, "Null factory");
            return this;
        }

        public q5.c.b h(java.lang.String str) {
            this.f30264a = str;
            return this;
        }

        private b(java.lang.Class cls, java.lang.Class... clsArr) {
            this.f30264a = null;
            java.util.HashSet hashSet = new java.util.HashSet();
            this.f30265b = hashSet;
            this.f30266c = new java.util.HashSet();
            this.f30267d = 0;
            this.f30268e = 0;
            this.f30270g = new java.util.HashSet();
            q5.s.c(cls, "Null interface");
            hashSet.add(q5.t.b(cls));
            for (java.lang.Class cls2 : clsArr) {
                q5.s.c(cls2, "Null interface");
                this.f30265b.add(q5.t.b(cls2));
            }
        }

        private b(q5.t tVar, q5.t... tVarArr) {
            this.f30264a = null;
            java.util.HashSet hashSet = new java.util.HashSet();
            this.f30265b = hashSet;
            this.f30266c = new java.util.HashSet();
            this.f30267d = 0;
            this.f30268e = 0;
            this.f30270g = new java.util.HashSet();
            q5.s.c(tVar, "Null interface");
            hashSet.add(tVar);
            for (q5.t tVar2 : tVarArr) {
                q5.s.c(tVar2, "Null interface");
            }
            java.util.Collections.addAll(this.f30265b, tVarArr);
        }
    }

    private c(java.lang.String str, java.util.Set set, java.util.Set set2, int i9, int i10, q5.h hVar, java.util.Set set3) {
        this.f30257a = str;
        this.f30258b = j$.util.DesugarCollections.unmodifiableSet(set);
        this.f30259c = j$.util.DesugarCollections.unmodifiableSet(set2);
        this.f30260d = i9;
        this.f30261e = i10;
        this.f30262f = hVar;
        this.f30263g = j$.util.DesugarCollections.unmodifiableSet(set3);
    }
}
