package K;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: K.a$a, reason: collision with other inner class name */
    private static class C0039a {
        static long a(android.content.pm.PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    public static long a(android.content.pm.PackageInfo packageInfo) {
        return android.os.Build.VERSION.SDK_INT >= 28 ? K.a.C0039a.a(packageInfo) : packageInfo.versionCode;
    }
}
