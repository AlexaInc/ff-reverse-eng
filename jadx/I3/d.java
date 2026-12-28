package I3;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.util.o;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    protected final Context f962a;

    public d(Context context) {
        this.f962a = context;
    }

    public int a(String str) {
        return this.f962a.checkCallingOrSelfPermission(str);
    }

    public int b(String str, String str2) {
        return this.f962a.getPackageManager().checkPermission(str, str2);
    }

    public ApplicationInfo c(String str, int i5) {
        return this.f962a.getPackageManager().getApplicationInfo(str, i5);
    }

    public CharSequence d(String str) {
        Context context = this.f962a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo e(String str, int i5) {
        return this.f962a.getPackageManager().getPackageInfo(str, i5);
    }

    public boolean f() {
        boolean isInstantApp;
        if (Binder.getCallingUid() == Process.myUid()) {
            return b.a(this.f962a);
        }
        if (!o.g()) {
            return false;
        }
        Context context = this.f962a;
        String nameForUid = context.getPackageManager().getNameForUid(Binder.getCallingUid());
        if (nameForUid == null) {
            return false;
        }
        isInstantApp = context.getPackageManager().isInstantApp(nameForUid);
        return isInstantApp;
    }

    public final boolean g(int i5, String str) {
        try {
            AppOpsManager appOpsManager = (AppOpsManager) this.f962a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(i5, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
