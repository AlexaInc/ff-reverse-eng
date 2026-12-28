package Z0;

import Y0.C0416d;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class A {

    /* renamed from: a, reason: collision with root package name */
    private final WorkDatabase f3596a;

    public A(WorkDatabase workDatabase) {
        this.f3596a = workDatabase;
    }

    public static void c(Context context, G0.g gVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j5 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j6 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            gVar.v();
            try {
                gVar.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j5)});
                gVar.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j6)});
                sharedPreferences.edit().clear().apply();
                gVar.F0();
            } finally {
                gVar.b1();
            }
        }
    }

    public long a() {
        Long a5 = this.f3596a.G().a("last_force_stop_ms");
        if (a5 != null) {
            return a5.longValue();
        }
        return 0L;
    }

    public boolean b() {
        Long a5 = this.f3596a.G().a("reschedule_needed");
        return a5 != null && a5.longValue() == 1;
    }

    public void d(long j5) {
        this.f3596a.G().b(new C0416d("last_force_stop_ms", Long.valueOf(j5)));
    }

    public void e(boolean z5) {
        this.f3596a.G().b(new C0416d("reschedule_needed", z5));
    }
}
