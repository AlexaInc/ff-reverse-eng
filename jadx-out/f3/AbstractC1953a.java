package f3;

/* renamed from: f3.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1953a {
    private static java.lang.String a(java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    public static void b(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        java.lang.String e9 = e(str);
        if (android.util.Log.isLoggable(e9, 3)) {
            android.util.Log.d(e9, java.lang.String.format(str2, obj));
        }
    }

    public static void c(java.lang.String str, java.lang.String str2, java.lang.Object... objArr) {
        java.lang.String e9 = e(str);
        if (android.util.Log.isLoggable(e9, 3)) {
            android.util.Log.d(e9, java.lang.String.format(str2, objArr));
        }
    }

    public static void d(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
        java.lang.String e9 = e(str);
        if (android.util.Log.isLoggable(e9, 6)) {
            android.util.Log.e(e9, str2, th);
        }
    }

    private static java.lang.String e(java.lang.String str) {
        if (android.os.Build.VERSION.SDK_INT < 26) {
            return a("TRuntime.", str);
        }
        return "TRuntime." + str;
    }

    public static void f(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        java.lang.String e9 = e(str);
        if (android.util.Log.isLoggable(e9, 4)) {
            android.util.Log.i(e9, java.lang.String.format(str2, obj));
        }
    }

    public static void g(java.lang.String str, java.lang.String str2, java.lang.Object obj) {
        java.lang.String e9 = e(str);
        if (android.util.Log.isLoggable(e9, 5)) {
            android.util.Log.w(e9, java.lang.String.format(str2, obj));
        }
    }
}
