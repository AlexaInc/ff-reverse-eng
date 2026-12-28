package H0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h extends H0.g implements G0.k {

    /* renamed from: b, reason: collision with root package name */
    private final android.database.sqlite.SQLiteStatement f1375b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(android.database.sqlite.SQLiteStatement delegate) {
        super(delegate);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f1375b = delegate;
    }

    @Override // G0.k
    public int R() {
        return this.f1375b.executeUpdateDelete();
    }

    @Override // G0.k
    public long x2() {
        return this.f1375b.executeInsert();
    }
}
