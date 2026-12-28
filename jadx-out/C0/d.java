package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class d implements C0.h, G0.h, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final G0.h f257a;

    /* renamed from: b, reason: collision with root package name */
    public final C0.c f258b;

    /* renamed from: c, reason: collision with root package name */
    private final C0.d.a f259c;

    public static final class a implements G0.g, java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final C0.c f260a;

        /* renamed from: C0.d$a$a, reason: collision with other inner class name */
        static final class C0013a extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0.d.a.C0013a f261b = new C0.d.a.C0013a();

            C0013a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.util.List invoke(G0.g obj) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.D();
            }
        }

        static final class b extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ java.lang.String f262b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(java.lang.String str) {
                super(1);
                this.f262b = str;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Object invoke(G0.g db) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
                db.J(this.f262b);
                return null;
            }
        }

        static final class c extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ java.lang.String f263b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ java.lang.Object[] f264c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(java.lang.String str, java.lang.Object[] objArr) {
                super(1);
                this.f263b = str;
                this.f264c = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Object invoke(G0.g db) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
                db.H0(this.f263b, this.f264c);
                return null;
            }
        }

        /* renamed from: C0.d$a$d, reason: collision with other inner class name */
        /* synthetic */ class C0014d extends G7.k implements kotlin.jvm.functions.Function1 {

            /* renamed from: a, reason: collision with root package name */
            public static final C0.d.a.C0014d f265a = new C0.d.a.C0014d();

            C0014d() {
                super(1, G0.g.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final java.lang.Boolean invoke(G0.g p02) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p02, "p0");
                return java.lang.Boolean.valueOf(p02.I1());
            }
        }

        static final class e extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0.d.a.e f266b = new C0.d.a.e();

            e() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Boolean invoke(G0.g db) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
                return java.lang.Boolean.valueOf(db.a2());
            }
        }

        static final class f extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0.d.a.f f267b = new C0.d.a.f();

            f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.String invoke(G0.g obj) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "obj");
                return obj.getPath();
            }
        }

        static final class g extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0.d.a.g f268b = new C0.d.a.g();

            g() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Object invoke(G0.g it) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
                return null;
            }
        }

        static final class h extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ java.lang.String f269b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f270c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ android.content.ContentValues f271d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ java.lang.String f272e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ java.lang.Object[] f273f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(java.lang.String str, int i9, android.content.ContentValues contentValues, java.lang.String str2, java.lang.Object[] objArr) {
                super(1);
                this.f269b = str;
                this.f270c = i9;
                this.f271d = contentValues;
                this.f272e = str2;
                this.f273f = objArr;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Integer invoke(G0.g db) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
                return java.lang.Integer.valueOf(db.J0(this.f269b, this.f270c, this.f271d, this.f272e, this.f273f));
            }
        }

        public a(C0.c autoCloser) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f260a = autoCloser;
        }

        @Override // G0.g
        public java.util.List D() {
            return (java.util.List) this.f260a.g(C0.d.a.C0013a.f261b);
        }

        @Override // G0.g
        public void F0() {
            kotlin.Unit unit;
            G0.g h9 = this.f260a.h();
            if (h9 != null) {
                h9.F0();
                unit = kotlin.Unit.f27331a;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new java.lang.IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // G0.g
        public void H0(java.lang.String sql, java.lang.Object[] bindArgs) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bindArgs, "bindArgs");
            this.f260a.g(new C0.d.a.c(sql, bindArgs));
        }

        @Override // G0.g
        public void I0() {
            try {
                this.f260a.j().I0();
            } catch (java.lang.Throwable th) {
                this.f260a.e();
                throw th;
            }
        }

        @Override // G0.g
        public boolean I1() {
            if (this.f260a.h() == null) {
                return false;
            }
            return ((java.lang.Boolean) this.f260a.g(C0.d.a.C0014d.f265a)).booleanValue();
        }

        @Override // G0.g
        public void J(java.lang.String sql) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
            this.f260a.g(new C0.d.a.b(sql));
        }

        @Override // G0.g
        public int J0(java.lang.String table, int i9, android.content.ContentValues values, java.lang.String str, java.lang.Object[] objArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(table, "table");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(values, "values");
            return ((java.lang.Number) this.f260a.g(new C0.d.a.h(table, i9, values, str, objArr))).intValue();
        }

        @Override // G0.g
        public G0.k T(java.lang.String sql) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
            return new C0.d.b(sql, this.f260a);
        }

        @Override // G0.g
        public android.database.Cursor U0(java.lang.String query) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new C0.d.c(this.f260a.j().U0(query), this.f260a);
            } catch (java.lang.Throwable th) {
                this.f260a.e();
                throw th;
            }
        }

        public final void a() {
            this.f260a.g(C0.d.a.g.f268b);
        }

        @Override // G0.g
        public boolean a2() {
            return ((java.lang.Boolean) this.f260a.g(C0.d.a.e.f266b)).booleanValue();
        }

        @Override // G0.g
        public void b1() {
            if (this.f260a.h() == null) {
                throw new java.lang.IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                G0.g h9 = this.f260a.h();
                kotlin.jvm.internal.Intrinsics.c(h9);
                h9.b1();
            } finally {
                this.f260a.e();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f260a.d();
        }

        @Override // G0.g
        public android.database.Cursor f2(G0.j query, android.os.CancellationSignal cancellationSignal) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new C0.d.c(this.f260a.j().f2(query, cancellationSignal), this.f260a);
            } catch (java.lang.Throwable th) {
                this.f260a.e();
                throw th;
            }
        }

        @Override // G0.g
        public java.lang.String getPath() {
            return (java.lang.String) this.f260a.g(C0.d.a.f.f267b);
        }

        @Override // G0.g
        public boolean isOpen() {
            G0.g h9 = this.f260a.h();
            if (h9 == null) {
                return false;
            }
            return h9.isOpen();
        }

        @Override // G0.g
        public android.database.Cursor j0(G0.j query) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(query, "query");
            try {
                return new C0.d.c(this.f260a.j().j0(query), this.f260a);
            } catch (java.lang.Throwable th) {
                this.f260a.e();
                throw th;
            }
        }

        @Override // G0.g
        public void v() {
            try {
                this.f260a.j().v();
            } catch (java.lang.Throwable th) {
                this.f260a.e();
                throw th;
            }
        }
    }

    private static final class c implements android.database.Cursor, java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final android.database.Cursor f281a;

        /* renamed from: b, reason: collision with root package name */
        private final C0.c f282b;

        public c(android.database.Cursor delegate, C0.c autoCloser) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f281a = delegate;
            this.f282b = autoCloser;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f281a.close();
            this.f282b.e();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i9, android.database.CharArrayBuffer charArrayBuffer) {
            this.f281a.copyStringToBuffer(i9, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f281a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i9) {
            return this.f281a.getBlob(i9);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f281a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(java.lang.String str) {
            return this.f281a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(java.lang.String str) {
            return this.f281a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public java.lang.String getColumnName(int i9) {
            return this.f281a.getColumnName(i9);
        }

        @Override // android.database.Cursor
        public java.lang.String[] getColumnNames() {
            return this.f281a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f281a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i9) {
            return this.f281a.getDouble(i9);
        }

        @Override // android.database.Cursor
        public android.os.Bundle getExtras() {
            return this.f281a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i9) {
            return this.f281a.getFloat(i9);
        }

        @Override // android.database.Cursor
        public int getInt(int i9) {
            return this.f281a.getInt(i9);
        }

        @Override // android.database.Cursor
        public long getLong(int i9) {
            return this.f281a.getLong(i9);
        }

        @Override // android.database.Cursor
        public android.net.Uri getNotificationUri() {
            return G0.c.a(this.f281a);
        }

        @Override // android.database.Cursor
        public java.util.List getNotificationUris() {
            return G0.f.a(this.f281a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f281a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i9) {
            return this.f281a.getShort(i9);
        }

        @Override // android.database.Cursor
        public java.lang.String getString(int i9) {
            return this.f281a.getString(i9);
        }

        @Override // android.database.Cursor
        public int getType(int i9) {
            return this.f281a.getType(i9);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f281a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f281a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f281a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f281a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f281a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f281a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i9) {
            return this.f281a.isNull(i9);
        }

        @Override // android.database.Cursor
        public boolean move(int i9) {
            return this.f281a.move(i9);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f281a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f281a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f281a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i9) {
            return this.f281a.moveToPosition(i9);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f281a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(android.database.ContentObserver contentObserver) {
            this.f281a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(android.database.DataSetObserver dataSetObserver) {
            this.f281a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f281a.requery();
        }

        @Override // android.database.Cursor
        public android.os.Bundle respond(android.os.Bundle bundle) {
            return this.f281a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(android.os.Bundle extras) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extras, "extras");
            G0.e.a(this.f281a, extras);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(android.content.ContentResolver contentResolver, android.net.Uri uri) {
            this.f281a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void setNotificationUris(android.content.ContentResolver cr, java.util.List uris) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cr, "cr");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uris, "uris");
            G0.f.b(this.f281a, cr, uris);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(android.database.ContentObserver contentObserver) {
            this.f281a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(android.database.DataSetObserver dataSetObserver) {
            this.f281a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public d(G0.h delegate, C0.c autoCloser) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f257a = delegate;
        this.f258b = autoCloser;
        autoCloser.k(a());
        this.f259c = new C0.d.a(autoCloser);
    }

    @Override // G0.h
    public G0.g R0() {
        this.f259c.a();
        return this.f259c;
    }

    @Override // C0.h
    public G0.h a() {
        return this.f257a;
    }

    @Override // G0.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f259c.close();
    }

    @Override // G0.h
    public java.lang.String getDatabaseName() {
        return this.f257a.getDatabaseName();
    }

    @Override // G0.h
    public void setWriteAheadLoggingEnabled(boolean z9) {
        this.f257a.setWriteAheadLoggingEnabled(z9);
    }

    private static final class b implements G0.k, java.lang.AutoCloseable {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f274a;

        /* renamed from: b, reason: collision with root package name */
        private final C0.c f275b;

        /* renamed from: c, reason: collision with root package name */
        private final java.util.ArrayList f276c;

        static final class a extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0.d.b.a f277b = new C0.d.b.a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Long invoke(G0.k obj) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "obj");
                return java.lang.Long.valueOf(obj.x2());
            }
        }

        /* renamed from: C0.d$b$b, reason: collision with other inner class name */
        static final class C0015b extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.functions.Function1 f279c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0015b(kotlin.jvm.functions.Function1 function1) {
                super(1);
                this.f279c = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Object invoke(G0.g db) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
                G0.k T8 = db.T(C0.d.b.this.f274a);
                C0.d.b.this.c(T8);
                return this.f279c.invoke(T8);
            }
        }

        static final class c extends G7.n implements kotlin.jvm.functions.Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0.d.b.c f280b = new C0.d.b.c();

            c() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final java.lang.Integer invoke(G0.k obj) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "obj");
                return java.lang.Integer.valueOf(obj.R());
            }
        }

        public b(java.lang.String sql, C0.c autoCloser) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
            this.f274a = sql;
            this.f275b = autoCloser;
            this.f276c = new java.util.ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void c(G0.k kVar) {
            java.util.ArrayList arrayList = this.f276c;
            int size = arrayList.size();
            int i9 = 0;
            int i10 = 0;
            while (i10 < size) {
                arrayList.get(i10);
                i10++;
                int i11 = i9 + 1;
                if (i9 < 0) {
                    kotlin.collections.CollectionsKt.u();
                }
                java.lang.Object obj = this.f276c.get(i9);
                if (obj == null) {
                    kVar.y1(i11);
                } else if (obj instanceof java.lang.Long) {
                    kVar.D0(i11, ((java.lang.Number) obj).longValue());
                } else if (obj instanceof java.lang.Double) {
                    kVar.g0(i11, ((java.lang.Number) obj).doubleValue());
                } else if (obj instanceof java.lang.String) {
                    kVar.K(i11, (java.lang.String) obj);
                } else if (obj instanceof byte[]) {
                    kVar.K0(i11, (byte[]) obj);
                }
                i9 = i11;
            }
        }

        private final java.lang.Object d(kotlin.jvm.functions.Function1 function1) {
            return this.f275b.g(new C0.d.b.C0015b(function1));
        }

        private final void e(int i9, java.lang.Object obj) {
            int size;
            int i10 = i9 - 1;
            if (i10 >= this.f276c.size() && (size = this.f276c.size()) <= i10) {
                while (true) {
                    this.f276c.add(null);
                    if (size == i10) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.f276c.set(i10, obj);
        }

        @Override // G0.i
        public void D0(int i9, long j9) {
            e(i9, java.lang.Long.valueOf(j9));
        }

        @Override // G0.i
        public void K(int i9, java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            e(i9, value);
        }

        @Override // G0.i
        public void K0(int i9, byte[] value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            e(i9, value);
        }

        @Override // G0.k
        public int R() {
            return ((java.lang.Number) d(C0.d.b.c.f280b)).intValue();
        }

        @Override // G0.i
        public void g0(int i9, double d9) {
            e(i9, java.lang.Double.valueOf(d9));
        }

        @Override // G0.k
        public long x2() {
            return ((java.lang.Number) d(C0.d.b.a.f277b)).longValue();
        }

        @Override // G0.i
        public void y1(int i9) {
            e(i9, null);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
