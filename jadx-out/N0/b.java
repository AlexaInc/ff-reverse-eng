package N0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final android.net.Uri f2706a = android.net.Uri.parse("*");

    /* renamed from: b, reason: collision with root package name */
    private static final android.net.Uri f2707b = android.net.Uri.parse("");

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2708c = true;

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.WeakHashMap f2709d = new java.util.WeakHashMap();

    public static android.content.pm.PackageInfo a() {
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            return O0.c.a();
        }
        try {
            return c();
        } catch (java.lang.ClassNotFoundException | java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException unused) {
            return null;
        }
    }

    private static O0.o b() {
        return O0.n.d();
    }

    private static android.content.pm.PackageInfo c() {
        return (android.content.pm.PackageInfo) java.lang.Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static boolean d() {
        if (O0.m.f2944S.c()) {
            return b().getStatics().isMultiProcessEnabled();
        }
        throw O0.m.a();
    }
}
