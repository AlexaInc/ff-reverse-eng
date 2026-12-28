package androidx.work.impl;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h extends D0.b {
    public h() {
        super(20, 21);
    }

    @Override // D0.b
    public void a(G0.g gVar) {
        gVar.J("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
