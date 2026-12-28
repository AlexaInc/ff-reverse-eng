package M2;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: M2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0266a {
    public static Integer a(Context context, String str) {
        if (context != null && str != null && !str.isEmpty()) {
            int i5 = b(context).getInt("delay_" + str, -1);
            if (i5 >= 0 && i5 <= 500) {
                return Integer.valueOf(i5);
            }
        }
        return null;
    }

    private static SharedPreferences b(Context context) {
        return context.getApplicationContext().getSharedPreferences("vodka_aec3_delay_cache", 0);
    }

    public static String c(I2.d dVar) {
        return dVar == null ? "unknown_unknown" : dVar.C();
    }

    public static void d(Context context, String str, int i5) {
        if (context == null || str == null || str.isEmpty() || i5 < 0 || i5 > 500) {
            return;
        }
        b(context).edit().putInt("delay_" + str, i5).apply();
        O8.a.f("Aec3LocalDelayCache").a("saved %d blocks for route=%s", new Object[]{Integer.valueOf(i5), str});
    }
}
