package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r {

    /* renamed from: o, reason: collision with root package name */
    public static final C0.r.c f315o = new C0.r.c(null);

    /* renamed from: a, reason: collision with root package name */
    protected volatile G0.g f316a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.concurrent.Executor f317b;

    /* renamed from: c, reason: collision with root package name */
    private java.util.concurrent.Executor f318c;

    /* renamed from: d, reason: collision with root package name */
    private G0.h f319d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f321f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f322g;

    /* renamed from: h, reason: collision with root package name */
    protected java.util.List f323h;

    /* renamed from: k, reason: collision with root package name */
    private C0.c f326k;

    /* renamed from: m, reason: collision with root package name */
    private final java.util.Map f328m;

    /* renamed from: n, reason: collision with root package name */
    private final java.util.Map f329n;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.room.d f320e = g();

    /* renamed from: i, reason: collision with root package name */
    private java.util.Map f324i = new java.util.LinkedHashMap();

    /* renamed from: j, reason: collision with root package name */
    private final java.util.concurrent.locks.ReentrantReadWriteLock f325j = new java.util.concurrent.locks.ReentrantReadWriteLock();

    /* renamed from: l, reason: collision with root package name */
    private final java.lang.ThreadLocal f327l = new java.lang.ThreadLocal();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f330a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Class f331b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String f332c;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.List f333d;

        /* renamed from: e, reason: collision with root package name */
        private final java.util.List f334e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.List f335f;

        /* renamed from: g, reason: collision with root package name */
        private java.util.concurrent.Executor f336g;

        /* renamed from: h, reason: collision with root package name */
        private java.util.concurrent.Executor f337h;

        /* renamed from: i, reason: collision with root package name */
        private G0.h.c f338i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f339j;

        /* renamed from: k, reason: collision with root package name */
        private C0.r.d f340k;

        /* renamed from: l, reason: collision with root package name */
        private android.content.Intent f341l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f342m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f343n;

        /* renamed from: o, reason: collision with root package name */
        private long f344o;

        /* renamed from: p, reason: collision with root package name */
        private java.util.concurrent.TimeUnit f345p;

        /* renamed from: q, reason: collision with root package name */
        private final C0.r.e f346q;

        /* renamed from: r, reason: collision with root package name */
        private java.util.Set f347r;

        /* renamed from: s, reason: collision with root package name */
        private java.util.Set f348s;

        /* renamed from: t, reason: collision with root package name */
        private java.lang.String f349t;

        /* renamed from: u, reason: collision with root package name */
        private java.io.File f350u;

        /* renamed from: v, reason: collision with root package name */
        private java.util.concurrent.Callable f351v;

        public a(android.content.Context context, java.lang.Class klass, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(klass, "klass");
            this.f330a = context;
            this.f331b = klass;
            this.f332c = str;
            this.f333d = new java.util.ArrayList();
            this.f334e = new java.util.ArrayList();
            this.f335f = new java.util.ArrayList();
            this.f340k = C0.r.d.AUTOMATIC;
            this.f342m = true;
            this.f344o = -1L;
            this.f346q = new C0.r.e();
            this.f347r = new java.util.LinkedHashSet();
        }

        public C0.r.a a(C0.r.b callback) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            this.f333d.add(callback);
            return this;
        }

        public C0.r.a b(D0.b... migrations) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(migrations, "migrations");
            if (this.f348s == null) {
                this.f348s = new java.util.HashSet();
            }
            for (D0.b bVar : migrations) {
                java.util.Set set = this.f348s;
                kotlin.jvm.internal.Intrinsics.c(set);
                set.add(java.lang.Integer.valueOf(bVar.f530a));
                java.util.Set set2 = this.f348s;
                kotlin.jvm.internal.Intrinsics.c(set2);
                set2.add(java.lang.Integer.valueOf(bVar.f531b));
            }
            this.f346q.b((D0.b[]) java.util.Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public C0.r.a c() {
            this.f339j = true;
            return this;
        }

        public C0.r d() {
            java.util.concurrent.Executor executor = this.f336g;
            if (executor == null && this.f337h == null) {
                java.util.concurrent.Executor f9 = t.c.f();
                this.f337h = f9;
                this.f336g = f9;
            } else if (executor != null && this.f337h == null) {
                this.f337h = executor;
            } else if (executor == null) {
                this.f336g = this.f337h;
            }
            java.util.Set set = this.f348s;
            if (set != null) {
                kotlin.jvm.internal.Intrinsics.c(set);
                java.util.Iterator it = set.iterator();
                while (it.hasNext()) {
                    int intValue = ((java.lang.Number) it.next()).intValue();
                    if (this.f347r.contains(java.lang.Integer.valueOf(intValue))) {
                        throw new java.lang.IllegalArgumentException(("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + intValue).toString());
                    }
                }
            }
            G0.h.c cVar = this.f338i;
            if (cVar == null) {
                cVar = new H0.f();
            }
            if (cVar != null) {
                if (this.f344o > 0) {
                    if (this.f332c == null) {
                        throw new java.lang.IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j9 = this.f344o;
                    java.util.concurrent.TimeUnit timeUnit = this.f345p;
                    if (timeUnit == null) {
                        throw new java.lang.IllegalArgumentException("Required value was null.");
                    }
                    java.util.concurrent.Executor executor2 = this.f336g;
                    if (executor2 == null) {
                        throw new java.lang.IllegalArgumentException("Required value was null.");
                    }
                    cVar = new C0.e(cVar, new C0.c(j9, timeUnit, executor2));
                }
                java.lang.String str = this.f349t;
                if (str != null || this.f350u != null || this.f351v != null) {
                    if (this.f332c == null) {
                        throw new java.lang.IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    int i9 = str == null ? 0 : 1;
                    java.io.File file = this.f350u;
                    int i10 = file == null ? 0 : 1;
                    java.util.concurrent.Callable callable = this.f351v;
                    if (i9 + i10 + (callable != null ? 1 : 0) != 1) {
                        throw new java.lang.IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    cVar = new C0.w(str, file, callable, cVar);
                }
            } else {
                cVar = null;
            }
            G0.h.c cVar2 = cVar;
            if (cVar2 == null) {
                throw new java.lang.IllegalArgumentException("Required value was null.");
            }
            android.content.Context context = this.f330a;
            java.lang.String str2 = this.f332c;
            C0.r.e eVar = this.f346q;
            java.util.List list = this.f333d;
            boolean z9 = this.f339j;
            C0.r.d c9 = this.f340k.c(context);
            java.util.concurrent.Executor executor3 = this.f336g;
            if (executor3 == null) {
                throw new java.lang.IllegalArgumentException("Required value was null.");
            }
            java.util.concurrent.Executor executor4 = this.f337h;
            if (executor4 == null) {
                throw new java.lang.IllegalArgumentException("Required value was null.");
            }
            C0.g gVar = new C0.g(context, str2, cVar2, eVar, list, z9, c9, executor3, executor4, this.f341l, this.f342m, this.f343n, this.f347r, this.f349t, this.f350u, this.f351v, null, this.f334e, this.f335f);
            C0.r rVar = (C0.r) C0.q.b(this.f331b, "_Impl");
            rVar.t(gVar);
            return rVar;
        }

        public C0.r.a e() {
            this.f342m = false;
            this.f343n = true;
            return this;
        }

        public C0.r.a f(G0.h.c cVar) {
            this.f338i = cVar;
            return this;
        }

        public C0.r.a g(java.util.concurrent.Executor executor) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
            this.f336g = executor;
            return this;
        }
    }

    public static abstract class b {
        public void a(G0.g db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        }

        public void b(G0.g db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        }

        public void c(G0.g db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    public enum d {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean b(android.app.ActivityManager activityManager) {
            return G0.c.b(activityManager);
        }

        public final C0.r.d c(android.content.Context context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            java.lang.Object systemService = context.getSystemService("activity");
            android.app.ActivityManager activityManager = systemService instanceof android.app.ActivityManager ? (android.app.ActivityManager) systemService : null;
            return (activityManager == null || b(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.Map f356a = new java.util.LinkedHashMap();

        private final void a(D0.b bVar) {
            int i9 = bVar.f530a;
            int i10 = bVar.f531b;
            java.util.Map map = this.f356a;
            java.lang.Integer valueOf = java.lang.Integer.valueOf(i9);
            java.lang.Object obj = map.get(valueOf);
            if (obj == null) {
                obj = new java.util.TreeMap();
                map.put(valueOf, obj);
            }
            java.util.TreeMap treeMap = (java.util.TreeMap) obj;
            if (treeMap.containsKey(java.lang.Integer.valueOf(i10))) {
                android.util.Log.w("ROOM", "Overriding migration " + treeMap.get(java.lang.Integer.valueOf(i10)) + " with " + bVar);
            }
            treeMap.put(java.lang.Integer.valueOf(i10), bVar);
        }

        private final java.util.List e(java.util.List list, boolean z9, int i9, int i10) {
            boolean z10;
            do {
                if (z9) {
                    if (i9 >= i10) {
                        return list;
                    }
                } else if (i9 <= i10) {
                    return list;
                }
                java.util.TreeMap treeMap = (java.util.TreeMap) this.f356a.get(java.lang.Integer.valueOf(i9));
                if (treeMap == null) {
                    return null;
                }
                for (java.lang.Integer targetVersion : z9 ? treeMap.descendingKeySet() : treeMap.keySet()) {
                    if (z9) {
                        int i11 = i9 + 1;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                        int intValue = targetVersion.intValue();
                        if (i11 <= intValue && intValue <= i10) {
                            java.lang.Object obj = treeMap.get(targetVersion);
                            kotlin.jvm.internal.Intrinsics.c(obj);
                            list.add(obj);
                            i9 = targetVersion.intValue();
                            z10 = true;
                            break;
                        }
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(targetVersion, "targetVersion");
                        int intValue2 = targetVersion.intValue();
                        if (i10 <= intValue2 && intValue2 < i9) {
                            java.lang.Object obj2 = treeMap.get(targetVersion);
                            kotlin.jvm.internal.Intrinsics.c(obj2);
                            list.add(obj2);
                            i9 = targetVersion.intValue();
                            z10 = true;
                            break;
                            break;
                        }
                    }
                }
                z10 = false;
            } while (z10);
            return null;
        }

        public void b(D0.b... migrations) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (D0.b bVar : migrations) {
                a(bVar);
            }
        }

        public final boolean c(int i9, int i10) {
            java.util.Map f9 = f();
            if (!f9.containsKey(java.lang.Integer.valueOf(i9))) {
                return false;
            }
            java.util.Map map = (java.util.Map) f9.get(java.lang.Integer.valueOf(i9));
            if (map == null) {
                map = kotlin.collections.F.i();
            }
            return map.containsKey(java.lang.Integer.valueOf(i10));
        }

        public java.util.List d(int i9, int i10) {
            if (i9 == i10) {
                return kotlin.collections.CollectionsKt.k();
            }
            return e(new java.util.ArrayList(), i10 > i9, i9, i10);
        }

        public java.util.Map f() {
            return this.f356a;
        }
    }

    public static abstract class f {
    }

    static final class g extends G7.n implements kotlin.jvm.functions.Function1 {
        g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Object invoke(G0.g it) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
            C0.r.this.u();
            return null;
        }
    }

    static final class h extends G7.n implements kotlin.jvm.functions.Function1 {
        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final java.lang.Object invoke(G0.g it) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
            C0.r.this.v();
            return null;
        }
    }

    public r() {
        java.util.Map synchronizedMap = j$.util.DesugarCollections.synchronizedMap(new java.util.LinkedHashMap());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f328m = synchronizedMap;
        this.f329n = new java.util.LinkedHashMap();
    }

    public static /* synthetic */ android.database.Cursor A(C0.r rVar, G0.j jVar, android.os.CancellationSignal cancellationSignal, int i9, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i9 & 2) != 0) {
            cancellationSignal = null;
        }
        return rVar.z(jVar, cancellationSignal);
    }

    private final java.lang.Object E(java.lang.Class cls, G0.h hVar) {
        if (cls.isInstance(hVar)) {
            return hVar;
        }
        if (hVar instanceof C0.h) {
            return E(cls, ((C0.h) hVar).a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        c();
        G0.g R02 = n().R0();
        m().u(R02);
        if (R02.a2()) {
            R02.I0();
        } else {
            R02.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        n().R0().b1();
        if (s()) {
            return;
        }
        m().m();
    }

    public java.lang.Object B(java.util.concurrent.Callable body) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        e();
        try {
            java.lang.Object call = body.call();
            D();
            return call;
        } finally {
            i();
        }
    }

    public void C(java.lang.Runnable body) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        e();
        try {
            body.run();
            D();
        } finally {
            i();
        }
    }

    public void D() {
        n().R0().F0();
    }

    public void c() {
        if (!this.f321f && x()) {
            throw new java.lang.IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void d() {
        if (!s() && this.f327l.get() != null) {
            throw new java.lang.IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public void e() {
        c();
        C0.c cVar = this.f326k;
        if (cVar == null) {
            u();
        } else {
            cVar.g(new C0.r.g());
        }
    }

    public G0.k f(java.lang.String sql) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
        c();
        d();
        return n().R0().T(sql);
    }

    protected abstract androidx.room.d g();

    protected abstract G0.h h(C0.g gVar);

    public void i() {
        C0.c cVar = this.f326k;
        if (cVar == null) {
            v();
        } else {
            cVar.g(new C0.r.h());
        }
    }

    public java.util.List j(java.util.Map autoMigrationSpecs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return kotlin.collections.CollectionsKt.k();
    }

    public final java.util.Map k() {
        return this.f328m;
    }

    public final java.util.concurrent.locks.Lock l() {
        java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock readLock = this.f325j.readLock();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(readLock, "readWriteLock.readLock()");
        return readLock;
    }

    public androidx.room.d m() {
        return this.f320e;
    }

    public G0.h n() {
        G0.h hVar = this.f319d;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.Intrinsics.q("internalOpenHelper");
        return null;
    }

    public java.util.concurrent.Executor o() {
        java.util.concurrent.Executor executor = this.f317b;
        if (executor != null) {
            return executor;
        }
        kotlin.jvm.internal.Intrinsics.q("internalQueryExecutor");
        return null;
    }

    public java.util.Set p() {
        return kotlin.collections.L.e();
    }

    protected java.util.Map q() {
        return kotlin.collections.F.i();
    }

    public java.util.concurrent.Executor r() {
        java.util.concurrent.Executor executor = this.f318c;
        if (executor != null) {
            return executor;
        }
        kotlin.jvm.internal.Intrinsics.q("internalTransactionExecutor");
        return null;
    }

    public boolean s() {
        return n().R0().I1();
    }

    public void t(C0.g configuration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f319d = h(configuration);
        java.util.Set<java.lang.Class> p9 = p();
        java.util.BitSet bitSet = new java.util.BitSet();
        for (java.lang.Class cls : p9) {
            int size = configuration.f302r.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i9 = size - 1;
                    if (cls.isAssignableFrom(configuration.f302r.get(size).getClass())) {
                        bitSet.set(size);
                        break;
                    } else if (i9 < 0) {
                        break;
                    } else {
                        size = i9;
                    }
                }
            }
            size = -1;
            if (size < 0) {
                throw new java.lang.IllegalArgumentException(("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.").toString());
            }
            this.f324i.put(cls, configuration.f302r.get(size));
        }
        int size2 = configuration.f302r.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i10 = size2 - 1;
                if (!bitSet.get(size2)) {
                    throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                }
                if (i10 < 0) {
                    break;
                } else {
                    size2 = i10;
                }
            }
        }
        for (D0.b bVar : j(this.f324i)) {
            if (!configuration.f288d.c(bVar.f530a, bVar.f531b)) {
                configuration.f288d.b(bVar);
            }
        }
        C0.v vVar = (C0.v) E(C0.v.class, n());
        if (vVar != null) {
            vVar.d(configuration);
        }
        C0.d dVar = (C0.d) E(C0.d.class, n());
        if (dVar != null) {
            this.f326k = dVar.f258b;
            m().p(dVar.f258b);
        }
        boolean z9 = configuration.f291g == C0.r.d.WRITE_AHEAD_LOGGING;
        n().setWriteAheadLoggingEnabled(z9);
        this.f323h = configuration.f289e;
        this.f317b = configuration.f292h;
        this.f318c = new C0.z(configuration.f293i);
        this.f321f = configuration.f290f;
        this.f322g = z9;
        if (configuration.f294j != null) {
            if (configuration.f286b == null) {
                throw new java.lang.IllegalArgumentException("Required value was null.");
            }
            m().q(configuration.f285a, configuration.f286b, configuration.f294j);
        }
        java.util.Map q9 = q();
        java.util.BitSet bitSet2 = new java.util.BitSet();
        for (java.util.Map.Entry entry : q9.entrySet()) {
            java.lang.Class cls2 = (java.lang.Class) entry.getKey();
            for (java.lang.Class cls3 : (java.util.List) entry.getValue()) {
                int size3 = configuration.f301q.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i11 = size3 - 1;
                        if (cls3.isAssignableFrom(configuration.f301q.get(size3).getClass())) {
                            bitSet2.set(size3);
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size3 = i11;
                        }
                    }
                }
                size3 = -1;
                if (size3 < 0) {
                    throw new java.lang.IllegalArgumentException(("A required type converter (" + cls3 + ") for " + cls2.getCanonicalName() + " is missing in the database configuration.").toString());
                }
                this.f329n.put(cls3, configuration.f301q.get(size3));
            }
        }
        int size4 = configuration.f301q.size() - 1;
        if (size4 < 0) {
            return;
        }
        while (true) {
            int i12 = size4 - 1;
            if (!bitSet2.get(size4)) {
                throw new java.lang.IllegalArgumentException("Unexpected type converter " + configuration.f301q.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
            }
            if (i12 < 0) {
                return;
            } else {
                size4 = i12;
            }
        }
    }

    protected void w(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        m().j(db);
    }

    public final boolean x() {
        return android.os.Looper.getMainLooper().getThread() == java.lang.Thread.currentThread();
    }

    public final boolean y() {
        G0.g gVar = this.f316a;
        return gVar != null && gVar.isOpen();
    }

    public android.database.Cursor z(G0.j query, android.os.CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
        c();
        d();
        return cancellationSignal != null ? n().R0().f2(query, cancellationSignal) : n().R0().j0(query);
    }
}
