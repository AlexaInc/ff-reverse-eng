package Q0;

/* renamed from: Q0.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0598p extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0.C0598p f3469c = new Q0.C0598p();

    private C0598p() {
        super(8, 9);
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
    }
}
