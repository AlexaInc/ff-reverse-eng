package M2;

/* renamed from: M2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0502a {
    public static java.lang.Integer a(android.content.Context context, java.lang.String str) {
        if (context != null && str != null && !str.isEmpty()) {
            int i9 = b(context).getInt("delay_" + str, -1);
            if (i9 >= 0 && i9 <= 500) {
                return java.lang.Integer.valueOf(i9);
            }
        }
        return null;
    }

    private static android.content.SharedPreferences b(android.content.Context context) {
        return context.getApplicationContext().getSharedPreferences("vodka_aec3_delay_cache", 0);
    }

    public static java.lang.String c(I2.d dVar) {
        return dVar == null ? "unknown_unknown" : dVar.C();
    }

    public static void d(android.content.Context context, java.lang.String str, int i9) {
        if (context == null || str == null || str.isEmpty() || i9 < 0 || i9 > 500) {
            return;
        }
        b(context).edit().putInt("delay_" + str, i9).apply();
        O8.a.f("Aec3LocalDelayCache").a("saved %d blocks for route=%s", java.lang.Integer.valueOf(i9), str);
    }
}
