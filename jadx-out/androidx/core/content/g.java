package androidx.core.content;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class g {
    public static int a(android.content.Context context, java.lang.String str, int i9, int i10, java.lang.String str2) {
        if (context.checkPermission(str, i9, i10) == -1) {
            return -1;
        }
        java.lang.String c9 = androidx.core.app.f.c(str);
        if (c9 == null) {
            return 0;
        }
        if (str2 == null) {
            java.lang.String[] packagesForUid = context.getPackageManager().getPackagesForUid(i10);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((android.os.Process.myUid() != i10 || !V.b.a(context.getPackageName(), str2)) ? androidx.core.app.f.b(context, c9, str2) : androidx.core.app.f.a(context, i10, c9, str2)) == 0 ? 0 : -2;
    }

    public static int b(android.content.Context context, java.lang.String str) {
        return a(context, str, android.os.Process.myPid(), android.os.Process.myUid(), context.getPackageName());
    }
}
