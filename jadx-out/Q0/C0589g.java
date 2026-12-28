package Q0;

/* renamed from: Q0.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0589g extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0.C0589g f3460c = new Q0.C0589g();

    private C0589g() {
        super(11, 12);
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
    }
}
