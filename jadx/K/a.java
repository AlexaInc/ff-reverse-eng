package K;

import android.content.pm.PackageInfo;
import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: K.a$a, reason: collision with other inner class name */
    private static class C0028a {
        static long a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    public static long a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? C0028a.a(packageInfo) : packageInfo.versionCode;
    }
}
