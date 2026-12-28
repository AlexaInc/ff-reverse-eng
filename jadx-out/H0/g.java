package H0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g implements G0.i, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final android.database.sqlite.SQLiteProgram f1374a;

    public g(android.database.sqlite.SQLiteProgram delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f1374a = delegate;
    }

    @Override // G0.i
    public void D0(int i9, long j9) {
        this.f1374a.bindLong(i9, j9);
    }

    @Override // G0.i
    public void K(int i9, java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.f1374a.bindString(i9, value);
    }

    @Override // G0.i
    public void K0(int i9, byte[] value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.f1374a.bindBlob(i9, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f1374a.close();
    }

    @Override // G0.i
    public void g0(int i9, double d9) {
        this.f1374a.bindDouble(i9, d9);
    }

    @Override // G0.i
    public void y1(int i9) {
        this.f1374a.bindNull(i9);
    }
}
