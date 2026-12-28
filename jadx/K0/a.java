package K0;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static long f1133a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f1134b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f1135c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f1136d;

    public static void a(String str, int i5) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.a(j(str), i5);
        } else {
            b(j(str), i5);
        }
    }

    private static void b(String str, int i5) {
        try {
            if (f1135c == null) {
                f1135c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f1135c.invoke(null, Long.valueOf(f1133a), str, Integer.valueOf(i5));
        } catch (Exception e5) {
            g("asyncTraceBegin", e5);
        }
    }

    public static void c(String str) {
        b.a(j(str));
    }

    public static void d(String str, int i5) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.b(j(str), i5);
        } else {
            e(j(str), i5);
        }
    }

    private static void e(String str, int i5) {
        try {
            if (f1136d == null) {
                f1136d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f1136d.invoke(null, Long.valueOf(f1133a), str, Integer.valueOf(i5));
        } catch (Exception e5) {
            g("asyncTraceEnd", e5);
        }
    }

    public static void f() {
        b.b();
    }

    private static void g(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 29 ? c.c() : i();
    }

    private static boolean i() {
        try {
            if (f1134b == null) {
                f1133a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f1134b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f1134b.invoke(null, Long.valueOf(f1133a))).booleanValue();
        } catch (Exception e5) {
            g("isTagEnabled", e5);
            return false;
        }
    }

    private static String j(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
