package Q0;

/* renamed from: Q0.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0590h extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0.C0590h f3461c = new Q0.C0590h();

    private C0590h() {
        super(12, 13);
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db.J("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
