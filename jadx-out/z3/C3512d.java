package z3;

/* renamed from: z3.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3512d {

    /* renamed from: a, reason: collision with root package name */
    private final android.accounts.Account f33054a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Set f33055b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Set f33056c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Map f33057d;

    /* renamed from: e, reason: collision with root package name */
    private final int f33058e;

    /* renamed from: f, reason: collision with root package name */
    private final android.view.View f33059f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f33060g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f33061h;

    /* renamed from: i, reason: collision with root package name */
    private final s4.C3217a f33062i;

    /* renamed from: j, reason: collision with root package name */
    private java.lang.Integer f33063j;

    /* renamed from: z3.d$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private android.accounts.Account f33064a;

        /* renamed from: b, reason: collision with root package name */
        private y.b f33065b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f33066c;

        /* renamed from: d, reason: collision with root package name */
        private java.lang.String f33067d;

        /* renamed from: e, reason: collision with root package name */
        private final s4.C3217a f33068e = s4.C3217a.f30627j;

        public z3.C3512d a() {
            return new z3.C3512d(this.f33064a, this.f33065b, null, 0, null, this.f33066c, this.f33067d, this.f33068e, false);
        }

        public z3.C3512d.a b(java.lang.String str) {
            this.f33066c = str;
            return this;
        }

        public final z3.C3512d.a c(java.util.Collection collection) {
            if (this.f33065b == null) {
                this.f33065b = new y.b();
            }
            this.f33065b.addAll(collection);
            return this;
        }

        public final z3.C3512d.a d(android.accounts.Account account) {
            this.f33064a = account;
            return this;
        }

        public final z3.C3512d.a e(java.lang.String str) {
            this.f33067d = str;
            return this;
        }
    }

    public C3512d(android.accounts.Account account, java.util.Set set, java.util.Map map, int i9, android.view.View view, java.lang.String str, java.lang.String str2, s4.C3217a c3217a, boolean z9) {
        this.f33054a = account;
        java.util.Set unmodifiableSet = set == null ? java.util.Collections.EMPTY_SET : j$.util.DesugarCollections.unmodifiableSet(set);
        this.f33055b = unmodifiableSet;
        map = map == null ? java.util.Collections.EMPTY_MAP : map;
        this.f33057d = map;
        this.f33059f = view;
        this.f33058e = i9;
        this.f33060g = str;
        this.f33061h = str2;
        this.f33062i = c3217a == null ? s4.C3217a.f30627j : c3217a;
        java.util.HashSet hashSet = new java.util.HashSet(unmodifiableSet);
        java.util.Iterator it = map.values().iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
        this.f33056c = j$.util.DesugarCollections.unmodifiableSet(hashSet);
    }

    public android.accounts.Account a() {
        return this.f33054a;
    }

    public java.lang.String b() {
        android.accounts.Account account = this.f33054a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public android.accounts.Account c() {
        android.accounts.Account account = this.f33054a;
        return account != null ? account : new android.accounts.Account("<<default account>>", "com.google");
    }

    public java.util.Set d() {
        return this.f33056c;
    }

    public java.util.Set e(com.google.android.gms.common.api.a aVar) {
        android.support.v4.media.session.b.a(this.f33057d.get(aVar));
        return this.f33055b;
    }

    public int f() {
        return this.f33058e;
    }

    public java.lang.String g() {
        return this.f33060g;
    }

    public java.util.Set h() {
        return this.f33055b;
    }

    public android.view.View i() {
        return this.f33059f;
    }

    public final s4.C3217a j() {
        return this.f33062i;
    }

    public final java.lang.Integer k() {
        return this.f33063j;
    }

    public final java.lang.String l() {
        return this.f33061h;
    }

    public final void m(java.lang.Integer num) {
        this.f33063j = num;
    }
}
