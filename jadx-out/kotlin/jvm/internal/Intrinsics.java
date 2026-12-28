package kotlin.jvm.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Intrinsics {
    public static boolean a(java.lang.Object obj, java.lang.Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static void b(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return;
        }
        throw ((java.lang.IllegalStateException) i(new java.lang.IllegalStateException(str + " must not be null")));
    }

    public static void c(java.lang.Object obj) {
        if (obj == null) {
            k();
        }
    }

    public static void checkNotNullExpressionValue(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            return;
        }
        throw ((java.lang.NullPointerException) i(new java.lang.NullPointerException(str + " must not be null")));
    }

    public static void checkNotNullParameter(java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            o(str);
        }
    }

    public static void d(java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            l(str);
        }
    }

    public static void e(java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            n(str);
        }
    }

    public static int f(int i9, int i10) {
        if (i9 < i10) {
            return -1;
        }
        return i9 == i10 ? 0 : 1;
    }

    public static int g(long j9, long j10) {
        if (j9 < j10) {
            return -1;
        }
        return j9 == j10 ? 0 : 1;
    }

    private static java.lang.String h(java.lang.String str) {
        java.lang.StackTraceElement[] stackTrace = java.lang.Thread.currentThread().getStackTrace();
        java.lang.String name = kotlin.jvm.internal.Intrinsics.class.getName();
        int i9 = 0;
        while (!stackTrace[i9].getClassName().equals(name)) {
            i9++;
        }
        while (stackTrace[i9].getClassName().equals(name)) {
            i9++;
        }
        java.lang.StackTraceElement stackTraceElement = stackTrace[i9];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    private static java.lang.Throwable i(java.lang.Throwable th) {
        return j(th, kotlin.jvm.internal.Intrinsics.class.getName());
    }

    static java.lang.Throwable j(java.lang.Throwable th, java.lang.String str) {
        java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i9 = -1;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(stackTrace[i10].getClassName())) {
                i9 = i10;
            }
        }
        th.setStackTrace((java.lang.StackTraceElement[]) java.util.Arrays.copyOfRange(stackTrace, i9 + 1, length));
        return th;
    }

    public static void k() {
        throw ((java.lang.NullPointerException) i(new java.lang.NullPointerException()));
    }

    public static void l(java.lang.String str) {
        throw ((java.lang.NullPointerException) i(new java.lang.NullPointerException(str)));
    }

    public static void m() {
        throw ((s7.C3233f) i(new s7.C3233f()));
    }

    private static void n(java.lang.String str) {
        throw ((java.lang.IllegalArgumentException) i(new java.lang.IllegalArgumentException(h(str))));
    }

    private static void o(java.lang.String str) {
        throw ((java.lang.NullPointerException) i(new java.lang.NullPointerException(h(str))));
    }

    public static void p(java.lang.String str) {
        throw ((s7.C3250w) i(new s7.C3250w(str)));
    }

    public static void q(java.lang.String str) {
        p("lateinit property " + str + " has not been initialized");
    }
}
