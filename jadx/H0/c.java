package H0;

import F7.o;
import G0.j;
import G0.k;
import G7.n;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements G0.g, AutoCloseable {

    /* renamed from: b, reason: collision with root package name */
    public static final a f846b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f847c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f848d = new String[0];

    /* renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f849a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends n implements o {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f850b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j jVar) {
            super(4);
            this.f850b = jVar;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SQLiteCursor f(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            j jVar = this.f850b;
            Intrinsics.c(sQLiteQuery);
            jVar.b(new g(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public c(SQLiteDatabase sQLiteDatabase) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "delegate");
        this.f849a = sQLiteDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor d(o oVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(oVar, "$tmp0");
        return (Cursor) oVar.f(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor e(j jVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        Intrinsics.checkNotNullParameter(jVar, "$query");
        Intrinsics.c(sQLiteQuery);
        jVar.b(new g(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // G0.g
    public List D() {
        return this.f849a.getAttachedDbs();
    }

    @Override // G0.g
    public void F0() {
        this.f849a.setTransactionSuccessful();
    }

    @Override // G0.g
    public void H0(String str, Object[] objArr) {
        Intrinsics.checkNotNullParameter(str, "sql");
        Intrinsics.checkNotNullParameter(objArr, "bindArgs");
        this.f849a.execSQL(str, objArr);
    }

    @Override // G0.g
    public void I0() {
        this.f849a.beginTransactionNonExclusive();
    }

    @Override // G0.g
    public boolean I1() {
        return this.f849a.inTransaction();
    }

    @Override // G0.g
    public void J(String str) {
        Intrinsics.checkNotNullParameter(str, "sql");
        this.f849a.execSQL(str);
    }

    @Override // G0.g
    public int J0(String str, int i5, ContentValues contentValues, String str2, Object[] objArr) {
        Intrinsics.checkNotNullParameter(str, "table");
        Intrinsics.checkNotNullParameter(contentValues, "values");
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(f847c[i5]);
        sb.append(str);
        sb.append(" SET ");
        int i6 = 0;
        for (String str3 : contentValues.keySet()) {
            sb.append(i6 > 0 ? "," : "");
            sb.append(str3);
            objArr2[i6] = contentValues.get(str3);
            sb.append("=?");
            i6++;
        }
        if (objArr != null) {
            for (int i7 = size; i7 < length; i7++) {
                objArr2[i7] = objArr[i7 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        k T5 = T(sb2);
        G0.a.f745c.b(T5, objArr2);
        return T5.R();
    }

    @Override // G0.g
    public k T(String str) {
        Intrinsics.checkNotNullParameter(str, "sql");
        SQLiteStatement compileStatement = this.f849a.compileStatement(str);
        Intrinsics.checkNotNullExpressionValue(compileStatement, "delegate.compileStatement(sql)");
        return new h(compileStatement);
    }

    @Override // G0.g
    public Cursor U0(String str) {
        Intrinsics.checkNotNullParameter(str, "query");
        return j0(new G0.a(str));
    }

    @Override // G0.g
    public boolean a2() {
        return G0.b.b(this.f849a);
    }

    @Override // G0.g
    public void b1() {
        this.f849a.endTransaction();
    }

    public final boolean c(SQLiteDatabase sQLiteDatabase) {
        Intrinsics.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
        return Intrinsics.a(this.f849a, sQLiteDatabase);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f849a.close();
    }

    @Override // G0.g
    public Cursor f2(final j jVar, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(jVar, "query");
        SQLiteDatabase sQLiteDatabase = this.f849a;
        String a5 = jVar.a();
        String[] strArr = f848d;
        Intrinsics.c(cancellationSignal);
        return G0.b.c(sQLiteDatabase, a5, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: H0.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                Cursor e5;
                e5 = c.e(j.this, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
                return e5;
            }
        });
    }

    @Override // G0.g
    public String getPath() {
        return this.f849a.getPath();
    }

    @Override // G0.g
    public boolean isOpen() {
        return this.f849a.isOpen();
    }

    @Override // G0.g
    public Cursor j0(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "query");
        final b bVar = new b(jVar);
        Cursor rawQueryWithFactory = this.f849a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: H0.b
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                Cursor d5;
                d5 = c.d(bVar, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                return d5;
            }
        }, jVar.a(), f848d, null);
        Intrinsics.checkNotNullExpressionValue(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    @Override // G0.g
    public void v() {
        this.f849a.beginTransaction();
    }
}
