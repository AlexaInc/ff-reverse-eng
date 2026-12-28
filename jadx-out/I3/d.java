package I3;

/* loaded from: /home/user/ff_apk/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    protected final android.content.Context f1612a;

    public d(android.content.Context context) {
        this.f1612a = context;
    }

    public int a(java.lang.String str) {
        return this.f1612a.checkCallingOrSelfPermission(str);
    }

    public int b(java.lang.String str, java.lang.String str2) {
        return this.f1612a.getPackageManager().checkPermission(str, str2);
    }

    public android.content.pm.ApplicationInfo c(java.lang.String str, int i9) {
        return this.f1612a.getPackageManager().getApplicationInfo(str, i9);
    }

    public java.lang.CharSequence d(java.lang.String str) {
        android.content.Context context = this.f1612a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public android.content.pm.PackageInfo e(java.lang.String str, int i9) {
        return this.f1612a.getPackageManager().getPackageInfo(str, i9);
    }

    public boolean f() {
        boolean isInstantApp;
        if (android.os.Binder.getCallingUid() == android.os.Process.myUid()) {
            return I3.b.a(this.f1612a);
        }
        if (!com.google.android.gms.common.util.o.g()) {
            return false;
        }
        android.content.Context context = this.f1612a;
        java.lang.String nameForUid = context.getPackageManager().getNameForUid(android.os.Binder.getCallingUid());
        if (nameForUid == null) {
            return false;
        }
        isInstantApp = context.getPackageManager().isInstantApp(nameForUid);
        return isInstantApp;
    }

    public final boolean g(int i9, java.lang.String str) {
        try {
            android.app.AppOpsManager appOpsManager = (android.app.AppOpsManager) this.f1612a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new java.lang.NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i9, str);
            return true;
        } catch (java.lang.SecurityException unused) {
            return false;
        }
    }
}
