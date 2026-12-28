package H0;

import G0.k;
import android.database.sqlite.SQLiteStatement;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h extends g implements k {

    /* renamed from: b, reason: collision with root package name */
    private final SQLiteStatement f881b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        Intrinsics.checkNotNullParameter(sQLiteStatement, "delegate");
        this.f881b = sQLiteStatement;
    }

    @Override // G0.k
    public int R() {
        return this.f881b.executeUpdateDelete();
    }

    @Override // G0.k
    public long x2() {
        return this.f881b.executeInsert();
    }
}
