package androidx.work.impl;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class i extends D0.b {
    public i() {
        super(22, 23);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        gVar.J("ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}
