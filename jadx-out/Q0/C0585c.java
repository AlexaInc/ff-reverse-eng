package Q0;

/* renamed from: Q0.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0585c implements D0.a {
    @Override // D0.a
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0");
    }
}
