package Q0;

/* renamed from: Q0.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0594l extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final Q0.C0594l f3465c = new Q0.C0594l();

    private C0594l() {
        super(3, 4);
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            db.J("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
        }
    }
}
