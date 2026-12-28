package Q0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: Q0.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0311k extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0311k f2064c = new C0311k();

    private C0311k() {
        super(1, 2);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "db");
        gVar.J("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        gVar.J("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        gVar.J("DROP TABLE IF EXISTS alarmInfo");
        gVar.J("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}
