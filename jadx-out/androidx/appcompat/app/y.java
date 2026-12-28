package androidx.appcompat.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class y extends android.app.Service {

    private static class a {
        static int a() {
            return 512;
        }
    }

    public static android.content.pm.ServiceInfo a(android.content.Context context) {
        return context.getPackageManager().getServiceInfo(new android.content.ComponentName(context, (java.lang.Class<?>) androidx.appcompat.app.y.class), android.os.Build.VERSION.SDK_INT >= 24 ? androidx.appcompat.app.y.a.a() | 128 : 640);
    }
}
