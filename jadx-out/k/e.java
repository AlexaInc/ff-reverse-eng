package k;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {
    public static java.util.List a(android.content.pm.PackageManager packageManager) {
        java.util.List<android.content.pm.ResolveInfo> queryIntentServices = packageManager.queryIntentServices(new android.content.Intent("androidx.ads.identifier.provider.GET_AD_ID"), android.os.Build.VERSION.SDK_INT >= 24 ? protocommon.Common.EProtocol.ProtoSize.MAXUGCDEBUGPACKETSIZE_VALUE : 0);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            return java.util.Collections.EMPTY_LIST;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<android.content.pm.ResolveInfo> it = queryIntentServices.iterator();
        while (it.hasNext()) {
            android.content.pm.ServiceInfo serviceInfo = it.next().serviceInfo;
            if (android.os.Build.VERSION.SDK_INT >= 24 || d(serviceInfo.packageName, packageManager)) {
                arrayList.add(serviceInfo);
            }
        }
        return arrayList;
    }

    private static boolean b(android.content.pm.PackageInfo packageInfo, android.content.pm.PackageInfo packageInfo2) {
        boolean c9 = c(packageInfo);
        if (c9 != c(packageInfo2)) {
            return c9;
        }
        long j9 = packageInfo.firstInstallTime;
        long j10 = packageInfo2.firstInstallTime;
        return j9 != j10 ? j9 < j10 : packageInfo.packageName.compareTo(packageInfo2.packageName) < 0;
    }

    private static boolean c(android.content.pm.PackageInfo packageInfo) {
        java.lang.String[] strArr = packageInfo.requestedPermissions;
        if (strArr == null) {
            return false;
        }
        for (java.lang.String str : strArr) {
            if ("androidx.ads.identifier.provider.HIGH_PRIORITY".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean d(java.lang.String str, android.content.pm.PackageManager packageManager) {
        return (packageManager.getApplicationInfo(str, 0).flags & 1) != 0;
    }

    public static android.content.pm.ServiceInfo e(java.util.List list, android.content.pm.PackageManager packageManager) {
        android.content.pm.ServiceInfo serviceInfo = null;
        if (list.isEmpty()) {
            return null;
        }
        java.util.Iterator it = list.iterator();
        android.content.pm.PackageInfo packageInfo = null;
        while (it.hasNext()) {
            android.content.pm.ServiceInfo serviceInfo2 = (android.content.pm.ServiceInfo) it.next();
            try {
                android.content.pm.PackageInfo packageInfo2 = packageManager.getPackageInfo(serviceInfo2.packageName, 4096);
                if (packageInfo == null || b(packageInfo2, packageInfo)) {
                    serviceInfo = serviceInfo2;
                    packageInfo = packageInfo2;
                }
            } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            }
        }
        return serviceInfo;
    }
}
