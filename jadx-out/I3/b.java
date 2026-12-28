package I3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static android.content.Context f1610a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.Boolean f1611b;

    public static synchronized boolean a(android.content.Context context) {
        boolean isInstantApp;
        java.lang.Boolean bool;
        synchronized (I3.b.class) {
            android.content.Context applicationContext = context.getApplicationContext();
            android.content.Context context2 = f1610a;
            if (context2 != null && (bool = f1611b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f1611b = null;
            if (com.google.android.gms.common.util.o.g()) {
                isInstantApp = applicationContext.getPackageManager().isInstantApp();
                f1611b = java.lang.Boolean.valueOf(isInstantApp);
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f1611b = java.lang.Boolean.TRUE;
                } catch (java.lang.ClassNotFoundException unused) {
                    f1611b = java.lang.Boolean.FALSE;
                }
            }
            f1610a = applicationContext;
            return f1611b.booleanValue();
        }
    }
}
