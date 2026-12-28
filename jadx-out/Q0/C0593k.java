package Q0;

/* renamed from: Q0.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0593k extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0.C0593k f3464c = new Q0.C0593k();

    private C0593k() {
        super(1, 2);
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        db.J("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        db.J("DROP TABLE IF EXISTS alarmInfo");
        db.J("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}
