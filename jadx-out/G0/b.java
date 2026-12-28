package G0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final G0.b f1080a = new G0.b();

    private b() {
    }

    public static final boolean a(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        return android.database.sqlite.SQLiteDatabase.deleteDatabase(file);
    }

    public static final boolean b(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    public static final android.database.Cursor c(android.database.sqlite.SQLiteDatabase sQLiteDatabase, java.lang.String sql, java.lang.String[] selectionArgs, java.lang.String str, android.os.CancellationSignal cancellationSignal, android.database.sqlite.SQLiteDatabase.CursorFactory cursorFactory) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sql, "sql");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(selectionArgs, "selectionArgs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cancellationSignal, "cancellationSignal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cursorFactory, "cursorFactory");
        android.database.Cursor rawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, sql, selectionArgs, str, cancellationSignal);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(rawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
        return rawQueryWithFactory;
    }

    public static final void d(android.database.sqlite.SQLiteOpenHelper sQLiteOpenHelper, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sQLiteOpenHelper, "sQLiteOpenHelper");
        sQLiteOpenHelper.setWriteAheadLoggingEnabled(z9);
    }
}
