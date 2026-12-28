package Q0;

/* renamed from: Q0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0586d extends C0.r.b {

    /* renamed from: a, reason: collision with root package name */
    private final P0.InterfaceC0563b f3458a;

    public C0586d(P0.InterfaceC0563b clock) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clock, "clock");
        this.f3458a = clock;
    }

    private final long d() {
        return this.f3458a.a() - Q0.I.f3379a;
    }

    private final java.lang.String e() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + d() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // C0.r.b
    public void c(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        super.c(db);
        db.v();
        try {
            db.J(e());
            db.F0();
        } finally {
            db.b1();
        }
    }
}
