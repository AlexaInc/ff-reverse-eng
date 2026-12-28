package Q0;

/* renamed from: Q0.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C0602u extends D0.b {

    /* renamed from: c, reason: collision with root package name */
    private final android.content.Context f3491c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0602u(android.content.Context mContext, int i9, int i10) {
        super(i9, i10);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.f3491c = mContext;
    }

    @Override // D0.b
    public void a(G0.g db) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(db, "db");
        if (this.f531b >= 10) {
            db.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new java.lang.Object[]{"reschedule_needed", 1});
        } else {
            this.f3491c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }
}
