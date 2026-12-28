package Z0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.String f5881a;

    static {
        java.lang.String i9 = P0.AbstractC0581u.i("ProcessUtils");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(i9, "tagWithPrefix(\"ProcessUtils\")");
        f5881a = i9;
    }

    private static final java.lang.String a(android.content.Context context) {
        java.lang.Object obj;
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return Z0.C0726a.f5919a.a();
        }
        try {
            java.lang.reflect.Method declaredMethod = java.lang.Class.forName("android.app.ActivityThread", false, P0.M.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            java.lang.Object invoke = declaredMethod.invoke(null, null);
            kotlin.jvm.internal.Intrinsics.c(invoke);
            if (invoke instanceof java.lang.String) {
                return (java.lang.String) invoke;
            }
        } catch (java.lang.Throwable th) {
            P0.AbstractC0581u.e().b(f5881a, "Unable to check ActivityThread for processName", th);
        }
        int myPid = android.os.Process.myPid();
        java.lang.Object systemService = context.getSystemService("activity");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        java.util.List<android.app.ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((android.app.ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        java.util.Iterator<T> it = runningAppProcesses.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((android.app.ActivityManager.RunningAppProcessInfo) obj).pid == myPid) {
                break;
            }
        }
        android.app.ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (android.app.ActivityManager.RunningAppProcessInfo) obj;
        if (runningAppProcessInfo != null) {
            return runningAppProcessInfo.processName;
        }
        return null;
    }

    public static final boolean b(android.content.Context context, androidx.work.a configuration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
        java.lang.String a9 = a(context);
        java.lang.String c9 = configuration.c();
        return (c9 == null || c9.length() == 0) ? kotlin.jvm.internal.Intrinsics.a(a9, context.getApplicationInfo().processName) : kotlin.jvm.internal.Intrinsics.a(a9, configuration.c());
    }
}
