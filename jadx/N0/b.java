package N0;

import O0.m;
import O0.n;
import O0.o;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Uri f1603a = Uri.parse("*");

    /* renamed from: b, reason: collision with root package name */
    private static final Uri f1604b = Uri.parse("");

    /* renamed from: c, reason: collision with root package name */
    private static boolean f1605c = true;

    /* renamed from: d, reason: collision with root package name */
    private static final WeakHashMap f1606d = new WeakHashMap();

    public static PackageInfo a() {
        if (Build.VERSION.SDK_INT >= 26) {
            return O0.c.a();
        }
        try {
            return c();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    private static o b() {
        return n.d();
    }

    private static PackageInfo c() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static boolean d() {
        if (m.f1719S.c()) {
            return b().getStatics().isMultiProcessEnabled();
        }
        throw m.a();
    }
}
