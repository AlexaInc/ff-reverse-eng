package Q0;

/* renamed from: Q0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0584b implements D0.a {
    @Override // D0.a
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        db.J("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        android.content.ContentValues contentValues = new android.content.ContentValues(1);
        contentValues.put("last_enqueue_time", java.lang.Long.valueOf(java.lang.System.currentTimeMillis()));
        db.J0("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new java.lang.Object[0]);
    }
}
