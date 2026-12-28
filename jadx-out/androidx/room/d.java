package androidx.room;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: q, reason: collision with root package name */
    public static final androidx.room.d.a f11183q = new androidx.room.d.a(null);

    /* renamed from: r, reason: collision with root package name */
    private static final java.lang.String[] f11184r = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: a, reason: collision with root package name */
    private final C0.r f11185a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f11186b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f11187c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.Map f11188d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String[] f11189e;

    /* renamed from: f, reason: collision with root package name */
    private C0.c f11190f;

    /* renamed from: g, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicBoolean f11191g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f11192h;

    /* renamed from: i, reason: collision with root package name */
    private volatile G0.k f11193i;

    /* renamed from: j, reason: collision with root package name */
    private final androidx.room.d.b f11194j;

    /* renamed from: k, reason: collision with root package name */
    private final C0.l f11195k;

    /* renamed from: l, reason: collision with root package name */
    private final u.C3309b f11196l;

    /* renamed from: m, reason: collision with root package name */
    private androidx.room.e f11197m;

    /* renamed from: n, reason: collision with root package name */
    private final java.lang.Object f11198n;

    /* renamed from: o, reason: collision with root package name */
    private final java.lang.Object f11199o;

    /* renamed from: p, reason: collision with root package name */
    public final java.lang.Runnable f11200p;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(G0.g database) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(database, "database");
            if (database.a2()) {
                database.I0();
            } else {
                database.v();
            }
        }

        public final java.lang.String b(java.lang.String tableName, java.lang.String triggerType) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tableName, "tableName");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(triggerType, "triggerType");
            return "`room_table_modification_trigger_" + tableName + '_' + triggerType + '`';
        }

        private a() {
        }
    }

    public static final class b {

        /* renamed from: e, reason: collision with root package name */
        public static final androidx.room.d.b.a f11201e = new androidx.room.d.b.a(null);

        /* renamed from: a, reason: collision with root package name */
        private final long[] f11202a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean[] f11203b;

        /* renamed from: c, reason: collision with root package name */
        private final int[] f11204c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f11205d;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(int i9) {
            this.f11202a = new long[i9];
            this.f11203b = new boolean[i9];
            this.f11204c = new int[i9];
        }

        public final int[] a() {
            synchronized (this) {
                try {
                    if (!this.f11205d) {
                        return null;
                    }
                    long[] jArr = this.f11202a;
                    int length = jArr.length;
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < length) {
                        int i11 = i10 + 1;
                        int i12 = 1;
                        boolean z9 = jArr[i9] > 0;
                        boolean[] zArr = this.f11203b;
                        if (z9 != zArr[i10]) {
                            int[] iArr = this.f11204c;
                            if (!z9) {
                                i12 = 2;
                            }
                            iArr[i10] = i12;
                        } else {
                            this.f11204c[i10] = 0;
                        }
                        zArr[i10] = z9;
                        i9++;
                        i10 = i11;
                    }
                    this.f11205d = false;
                    return (int[]) this.f11204c.clone();
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean b(int... tableIds) {
            boolean z9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z9 = false;
                    for (int i9 : tableIds) {
                        long[] jArr = this.f11202a;
                        long j9 = jArr[i9];
                        jArr[i9] = 1 + j9;
                        if (j9 == 0) {
                            this.f11205d = true;
                            z9 = true;
                        }
                    }
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            return z9;
        }

        public final boolean c(int... tableIds) {
            boolean z9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            synchronized (this) {
                try {
                    z9 = false;
                    for (int i9 : tableIds) {
                        long[] jArr = this.f11202a;
                        long j9 = jArr[i9];
                        jArr[i9] = j9 - 1;
                        if (j9 == 1) {
                            this.f11205d = true;
                            z9 = true;
                        }
                    }
                    kotlin.Unit unit = kotlin.Unit.f27331a;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            return z9;
        }

        public final void d() {
            synchronized (this) {
                java.util.Arrays.fill(this.f11203b, false);
                this.f11205d = true;
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
        }
    }

    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String[] f11206a;

        public c(java.lang.String[] tables) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tables, "tables");
            this.f11206a = tables;
        }

        public final java.lang.String[] a() {
            return this.f11206a;
        }

        public boolean b() {
            return false;
        }

        public abstract void c(java.util.Set set);
    }

    /* renamed from: androidx.room.d$d, reason: collision with other inner class name */
    public static final class C0188d {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.room.d.c f11207a;

        /* renamed from: b, reason: collision with root package name */
        private final int[] f11208b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.String[] f11209c;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.Set f11210d;

        public C0188d(androidx.room.d.c observer, int[] tableIds, java.lang.String[] tableNames) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(observer, "observer");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tableIds, "tableIds");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tableNames, "tableNames");
            this.f11207a = observer;
            this.f11208b = tableIds;
            this.f11209c = tableNames;
            this.f11210d = !(tableNames.length == 0) ? kotlin.collections.L.d(tableNames[0]) : kotlin.collections.L.e();
            if (tableIds.length != tableNames.length) {
                throw new java.lang.IllegalStateException("Check failed.");
            }
        }

        public final int[] a() {
            return this.f11208b;
        }

        public final void b(java.util.Set invalidatedTablesIds) {
            java.util.Set e9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(invalidatedTablesIds, "invalidatedTablesIds");
            int[] iArr = this.f11208b;
            int length = iArr.length;
            if (length != 0) {
                int i9 = 0;
                if (length != 1) {
                    java.util.Set b9 = kotlin.collections.L.b();
                    int[] iArr2 = this.f11208b;
                    int length2 = iArr2.length;
                    int i10 = 0;
                    while (i9 < length2) {
                        int i11 = i10 + 1;
                        if (invalidatedTablesIds.contains(java.lang.Integer.valueOf(iArr2[i9]))) {
                            b9.add(this.f11209c[i10]);
                        }
                        i9++;
                        i10 = i11;
                    }
                    e9 = kotlin.collections.L.a(b9);
                } else {
                    e9 = invalidatedTablesIds.contains(java.lang.Integer.valueOf(iArr[0])) ? this.f11210d : kotlin.collections.L.e();
                }
            } else {
                e9 = kotlin.collections.L.e();
            }
            if (e9.isEmpty()) {
                return;
            }
            this.f11207a.c(e9);
        }

        public final void c(java.lang.String[] tables) {
            java.util.Set e9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tables, "tables");
            int length = this.f11209c.length;
            if (length == 0) {
                e9 = kotlin.collections.L.e();
            } else if (length == 1) {
                int length2 = tables.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length2) {
                        e9 = kotlin.collections.L.e();
                        break;
                    } else {
                        if (kotlin.text.StringsKt.y(tables[i9], this.f11209c[0], true)) {
                            e9 = this.f11210d;
                            break;
                        }
                        i9++;
                    }
                }
            } else {
                java.util.Set b9 = kotlin.collections.L.b();
                for (java.lang.String str : tables) {
                    for (java.lang.String str2 : this.f11209c) {
                        if (kotlin.text.StringsKt.y(str2, str, true)) {
                            b9.add(str2);
                        }
                    }
                }
                e9 = kotlin.collections.L.a(b9);
            }
            if (e9.isEmpty()) {
                return;
            }
            this.f11207a.c(e9);
        }
    }

    public static final class e implements java.lang.Runnable {
        e() {
        }

        private final java.util.Set a() {
            androidx.room.d dVar = androidx.room.d.this;
            java.util.Set b9 = kotlin.collections.L.b();
            android.database.Cursor A9 = C0.r.A(dVar.f(), new G0.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
            while (A9.moveToNext()) {
                try {
                    b9.add(java.lang.Integer.valueOf(A9.getInt(0)));
                } finally {
                }
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            C7.b.a(A9, null);
            java.util.Set a9 = kotlin.collections.L.a(b9);
            if (a9.isEmpty()) {
                return a9;
            }
            if (androidx.room.d.this.e() == null) {
                throw new java.lang.IllegalStateException("Required value was null.");
            }
            G0.k e9 = androidx.room.d.this.e();
            if (e9 == null) {
                throw new java.lang.IllegalArgumentException("Required value was null.");
            }
            e9.R();
            return a9;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
        
            if (r0 != null) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
        
            r0.e();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c4, code lost:
        
            if (r2.isEmpty() != false) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00c6, code lost:
        
            r0 = r4.f11211a.g();
            r1 = r4.f11211a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x00ce, code lost:
        
            monitor-enter(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00cf, code lost:
        
            r1 = r1.g().iterator();
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00db, code lost:
        
            if (r1.hasNext() == false) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00dd, code lost:
        
            ((androidx.room.d.C0188d) ((java.util.Map.Entry) r1.next()).getValue()).b(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ef, code lost:
        
            r1 = kotlin.Unit.f27331a;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00f1, code lost:
        
            monitor-exit(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ed, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f4, code lost:
        
            throw r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00a6, code lost:
        
            if (r0 == null) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00bd, code lost:
        
            if (r0 == null) goto L44;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.d.e.run():void");
        }
    }

    public d(C0.r database, java.util.Map shadowTablesMap, java.util.Map viewTables, java.lang.String... tableNames) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(database, "database");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.f11185a = database;
        this.f11186b = shadowTablesMap;
        this.f11187c = viewTables;
        this.f11191g = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.f11194j = new androidx.room.d.b(tableNames.length);
        this.f11195k = new C0.l(database);
        this.f11196l = new u.C3309b();
        this.f11198n = new java.lang.Object();
        this.f11199o = new java.lang.Object();
        this.f11188d = new java.util.LinkedHashMap();
        int length = tableNames.length;
        java.lang.String[] strArr = new java.lang.String[length];
        for (int i9 = 0; i9 < length; i9++) {
            java.lang.String str2 = tableNames[i9];
            java.util.Locale US = java.util.Locale.US;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
            java.lang.String lowerCase = str2.toLowerCase(US);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            this.f11188d.put(lowerCase, java.lang.Integer.valueOf(i9));
            java.lang.String str3 = (java.lang.String) this.f11186b.get(tableNames[i9]);
            if (str3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
                str = str3.toLowerCase(US);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr[i9] = lowerCase;
        }
        this.f11189e = strArr;
        for (java.util.Map.Entry entry : this.f11186b.entrySet()) {
            java.lang.String str4 = (java.lang.String) entry.getValue();
            java.util.Locale US2 = java.util.Locale.US;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US2, "US");
            java.lang.String lowerCase2 = str4.toLowerCase(US2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f11188d.containsKey(lowerCase2)) {
                java.lang.String str5 = (java.lang.String) entry.getKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US2, "US");
                java.lang.String lowerCase3 = str5.toLowerCase(US2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                java.util.Map map = this.f11188d;
                map.put(lowerCase3, kotlin.collections.F.j(map, lowerCase2));
            }
        }
        this.f11200p = new androidx.room.d.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        synchronized (this.f11199o) {
            this.f11192h = false;
            this.f11194j.d();
            G0.k kVar = this.f11193i;
            if (kVar != null) {
                kVar.close();
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
        }
    }

    private final java.lang.String[] o(java.lang.String[] strArr) {
        java.util.Set b9 = kotlin.collections.L.b();
        for (java.lang.String str : strArr) {
            java.util.Map map = this.f11187c;
            java.util.Locale US = java.util.Locale.US;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
            java.lang.String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                java.util.Map map2 = this.f11187c;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
                java.lang.String lowerCase2 = str.toLowerCase(US);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                java.lang.Object obj = map2.get(lowerCase2);
                kotlin.jvm.internal.Intrinsics.c(obj);
                b9.addAll((java.util.Collection) obj);
            } else {
                b9.add(str);
            }
        }
        return (java.lang.String[]) kotlin.collections.L.a(b9).toArray(new java.lang.String[0]);
    }

    private final void r(G0.g gVar, int i9) {
        gVar.J("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i9 + ", 0)");
        java.lang.String str = this.f11189e[i9];
        for (java.lang.String str2 : f11184r) {
            java.lang.String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + f11183q.b(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i9 + " AND invalidated = 0; END";
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            gVar.J(str3);
        }
    }

    private final void s(G0.g gVar, int i9) {
        java.lang.String str = this.f11189e[i9];
        for (java.lang.String str2 : f11184r) {
            java.lang.String str3 = "DROP TRIGGER IF EXISTS " + f11183q.b(str, str2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str3, "StringBuilder().apply(builderAction).toString()");
            gVar.J(str3);
        }
    }

    public void c(androidx.room.d.c observer) {
        androidx.room.d.C0188d c0188d;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(observer, "observer");
        java.lang.String[] o9 = o(observer.a());
        java.util.ArrayList arrayList = new java.util.ArrayList(o9.length);
        for (java.lang.String str : o9) {
            java.util.Map map = this.f11188d;
            java.util.Locale US = java.util.Locale.US;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
            java.lang.String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            java.lang.Integer num = (java.lang.Integer) map.get(lowerCase);
            if (num == null) {
                throw new java.lang.IllegalArgumentException("There is no table with name " + str);
            }
            arrayList.add(num);
        }
        int[] l02 = kotlin.collections.CollectionsKt.l0(arrayList);
        androidx.room.d.C0188d c0188d2 = new androidx.room.d.C0188d(observer, l02, o9);
        synchronized (this.f11196l) {
            c0188d = (androidx.room.d.C0188d) this.f11196l.h(observer, c0188d2);
        }
        if (c0188d == null && this.f11194j.b(java.util.Arrays.copyOf(l02, l02.length))) {
            t();
        }
    }

    public final boolean d() {
        if (!this.f11185a.y()) {
            return false;
        }
        if (!this.f11192h) {
            this.f11185a.n().R0();
        }
        if (this.f11192h) {
            return true;
        }
        android.util.Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final G0.k e() {
        return this.f11193i;
    }

    public final C0.r f() {
        return this.f11185a;
    }

    public final u.C3309b g() {
        return this.f11196l;
    }

    public final java.util.concurrent.atomic.AtomicBoolean h() {
        return this.f11191g;
    }

    public final java.util.Map i() {
        return this.f11188d;
    }

    public final void j(G0.g database) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(database, "database");
        synchronized (this.f11199o) {
            if (this.f11192h) {
                android.util.Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            database.J("PRAGMA temp_store = MEMORY;");
            database.J("PRAGMA recursive_triggers='ON';");
            database.J("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            u(database);
            this.f11193i = database.T("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            this.f11192h = true;
            kotlin.Unit unit = kotlin.Unit.f27331a;
        }
    }

    public final void k(java.lang.String... tables) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tables, "tables");
        synchronized (this.f11196l) {
            try {
                for (java.util.Map.Entry entry : this.f11196l) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(entry, "(observer, wrapper)");
                    androidx.room.d.c cVar = (androidx.room.d.c) entry.getKey();
                    androidx.room.d.C0188d c0188d = (androidx.room.d.C0188d) entry.getValue();
                    if (!cVar.b()) {
                        c0188d.c(tables);
                    }
                }
                kotlin.Unit unit = kotlin.Unit.f27331a;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void m() {
        if (this.f11191g.compareAndSet(false, true)) {
            C0.c cVar = this.f11190f;
            if (cVar != null) {
                cVar.j();
            }
            this.f11185a.o().execute(this.f11200p);
        }
    }

    public void n(androidx.room.d.c observer) {
        androidx.room.d.C0188d c0188d;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.f11196l) {
            c0188d = (androidx.room.d.C0188d) this.f11196l.j(observer);
        }
        if (c0188d != null) {
            androidx.room.d.b bVar = this.f11194j;
            int[] a9 = c0188d.a();
            if (bVar.c(java.util.Arrays.copyOf(a9, a9.length))) {
                t();
            }
        }
    }

    public final void p(C0.c autoCloser) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f11190f = autoCloser;
        autoCloser.l(new java.lang.Runnable() { // from class: C0.m
            @Override // java.lang.Runnable
            public final void run() {
                androidx.room.d.this.l();
            }
        });
    }

    public final void q(android.content.Context context, java.lang.String name, android.content.Intent serviceIntent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        this.f11197m = new androidx.room.e(context, name, serviceIntent, this, this.f11185a.o());
    }

    public final void t() {
        if (this.f11185a.y()) {
            u(this.f11185a.n().R0());
        }
    }

    public final void u(G0.g database) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(database, "database");
        if (database.I1()) {
            return;
        }
        try {
            java.util.concurrent.locks.Lock l9 = this.f11185a.l();
            l9.lock();
            try {
                synchronized (this.f11198n) {
                    int[] a9 = this.f11194j.a();
                    if (a9 != null) {
                        f11183q.a(database);
                        try {
                            int length = a9.length;
                            int i9 = 0;
                            int i10 = 0;
                            while (i9 < length) {
                                int i11 = a9[i9];
                                int i12 = i10 + 1;
                                if (i11 == 1) {
                                    r(database, i10);
                                } else if (i11 == 2) {
                                    s(database, i10);
                                }
                                i9++;
                                i10 = i12;
                            }
                            database.F0();
                            database.b1();
                            kotlin.Unit unit = kotlin.Unit.f27331a;
                        } catch (java.lang.Throwable th) {
                            database.b1();
                            throw th;
                        }
                    }
                }
            } finally {
                l9.unlock();
            }
        } catch (android.database.sqlite.SQLiteException e9) {
            android.util.Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e9);
        } catch (java.lang.IllegalStateException e10) {
            android.util.Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e10);
        }
    }
}
