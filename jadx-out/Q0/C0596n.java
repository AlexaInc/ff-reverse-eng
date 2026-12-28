package Q0;

/* renamed from: Q0.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0596n extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0.C0596n f3467c = new Q0.C0596n();

    private C0596n() {
        super(6, 7);
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}
