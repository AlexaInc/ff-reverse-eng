package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class n {
    public static final void c(android.content.Context context, G0.g sqLiteDatabase) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sqLiteDatabase, "sqLiteDatabase");
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i9 = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i10 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            sqLiteDatabase.v();
            try {
                sqLiteDatabase.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new java.lang.Object[]{"next_job_scheduler_id", java.lang.Integer.valueOf(i9)});
                sqLiteDatabase.H0("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new java.lang.Object[]{"next_alarm_manager_id", java.lang.Integer.valueOf(i10)});
                sharedPreferences.edit().clear().apply();
                sqLiteDatabase.F0();
            } finally {
                sqLiteDatabase.b1();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(androidx.work.impl.WorkDatabase workDatabase, java.lang.String str) {
        java.lang.Long a9 = workDatabase.G().a(str);
        int longValue = a9 != null ? (int) a9.longValue() : 0;
        e(workDatabase, str, longValue != Integer.MAX_VALUE ? longValue + 1 : 0);
        return longValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(androidx.work.impl.WorkDatabase workDatabase, java.lang.String str, int i9) {
        workDatabase.G().b(new Y0.C0724d(str, java.lang.Long.valueOf(i9)));
    }
}
