package H0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c implements G0.g, java.lang.AutoCloseable {

    /* renamed from: b, reason: collision with root package name */
    public static final H0.c.a f1340b = new H0.c.a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String[] f1341c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String[] f1342d = new java.lang.String[0];

    /* renamed from: a, reason: collision with root package name */
    private final android.database.sqlite.SQLiteDatabase f1343a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends G7.n implements F7.o {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ G0.j f1344b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(G0.j jVar) {
            super(4);
            this.f1344b = jVar;
        }

        @Override // F7.o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final android.database.sqlite.SQLiteCursor f(android.database.sqlite.SQLiteDatabase sQLiteDatabase, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, java.lang.String str, android.database.sqlite.SQLiteQuery sQLiteQuery) {
            G0.j jVar = this.f1344b;
            kotlin.jvm.internal.Intrinsics.c(sQLiteQuery);
            jVar.b(new H0.g(sQLiteQuery));
            return new android.database.sqlite.SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public c(android.database.sqlite.SQLiteDatabase delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f1343a = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.database.Cursor d(F7.o tmp0, android.database.sqlite.SQLiteDatabase sQLiteDatabase, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, java.lang.String str, android.database.sqlite.SQLiteQuery sQLiteQuery) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        return (android.database.Cursor) tmp0.f(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.database.Cursor e(G0.j query, android.database.sqlite.SQLiteDatabase sQLiteDatabase, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, java.lang.String str, android.database.sqlite.SQLiteQuery sQLiteQuery) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "$query");
        kotlin.jvm.internal.Intrinsics.c(sQLiteQuery);
        query.b(new H0.g(sQLiteQuery));
        return new android.database.sqlite.SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // G0.g
    public java.util.List D() {
        return this.f1343a.getAttachedDbs();
    }

    @Override // G0.g
    public void F0() {
        this.f1343a.setTransactionSuccessful();
    }

    @Override // G0.g
    public void H0(java.lang.String sql, java.lang.Object[] bindArgs) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
        this.f1343a.execSQL(sql, bindArgs);
    }

    @Override // G0.g
    public void I0() {
        this.f1343a.beginTransactionNonExclusive();
    }

    @Override // G0.g
    public boolean I1() {
        return this.f1343a.inTransaction();
    }

    @Override // G0.g
    public void J(java.lang.String sql) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
        this.f1343a.execSQL(sql);
    }

    @Override // G0.g
    public int J0(java.lang.String table, int i9, android.content.ContentValues values, java.lang.String str, java.lang.Object[] objArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(table, "table");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(values, "values");
        if (values.size() == 0) {
            throw new java.lang.IllegalArgumentException("Empty values");
        }
        int size = values.size();
        int length = objArr == null ? size : objArr.length + size;
        java.lang.Object[] objArr2 = new java.lang.Object[length];
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("UPDATE ");
        sb.append(f1341c[i9]);
        sb.append(table);
        sb.append(" SET ");
        int i10 = 0;
        for (java.lang.String str2 : values.keySet()) {
            sb.append(i10 > 0 ? "," : "");
            sb.append(str2);
            objArr2[i10] = values.get(str2);
            sb.append("=?");
            i10++;
        }
        if (objArr != null) {
            for (int i11 = size; i11 < length; i11++) {
                objArr2[i11] = objArr[i11 - size];
            }
        }
        if (!android.text.TextUtils.isEmpty(str)) {
            sb.append(" WHERE ");
            sb.append(str);
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        G0.k T8 = T(sb2);
        G0.a.f1077c.b(T8, objArr2);
        return T8.R();
    }

    @Override // G0.g
    public G0.k T(java.lang.String sql) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
        android.database.sqlite.SQLiteStatement compileStatement = this.f1343a.compileStatement(sql);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(compileStatement, "delegate.compileStatement(sql)");
        return new H0.h(compileStatement);
    }

    @Override // G0.g
    public android.database.Cursor U0(java.lang.String query) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
        return j0(new G0.a(query));
    }

    @Override // G0.g
    public boolean a2() {
        return G0.b.b(this.f1343a);
    }

    @Override // G0.g
    public void b1() {
        this.f1343a.endTransaction();
    }

    public final boolean c(android.database.sqlite.SQLiteDatabase sqLiteDatabase) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        return kotlin.jvm.internal.Intrinsics.a(this.f1343a, sqLiteDatabase);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1343a.close();
    }

    @Override // G0.g
    public android.database.Cursor f2(final G0.j query, android.os.CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
        android.database.sqlite.SQLiteDatabase sQLiteDatabase = this.f1343a;
        java.lang.String a9 = query.a();
        java.lang.String[] strArr = f1342d;
        kotlin.jvm.internal.Intrinsics.c(cancellationSignal);
        return G0.b.c(sQLiteDatabase, a9, strArr, null, cancellationSignal, new android.database.sqlite.SQLiteDatabase.CursorFactory() { // from class: H0.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final android.database.Cursor newCursor(android.database.sqlite.SQLiteDatabase sQLiteDatabase2, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, java.lang.String str, android.database.sqlite.SQLiteQuery sQLiteQuery) {
                android.database.Cursor e9;
                e9 = H0.c.e(G0.j.this, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
                return e9;
            }
        });
    }

    @Override // G0.g
    public java.lang.String getPath() {
        return this.f1343a.getPath();
    }

    @Override // G0.g
    public boolean isOpen() {
        return this.f1343a.isOpen();
    }

    @Override // G0.g
    public android.database.Cursor j0(G0.j query) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
        final H0.c.b bVar = new H0.c.b(query);
        android.database.Cursor rawQueryWithFactory = this.f1343a.rawQueryWithFactory(new android.database.sqlite.SQLiteDatabase.CursorFactory() { // from class: H0.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final android.database.Cursor newCursor(android.database.sqlite.SQLiteDatabase sQLiteDatabase, android.database.sqlite.SQLiteCursorDriver sQLiteCursorDriver, java.lang.String str, android.database.sqlite.SQLiteQuery sQLiteQuery) {
                android.database.Cursor d9;
                d9 = H0.c.d(F7.o.this, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                return d9;
            }
        }, query.a(), f1342d, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    @Override // G0.g
    public void v() {
        this.f1343a.beginTransaction();
    }
}
