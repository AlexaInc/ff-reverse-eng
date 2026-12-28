package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f {

    static class a {
        static java.lang.Object a(android.content.Context context, java.lang.Class cls) {
            return context.getSystemService(cls);
        }

        static int b(android.app.AppOpsManager appOpsManager, java.lang.String str, java.lang.String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        static java.lang.String c(java.lang.String str) {
            return android.app.AppOpsManager.permissionToOp(str);
        }
    }

    static class b {
        static int a(android.app.AppOpsManager appOpsManager, java.lang.String str, int i9, java.lang.String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i9, str2);
        }

        static java.lang.String b(android.content.Context context) {
            return context.getOpPackageName();
        }

        static android.app.AppOpsManager c(android.content.Context context) {
            return (android.app.AppOpsManager) context.getSystemService(android.app.AppOpsManager.class);
        }
    }

    public static int a(android.content.Context context, int i9, java.lang.String str, java.lang.String str2) {
        if (android.os.Build.VERSION.SDK_INT < 29) {
            return b(context, str, str2);
        }
        android.app.AppOpsManager c9 = androidx.core.app.f.b.c(context);
        int a9 = androidx.core.app.f.b.a(c9, str, android.os.Binder.getCallingUid(), str2);
        return a9 != 0 ? a9 : androidx.core.app.f.b.a(c9, str, i9, androidx.core.app.f.b.b(context));
    }

    public static int b(android.content.Context context, java.lang.String str, java.lang.String str2) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.app.f.a.b((android.app.AppOpsManager) androidx.core.app.f.a.a(context, android.app.AppOpsManager.class), str, str2);
        }
        return 1;
    }

    public static java.lang.String c(java.lang.String str) {
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            return androidx.core.app.f.a.c(str);
        }
        return null;
    }
}
