package O0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class n {

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        static final O0.q f3000a = new O0.q(O0.n.d().getWebkitToCompatConverter());
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        static final O0.o f3001a = O0.n.a();
    }

    static O0.o a() {
        try {
            return new O0.p((org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface) r8.a.a(org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface.class, b()));
        } catch (java.lang.ClassNotFoundException unused) {
            return new O0.i();
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }

    private static java.lang.reflect.InvocationHandler b() {
        return (java.lang.reflect.InvocationHandler) java.lang.Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, e()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static O0.q c() {
        return O0.n.a.f3000a;
    }

    public static O0.o d() {
        return O0.n.b.f3001a;
    }

    public static java.lang.ClassLoader e() {
        return android.os.Build.VERSION.SDK_INT >= 28 ? O0.e.a() : f().getClass().getClassLoader();
    }

    private static java.lang.Object f() {
        try {
            java.lang.reflect.Method declaredMethod = android.webkit.WebView.class.getDeclaredMethod("getFactory", null);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, null);
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException e9) {
            throw new java.lang.RuntimeException(e9);
        }
    }
}
