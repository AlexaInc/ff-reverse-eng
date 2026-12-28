package androidx.work.impl;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class f extends D0.b {
    public f() {
        super(18, 19);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        gVar.J("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}
