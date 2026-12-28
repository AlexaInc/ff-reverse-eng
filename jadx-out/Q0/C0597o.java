package Q0;

/* renamed from: Q0.o, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0597o extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0.C0597o f3468c = new Q0.C0597o();

    private C0597o() {
        super(7, 8);
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("\n    CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec`(`period_start_time`)\n    ");
    }
}
