package androidx.work.impl;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class e extends D0.b {
    public e() {
        super(17, 18);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        gVar.J("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        gVar.J("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}
