package I3;

import android.content.Context;
import com.google.android.gms.common.util.o;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static Context f960a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f961b;

    public static synchronized boolean a(Context context) {
        boolean isInstantApp;
        Boolean bool;
        synchronized (b.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f960a;
            if (context2 != null && (bool = f961b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f961b = null;
            if (o.g()) {
                isInstantApp = applicationContext.getPackageManager().isInstantApp();
                f961b = Boolean.valueOf(isInstantApp);
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f961b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f961b = Boolean.FALSE;
                }
            }
            f960a = applicationContext;
            return f961b.booleanValue();
        }
    }
}
