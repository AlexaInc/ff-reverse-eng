package Q0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class T extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    private final android.content.Context f3404c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(android.content.Context context) {
        super(9, 10);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.f3404c = context;
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        Z0.A.c(this.f3404c, db);
        Z0.n.c(this.f3404c, db);
    }
}
