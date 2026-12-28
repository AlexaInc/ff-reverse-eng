package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u implements G0.i, G0.j, java.lang.AutoCloseable {

    /* renamed from: i, reason: collision with root package name */
    public static final C0.u.a f368i = new C0.u.a(null);

    /* renamed from: j, reason: collision with root package name */
    public static final java.util.TreeMap f369j = new java.util.TreeMap();

    /* renamed from: a, reason: collision with root package name */
    private final int f370a;

    /* renamed from: b, reason: collision with root package name */
    private volatile java.lang.String f371b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f372c;

    /* renamed from: d, reason: collision with root package name */
    public final double[] f373d;

    /* renamed from: e, reason: collision with root package name */
    public final java.lang.String[] f374e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[][] f375f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f376g;

    /* renamed from: h, reason: collision with root package name */
    private int f377h;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0.u a(java.lang.String query, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
            java.util.TreeMap treeMap = C0.u.f369j;
            synchronized (treeMap) {
                java.util.Map.Entry ceilingEntry = treeMap.ceilingEntry(java.lang.Integer.valueOf(i9));
                if (ceilingEntry == null) {
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                    C0.u uVar = new C0.u(i9, null);
                    uVar.e(query, i9);
                    return uVar;
                }
                treeMap.remove(ceilingEntry.getKey());
                C0.u sqliteQuery = (C0.u) ceilingEntry.getValue();
                sqliteQuery.e(query, i9);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sqliteQuery, "sqliteQuery");
                return sqliteQuery;
            }
        }

        public final void b() {
            java.util.TreeMap treeMap = C0.u.f369j;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            java.util.Iterator it = treeMap.descendingKeySet().iterator();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i9 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i9;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ u(int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i9);
    }

    public static final C0.u c(java.lang.String str, int i9) {
        return f368i.a(str, i9);
    }

    @Override // G0.i
    public void D0(int i9, long j9) {
        this.f376g[i9] = 2;
        this.f372c[i9] = j9;
    }

    @Override // G0.i
    public void K(int i9, java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.f376g[i9] = 4;
        this.f374e[i9] = value;
    }

    @Override // G0.i
    public void K0(int i9, byte[] value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.f376g[i9] = 5;
        this.f375f[i9] = value;
    }

    @Override // G0.j
    public java.lang.String a() {
        java.lang.String str = this.f371b;
        if (str != null) {
            return str;
        }
        throw new java.lang.IllegalStateException("Required value was null.");
    }

    @Override // G0.j
    public void b(G0.i statement) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statement, "statement");
        int d9 = d();
        if (1 > d9) {
            return;
        }
        int i9 = 1;
        while (true) {
            int i10 = this.f376g[i9];
            if (i10 == 1) {
                statement.y1(i9);
            } else if (i10 == 2) {
                statement.D0(i9, this.f372c[i9]);
            } else if (i10 == 3) {
                statement.g0(i9, this.f373d[i9]);
            } else if (i10 == 4) {
                java.lang.String str = this.f374e[i9];
                if (str == null) {
                    throw new java.lang.IllegalArgumentException("Required value was null.");
                }
                statement.K(i9, str);
            } else if (i10 == 5) {
                byte[] bArr = this.f375f[i9];
                if (bArr == null) {
                    throw new java.lang.IllegalArgumentException("Required value was null.");
                }
                statement.K0(i9, bArr);
            }
            if (i9 == d9) {
                return;
            } else {
                i9++;
            }
        }
    }

    public int d() {
        return this.f377h;
    }

    public final void e(java.lang.String query, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
        this.f371b = query;
        this.f377h = i9;
    }

    public final void f() {
        java.util.TreeMap treeMap = f369j;
        synchronized (treeMap) {
            treeMap.put(java.lang.Integer.valueOf(this.f370a), this);
            f368i.b();
            kotlin.Unit unit = kotlin.Unit.f27331a;
        }
    }

    @Override // G0.i
    public void g0(int i9, double d9) {
        this.f376g[i9] = 3;
        this.f373d[i9] = d9;
    }

    @Override // G0.i
    public void y1(int i9) {
        this.f376g[i9] = 1;
    }

    private u(int i9) {
        this.f370a = i9;
        int i10 = i9 + 1;
        this.f376g = new int[i10];
        this.f372c = new long[i10];
        this.f373d = new double[i10];
        this.f374e = new java.lang.String[i10];
        this.f375f = new byte[i10][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
