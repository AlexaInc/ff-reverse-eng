package H0;

import G0.h;
import G7.n;
import H0.d;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s7.i;
import s7.j;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements G0.h, AutoCloseable {

    /* renamed from: h, reason: collision with root package name */
    public static final a f851h = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Context f852a;

    /* renamed from: b, reason: collision with root package name */
    private final String f853b;

    /* renamed from: c, reason: collision with root package name */
    private final h.a f854c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f855d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f856e;

    /* renamed from: f, reason: collision with root package name */
    private final i f857f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f858g;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* renamed from: a, reason: collision with root package name */
        private H0.c f859a;

        public b(H0.c cVar) {
            this.f859a = cVar;
        }

        public final H0.c a() {
            return this.f859a;
        }

        public final void b(H0.c cVar) {
            this.f859a = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c extends SQLiteOpenHelper implements AutoCloseable {

        /* renamed from: h, reason: collision with root package name */
        public static final C0022c f860h = new C0022c(null);

        /* renamed from: a, reason: collision with root package name */
        private final Context f861a;

        /* renamed from: b, reason: collision with root package name */
        private final b f862b;

        /* renamed from: c, reason: collision with root package name */
        private final h.a f863c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f864d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f865e;

        /* renamed from: f, reason: collision with root package name */
        private final I0.a f866f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f867g;

        private static final class a extends RuntimeException {

            /* renamed from: a, reason: collision with root package name */
            private final b f868a;

            /* renamed from: b, reason: collision with root package name */
            private final Throwable f869b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, Throwable th) {
                super(th);
                Intrinsics.checkNotNullParameter(bVar, "callbackName");
                Intrinsics.checkNotNullParameter(th, "cause");
                this.f868a = bVar;
                this.f869b = th;
            }

            public final b a() {
                return this.f868a;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.f869b;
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
        public static final class C0022c {
            public /* synthetic */ C0022c(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final H0.c a(b bVar, SQLiteDatabase sQLiteDatabase) {
                Intrinsics.checkNotNullParameter(bVar, "refHolder");
                Intrinsics.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
                H0.c a5 = bVar.a();
                if (a5 != null && a5.c(sQLiteDatabase)) {
                    return a5;
                }
                H0.c cVar = new H0.c(sQLiteDatabase);
                bVar.b(cVar);
                return cVar;
            }

            private C0022c() {
            }
        }

        /* renamed from: H0.d$c$d, reason: collision with other inner class name */
        public /* synthetic */ class C0023d {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f876a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f876a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, final b bVar, final h.a aVar, boolean z5) {
            super(context, str, null, aVar.f754a, new DatabaseErrorHandler() { // from class: H0.e
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    d.c.b(h.a.this, bVar, sQLiteDatabase);
                }
            });
            String str2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(bVar, "dbRef");
            Intrinsics.checkNotNullParameter(aVar, "callback");
            this.f861a = context;
            this.f862b = bVar;
            this.f863c = aVar;
            this.f864d = z5;
            if (str == null) {
                str2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str2, "randomUUID().toString()");
            } else {
                str2 = str;
            }
            this.f866f = new I0.a(str2, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(h.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            Intrinsics.checkNotNullParameter(aVar, "$callback");
            Intrinsics.checkNotNullParameter(bVar, "$dbRef");
            C0022c c0022c = f860h;
            Intrinsics.checkNotNullExpressionValue(sQLiteDatabase, "dbObj");
            aVar.c(c0022c.a(bVar, sQLiteDatabase));
        }

        private final SQLiteDatabase e(boolean z5) {
            if (z5) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                Intrinsics.checkNotNullExpressionValue(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            Intrinsics.checkNotNullExpressionValue(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        private final SQLiteDatabase f(boolean z5) {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z6 = this.f867g;
            if (databaseName != null && !z6 && (parentFile = this.f861a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return e(z5);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return e(z5);
                } catch (Throwable th) {
                    super.close();
                    if (th instanceof a) {
                        a aVar = th;
                        Throwable cause = aVar.getCause();
                        int i5 = C0023d.f876a[aVar.a().ordinal()];
                        if (i5 == 1) {
                            throw cause;
                        }
                        if (i5 == 2) {
                            throw cause;
                        }
                        if (i5 == 3) {
                            throw cause;
                        }
                        if (i5 == 4) {
                            throw cause;
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                    } else {
                        if (!(th instanceof SQLiteException)) {
                            throw th;
                        }
                        if (databaseName == null || !this.f864d) {
                            throw th;
                        }
                    }
                    this.f861a.deleteDatabase(databaseName);
                    try {
                        return e(z5);
                    } catch (a e5) {
                        throw e5.getCause();
                    }
                }
            }
        }

        public final G0.g c(boolean z5) {
            G0.g d5;
            try {
                this.f866f.b((this.f867g || getDatabaseName() == null) ? false : true);
                this.f865e = false;
                SQLiteDatabase f5 = f(z5);
                if (this.f865e) {
                    close();
                    d5 = c(z5);
                } else {
                    d5 = d(f5);
                }
                this.f866f.d();
                return d5;
            } catch (Throwable th) {
                this.f866f.d();
                throw th;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                I0.a.c(this.f866f, false, 1, null);
                super.close();
                this.f862b.b(null);
                this.f867g = false;
            } finally {
                this.f866f.d();
            }
        }

        public final H0.c d(SQLiteDatabase sQLiteDatabase) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
            return f860h.a(this.f862b, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
            if (!this.f865e && this.f863c.f754a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                this.f863c.b(d(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
            try {
                this.f863c.d(d(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
            this.f865e = true;
            try {
                this.f863c.e(d(sQLiteDatabase), i5, i6);
            } catch (Throwable th) {
                throw new a(b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "db");
            if (!this.f865e) {
                try {
                    this.f863c.f(d(sQLiteDatabase));
                } catch (Throwable th) {
                    throw new a(b.ON_OPEN, th);
                }
            }
            this.f867g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i5, int i6) {
            Intrinsics.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
            this.f865e = true;
            try {
                this.f863c.g(d(sQLiteDatabase), i5, i6);
            } catch (Throwable th) {
                throw new a(b.ON_UPGRADE, th);
            }
        }
    }

    /* renamed from: H0.d$d, reason: collision with other inner class name */
    static final class C0024d extends n implements Function0 {
        C0024d() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            c cVar;
            if (Build.VERSION.SDK_INT < 23 || d.this.f853b == null || !d.this.f855d) {
                cVar = new c(d.this.f852a, d.this.f853b, new b(null), d.this.f854c, d.this.f856e);
            } else {
                cVar = new c(d.this.f852a, new File(G0.d.a(d.this.f852a), d.this.f853b).getAbsolutePath(), new b(null), d.this.f854c, d.this.f856e);
            }
            G0.b.d(cVar, d.this.f858g);
            return cVar;
        }
    }

    public d(Context context, String str, h.a aVar, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, "callback");
        this.f852a = context;
        this.f853b = str;
        this.f854c = aVar;
        this.f855d = z5;
        this.f856e = z6;
        this.f857f = j.a(new C0024d());
    }

    private final c g() {
        return (c) this.f857f.getValue();
    }

    @Override // G0.h
    public G0.g R0() {
        return g().c(true);
    }

    @Override // G0.h, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f857f.isInitialized()) {
            g().close();
        }
    }

    @Override // G0.h
    public String getDatabaseName() {
        return this.f853b;
    }

    @Override // G0.h
    public void setWriteAheadLoggingEnabled(boolean z5) {
        if (this.f857f.isInitialized()) {
            G0.b.d(g(), z5);
        }
        this.f858g = z5;
    }
}
