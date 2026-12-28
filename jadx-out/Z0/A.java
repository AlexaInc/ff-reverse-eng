package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public class A {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.work.impl.WorkDatabase f5880a;

    public A(androidx.work.impl.WorkDatabase workDatabase) {
        this.f5880a = workDatabase;
    }

    public static void c(android.content.Context context, G0.g gVar) {
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j9 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j10 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            gVar.v();
            try {
                gVar.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new java.lang.Object[]{"last_cancel_all_time_ms", java.lang.Long.valueOf(j9)});
                gVar.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new java.lang.Object[]{"reschedule_needed", java.lang.Long.valueOf(j10)});
                sharedPreferences.edit().clear().apply();
                gVar.F0();
            } finally {
                gVar.b1();
            }
        }
    }

    public long a() {
        java.lang.Long a9 = this.f5880a.G().a("last_force_stop_ms");
        if (a9 != null) {
            return a9.longValue();
        }
        return 0L;
    }

    public boolean b() {
        java.lang.Long a9 = this.f5880a.G().a("reschedule_needed");
        return a9 != null && a9.longValue() == 1;
    }

    public void d(long j9) {
        this.f5880a.G().b(new Y0.C0724d("last_force_stop_ms", java.lang.Long.valueOf(j9)));
    }

    public void e(boolean z9) {
        this.f5880a.G().b(new Y0.C0724d("reschedule_needed", z9));
    }
}
