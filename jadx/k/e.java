package k;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import com.appff.haptic.base.Utils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {
    public static List a(PackageManager packageManager) {
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(new Intent("androidx.ads.identifier.provider.GET_AD_ID"), Build.VERSION.SDK_INT >= 24 ? 1048576 : 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ResolveInfo> it = queryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            if (Build.VERSION.SDK_INT >= 24 || d(serviceInfo.packageName, packageManager)) {
                arrayList.add(serviceInfo);
            }
        }
        return arrayList;
    }

    private static boolean b(PackageInfo packageInfo, PackageInfo packageInfo2) {
        boolean c5 = c(packageInfo);
        if (c5 != c(packageInfo2)) {
            return c5;
        }
        long j5 = packageInfo.firstInstallTime;
        long j6 = packageInfo2.firstInstallTime;
        return j5 != j6 ? j5 < j6 : packageInfo.packageName.compareTo(packageInfo2.packageName) < 0;
    }

    private static boolean c(PackageInfo packageInfo) {
        String[] strArr = packageInfo.requestedPermissions;
        if (strArr == null) {
            return false;
        }
        for (String str : strArr) {
            if ("androidx.ads.identifier.provider.HIGH_PRIORITY".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean d(String str, PackageManager packageManager) {
        return (packageManager.getApplicationInfo(str, 0).flags & 1) != 0;
    }

    public static ServiceInfo e(List list, PackageManager packageManager) {
        ServiceInfo serviceInfo = null;
        if (list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        PackageInfo packageInfo = null;
        while (it.hasNext()) {
            ServiceInfo serviceInfo2 = (ServiceInfo) it.next();
            try {
                PackageInfo packageInfo2 = packageManager.getPackageInfo(serviceInfo2.packageName, Utils.CONTINUOUS_EVENT);
                if (packageInfo == null || b(packageInfo2, packageInfo)) {
                    serviceInfo = serviceInfo2;
                    packageInfo = packageInfo2;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return serviceInfo;
    }
}
