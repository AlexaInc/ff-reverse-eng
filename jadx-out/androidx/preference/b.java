package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {
    public static android.content.SharedPreferences a(android.content.Context context) {
        return context.getSharedPreferences(c(context), b());
    }

    private static int b() {
        return 0;
    }

    private static java.lang.String c(android.content.Context context) {
        return context.getPackageName() + "_preferences";
    }
}
