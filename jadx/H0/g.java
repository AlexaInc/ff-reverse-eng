package H0;

import G0.i;
import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class g implements i, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f880a;

    public g(SQLiteProgram sQLiteProgram) {
        Intrinsics.checkNotNullParameter(sQLiteProgram, "delegate");
        this.f880a = sQLiteProgram;
    }

    @Override // G0.i
    public void D0(int i5, long j5) {
        this.f880a.bindLong(i5, j5);
    }

    @Override // G0.i
    public void K(int i5, String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        this.f880a.bindString(i5, str);
    }

    @Override // G0.i
    public void K0(int i5, byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "value");
        this.f880a.bindBlob(i5, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f880a.close();
    }

    @Override // G0.i
    public void g0(int i5, double d5) {
        this.f880a.bindDouble(i5, d5);
    }

    @Override // G0.i
    public void y1(int i5) {
        this.f880a.bindNull(i5);
    }
}
