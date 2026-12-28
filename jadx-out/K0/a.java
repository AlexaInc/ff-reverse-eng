package K0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static long f1921a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.reflect.Method f1922b;

    /* renamed from: c, reason: collision with root package name */
    private static java.lang.reflect.Method f1923c;

    /* renamed from: d, reason: collision with root package name */
    private static java.lang.reflect.Method f1924d;

    public static void a(java.lang.String str, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            K0.c.a(j(str), i9);
        } else {
            b(j(str), i9);
        }
    }

    private static void b(java.lang.String str, int i9) {
        try {
            if (f1923c == null) {
                f1923c = android.os.Trace.class.getMethod("asyncTraceBegin", java.lang.Long.TYPE, java.lang.String.class, java.lang.Integer.TYPE);
            }
            f1923c.invoke(null, java.lang.Long.valueOf(f1921a), str, java.lang.Integer.valueOf(i9));
        } catch (java.lang.Exception e9) {
            g("asyncTraceBegin", e9);
        }
    }

    public static void c(java.lang.String str) {
        K0.b.a(j(str));
    }

    public static void d(java.lang.String str, int i9) {
        if (android.os.Build.VERSION.SDK_INT >= 29) {
            K0.c.b(j(str), i9);
        } else {
            e(j(str), i9);
        }
    }

    private static void e(java.lang.String str, int i9) {
        try {
            if (f1924d == null) {
                f1924d = android.os.Trace.class.getMethod("asyncTraceEnd", java.lang.Long.TYPE, java.lang.String.class, java.lang.Integer.TYPE);
            }
            f1924d.invoke(null, java.lang.Long.valueOf(f1921a), str, java.lang.Integer.valueOf(i9));
        } catch (java.lang.Exception e9) {
            g("asyncTraceEnd", e9);
        }
    }

    public static void f() {
        K0.b.b();
    }

    private static void g(java.lang.String str, java.lang.Exception exc) {
        if (exc instanceof java.lang.reflect.InvocationTargetException) {
            java.lang.Throwable cause = exc.getCause();
            if (!(cause instanceof java.lang.RuntimeException)) {
                throw new java.lang.RuntimeException(cause);
            }
            throw ((java.lang.RuntimeException) cause);
        }
        android.util.Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean h() {
        return android.os.Build.VERSION.SDK_INT >= 29 ? K0.c.c() : i();
    }

    private static boolean i() {
        try {
            if (f1922b == null) {
                f1921a = android.os.Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1922b = android.os.Trace.class.getMethod("isTagEnabled", java.lang.Long.TYPE);
            }
            return ((java.lang.Boolean) f1922b.invoke(null, java.lang.Long.valueOf(f1921a))).booleanValue();
        } catch (java.lang.Exception e9) {
            g("isTagEnabled", e9);
            return false;
        }
    }

    private static java.lang.String j(java.lang.String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
