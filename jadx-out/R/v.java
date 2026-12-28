package R;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class v {

    static class a {
        static boolean a(android.content.Context context) {
            return ((android.os.UserManager) context.getSystemService(android.os.UserManager.class)).isUserUnlocked();
        }
    }

    public static boolean a(android.content.Context context) {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            return R.v.a.a(context);
        }
        return true;
    }
}
