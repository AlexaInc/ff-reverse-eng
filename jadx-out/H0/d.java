package H0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements G0.h, java.lang.AutoCloseable {

    /* renamed from: h, reason: collision with root package name */
    public static final H0.d.a f1345h = new H0.d.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f1346a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f1347b;

    /* renamed from: c, reason: collision with root package name */
    private final G0.h.a f1348c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1349d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f1350e;

    /* renamed from: f, reason: collision with root package name */
    private final s7.InterfaceC3236i f1351f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1352g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* renamed from: a, reason: collision with root package name */
        private H0.c f1353a;

        public b(H0.c cVar) {
            this.f1353a = cVar;
        }

        public final H0.c a() {
            return this.f1353a;
        }

        public final void b(H0.c cVar) {
            this.f1353a = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends android.database.sqlite.SQLiteOpenHelper implements java.lang.AutoCloseable {

        /* renamed from: h, reason: collision with root package name */
        public static final H0.d.c.C0028c f1354h = new H0.d.c.C0028c(null);

        /* renamed from: a, reason: collision with root package name */
        private final android.content.Context f1355a;

        /* renamed from: b, reason: collision with root package name */
        private final H0.d.b f1356b;

        /* renamed from: c, reason: collision with root package name */
        private final G0.h.a f1357c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f1358d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f1359e;

        /* renamed from: f, reason: collision with root package name */
        private final I0.a f1360f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f1361g;

        private static final class a extends java.lang.RuntimeException {

            /* renamed from: a, reason: collision with root package name */
            private final H0.d.c.b f1362a;

            /* renamed from: b, reason: collision with root package name */
            private final java.lang.Throwable f1363b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(H0.d.c.b callbackName, java.lang.Throwable cause) {
                super(cause);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callbackName, "callbackName");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cause, "cause");
                this.f1362a = callbackName;
                this.f1363b = cause;
            }

            public final H0.d.c.b a() {
                return this.f1362a;
            }

            @Override // java.lang.Throwable
            public java.lang.Throwable getCause() {
                return this.f1363b;
            }
        }

        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* renamed from: H0.d$c$c, reason: collision with other inner class name */
        public static final class C0028c {
            public /* synthetic */ C0028c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final H0.c a(H0.d.b refHolder, android.database.sqlite.SQLiteDatabase sqLiteDatabase) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(refHolder, "refHolder");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
                H0.c a9 = refHolder.a();
                if (a9 != null && a9.c(sqLiteDatabase)) {
                    return a9;
                }
                H0.c cVar = new H0.c(sqLiteDatabase);
                refHolder.b(cVar);
                return cVar;
            }

            private C0028c() {
            }
        }

        /* renamed from: H0.d$c$d, reason: collision with other inner class name */
        public /* synthetic */ class C0029d {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f1370a;

            static {
                int[] iArr = new int[H0.d.c.b.values().length];
                try {
                    iArr[H0.d.c.b.ON_CONFIGURE.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[H0.d.c.b.ON_CREATE.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[H0.d.c.b.ON_UPGRADE.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[H0.d.c.b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                try {
                    iArr[H0.d.c.b.ON_OPEN.ordinal()] = 5;
                } catch (java.lang.NoSuchFieldError unused5) {
                }
                f1370a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(android.content.Context context, java.lang.String str, final H0.d.b dbRef, final G0.h.a callback, boolean z9) {
            super(context, str, null, callback.f1086a, new android.database.DatabaseErrorHandler() { // from class: H0.e
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                    H0.d.c.b(G0.h.a.this, dbRef, sQLiteDatabase);
                }
            });
            java.lang.String str2;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dbRef, "dbRef");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            this.f1355a = context;
            this.f1356b = dbRef;
            this.f1357c = callback;
            this.f1358d = z9;
            if (str == null) {
                str2 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "randomUUID().toString()");
            } else {
                str2 = str;
            }
            this.f1360f = new I0.a(str2, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(G0.h.a callback, H0.d.b dbRef, android.database.sqlite.SQLiteDatabase dbObj) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "$callback");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dbRef, "$dbRef");
            H0.d.c.C0028c c0028c = f1354h;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(dbObj, "dbObj");
            callback.c(c0028c.a(dbRef, dbObj));
        }

        private final android.database.sqlite.SQLiteDatabase e(boolean z9) {
            if (z9) {
                android.database.sqlite.SQLiteDatabase writableDatabase = super.getWritableDatabase();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            android.database.sqlite.SQLiteDatabase readableDatabase = super.getReadableDatabase();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        private final android.database.sqlite.SQLiteDatabase f(boolean z9) {
            java.io.File parentFile;
            java.lang.String databaseName = getDatabaseName();
            boolean z10 = this.f1361g;
            if (databaseName != null && !z10 && (parentFile = this.f1355a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    android.util.Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return e(z9);
            } catch (java.lang.Throwable unused) {
                super.close();
                try {
                    java.lang.Thread.sleep(500L);
                } catch (java.lang.InterruptedException unused2) {
                }
                try {
                    return e(z9);
                } catch (java.lang.Throwable th) {
                    super.close();
                    if (th instanceof H0.d.c.a) {
                        H0.d.c.a aVar = th;
                        java.lang.Throwable cause = aVar.getCause();
                        int i9 = H0.d.c.C0029d.f1370a[aVar.a().ordinal()];
                        if (i9 == 1) {
                            throw cause;
                        }
                        if (i9 == 2) {
                            throw cause;
                        }
                        if (i9 == 3) {
                            throw cause;
                        }
                        if (i9 == 4) {
                            throw cause;
                        }
                        if (!(cause instanceof android.database.sqlite.SQLiteException)) {
                            throw cause;
                        }
                    } else {
                        if (!(th instanceof android.database.sqlite.SQLiteException)) {
                            throw th;
                        }
                        if (databaseName == null || !this.f1358d) {
                            throw th;
                        }
                    }
                    this.f1355a.deleteDatabase(databaseName);
                    try {
                        return e(z9);
                    } catch (H0.d.c.a e9) {
                        throw e9.getCause();
                    }
                }
            }
        }

        public final G0.g c(boolean z9) {
            G0.g d9;
            try {
                this.f1360f.b((this.f1361g || getDatabaseName() == null) ? false : true);
                this.f1359e = false;
                android.database.sqlite.SQLiteDatabase f9 = f(z9);
                if (this.f1359e) {
                    close();
                    d9 = c(z9);
                } else {
                    d9 = d(f9);
                }
                this.f1360f.d();
                return d9;
            } catch (java.lang.Throwable th) {
                this.f1360f.d();
                throw th;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                I0.a.c(this.f1360f, false, 1, null);
                super.close();
                this.f1356b.b(null);
                this.f1361g = false;
            } finally {
                this.f1360f.d();
            }
        }

        public final H0.c d(android.database.sqlite.SQLiteDatabase sqLiteDatabase) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            return f1354h.a(this.f1356b, sqLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(android.database.sqlite.SQLiteDatabase db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
            if (!this.f1359e && this.f1357c.f1086a != db.getVersion()) {
                db.setMaxSqlCacheSize(1);
            }
            try {
                this.f1357c.b(d(db));
            } catch (java.lang.Throwable th) {
                throw new H0.d.c.a(H0.d.c.b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(android.database.sqlite.SQLiteDatabase sqLiteDatabase) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            try {
                this.f1357c.d(d(sqLiteDatabase));
            } catch (java.lang.Throwable th) {
                throw new H0.d.c.a(H0.d.c.b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(android.database.sqlite.SQLiteDatabase db, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
            this.f1359e = true;
            try {
                this.f1357c.e(d(db), i9, i10);
            } catch (java.lang.Throwable th) {
                throw new H0.d.c.a(H0.d.c.b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(android.database.sqlite.SQLiteDatabase db) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
            if (!this.f1359e) {
                try {
                    this.f1357c.f(d(db));
                } catch (java.lang.Throwable th) {
                    throw new H0.d.c.a(H0.d.c.b.ON_OPEN, th);
                }
            }
            this.f1361g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(android.database.sqlite.SQLiteDatabase sqLiteDatabase, int i9, int i10) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
            this.f1359e = true;
            try {
                this.f1357c.g(d(sqLiteDatabase), i9, i10);
            } catch (java.lang.Throwable th) {
                throw new H0.d.c.a(H0.d.c.b.ON_UPGRADE, th);
            }
        }
    }

    /* renamed from: H0.d$d, reason: collision with other inner class name */
    static final class C0030d extends G7.n implements kotlin.jvm.functions.Function0 {
        C0030d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final H0.d.c invoke() {
            H0.d.c cVar;
            if (android.os.Build.VERSION.SDK_INT < 23 || H0.d.this.f1347b == null || !H0.d.this.f1349d) {
                cVar = new H0.d.c(H0.d.this.f1346a, H0.d.this.f1347b, new H0.d.b(null), H0.d.this.f1348c, H0.d.this.f1350e);
            } else {
                cVar = new H0.d.c(H0.d.this.f1346a, new java.io.File(G0.d.a(H0.d.this.f1346a), H0.d.this.f1347b).getAbsolutePath(), new H0.d.b(null), H0.d.this.f1348c, H0.d.this.f1350e);
            }
            G0.b.d(cVar, H0.d.this.f1352g);
            return cVar;
        }
    }

    public d(android.content.Context context, java.lang.String str, G0.h.a callback, boolean z9, boolean z10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
        this.f1346a = context;
        this.f1347b = str;
        this.f1348c = callback;
        this.f1349d = z9;
        this.f1350e = z10;
        this.f1351f = s7.AbstractC3237j.a(new H0.d.C0030d());
    }

    private final H0.d.c g() {
        return (H0.d.c) this.f1351f.getValue();
    }

    @Override // G0.h
    public G0.g R0() {
        return g().c(true);
    }

    @Override // G0.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f1351f.isInitialized()) {
            g().close();
        }
    }

    @Override // G0.h
    public java.lang.String getDatabaseName() {
        return this.f1347b;
    }

    @Override // G0.h
    public void setWriteAheadLoggingEnabled(boolean z9) {
        if (this.f1351f.isInitialized()) {
            G0.b.d(g(), z9);
        }
        this.f1352g = z9;
    }
}
