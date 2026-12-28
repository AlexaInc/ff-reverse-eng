package com.beetalk.sdk.helper;

/* renamed from: com.beetalk.sdk.helper.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1073k {

    /* renamed from: a, reason: collision with root package name */
    private static java.lang.String f13368a = "";

    /* renamed from: b, reason: collision with root package name */
    public static java.lang.String f13369b = "com.garena.msdk[" + com.beetalk.sdk.X.l() + "]";

    public static void a(java.lang.String str, java.lang.Object... objArr) {
        if (!com.beetalk.sdk.A0.f13092c) {
            java.lang.String g9 = g(str, objArr);
            android.util.Log.d(f13369b, g9);
            k("D", f13369b, g9);
        }
        if (d(str, objArr).contains("UnknownFormatConversionException")) {
            i("OK", new java.lang.Object[0]);
        }
    }

    public static void b(java.lang.Exception exc) {
        int i9;
        if (com.beetalk.sdk.A0.f13092c || exc == null) {
            return;
        }
        java.lang.StackTraceElement[] stackTrace = exc.getStackTrace();
        int i10 = 0;
        while (true) {
            if (i10 >= stackTrace.length) {
                i9 = -1;
                break;
            } else {
                if (stackTrace[i10].getMethodName().compareTo("e") == 0) {
                    i9 = i10 + 1;
                    break;
                }
                i10++;
            }
        }
        if (i9 < 0) {
            java.io.StringWriter stringWriter = new java.io.StringWriter();
            exc.printStackTrace(new java.io.PrintWriter(stringWriter));
            android.util.Log.e(f13369b, stringWriter.toString());
            k("E", f13369b, stringWriter.toString());
            return;
        }
        java.lang.String className = stackTrace[i9].getClassName();
        java.lang.String substring = className.substring(className.lastIndexOf(".") + 1);
        java.lang.String str = "at " + className + "." + stackTrace[i9].getMethodName() + "(" + substring + ".java:" + java.lang.String.valueOf(stackTrace[i9].getLineNumber()) + ")";
        android.util.Log.e(f13369b + " position", str);
        k("E", f13369b + " position", str);
    }

    public static void c(java.lang.String str, java.lang.Object... objArr) {
        if (!com.beetalk.sdk.A0.f13092c) {
            java.lang.String g9 = g(str, objArr);
            android.util.Log.e(f13369b, g9);
            k("E", f13369b, g9);
        }
        if (d(str, objArr).contains("UnknownFormatConversionException")) {
            i("OK", new java.lang.Object[0]);
        }
    }

    private static java.lang.String d(java.lang.String str, java.lang.Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : java.lang.String.format(java.util.Locale.ENGLISH, str, objArr);
    }

    private static void e() {
        int i9;
        java.lang.StackTraceElement[] stackTrace = java.lang.Thread.currentThread().getStackTrace();
        int i10 = 0;
        while (true) {
            if (i10 >= stackTrace.length) {
                i9 = -1;
                break;
            } else {
                if (stackTrace[i10].getMethodName().compareTo("i") == 0) {
                    i9 = i10 + 1;
                    break;
                }
                i10++;
            }
        }
        if (i9 == -1) {
            android.util.Log.i(f13369b, "CANNOT GENERATE DEBUG");
            return;
        }
        java.lang.String className = stackTrace[i9].getClassName();
        java.lang.String substring = className.substring(className.lastIndexOf(".") + 1);
        java.lang.String methodName = stackTrace[i9].getMethodName();
        java.lang.String valueOf = java.lang.String.valueOf(stackTrace[i9].getLineNumber());
        android.util.Log.i(f13369b + " position", "at " + className + "." + methodName + "(" + substring + ".java:" + valueOf + ")");
    }

    private static java.lang.String f() {
        int i9;
        java.lang.StackTraceElement[] stackTrace = java.lang.Thread.currentThread().getStackTrace();
        for (int i10 = 0; i10 < stackTrace.length; i10++) {
            if (stackTrace[i10].getClassName().equals(com.beetalk.sdk.helper.C1073k.class.getName())) {
                java.lang.String methodName = stackTrace[i10].getMethodName();
                if (methodName.equals("e") || methodName.equals("w") || methodName.equals("i") || methodName.equals("d")) {
                    i9 = i10 + 1;
                    break;
                }
            }
        }
        i9 = -1;
        if (i9 == -1) {
            android.util.Log.i(f13369b, "CANNOT GENERATE DEBUG");
            return "";
        }
        java.lang.StackTraceElement stackTraceElement = stackTrace[i9];
        java.lang.String className = stackTraceElement.getClassName();
        return stackTraceElement.getMethodName() + "(" + className.substring(className.lastIndexOf(".") + 1) + ".java:" + stackTraceElement.getLineNumber() + "): ";
    }

    private static java.lang.String g(java.lang.String str, java.lang.Object... objArr) {
        if (android.text.TextUtils.isEmpty(str)) {
            return "";
        }
        if (objArr == null || objArr.length <= 0) {
            return f() + h() + com.beetalk.sdk.helper.t.D(str);
        }
        try {
            return f() + h() + com.beetalk.sdk.helper.t.D(d(str, objArr));
        } catch (java.lang.Exception e9) {
            b(e9);
            return f() + h() + com.beetalk.sdk.helper.t.D(str);
        }
    }

    private static java.lang.String h() {
        return java.lang.String.format(java.util.Locale.ENGLISH, "[thread_id:%d name=%s] ", java.lang.Long.valueOf(java.lang.Thread.currentThread().getId()), java.lang.Thread.currentThread().getName());
    }

    public static void i(java.lang.String str, java.lang.Object... objArr) {
        if (com.beetalk.sdk.A0.f13092c) {
            return;
        }
        if (!com.beetalk.sdk.A0.f13090a) {
            e();
        }
        java.lang.String g9 = g(str, objArr);
        android.util.Log.i(f13369b, g9);
        k("I", f13369b, g9);
    }

    public static void j(android.content.Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return;
        }
        f13368a = context.getApplicationContext().getPackageName();
    }

    private static void k(java.lang.String str, java.lang.String str2, java.lang.String str3) {
    }

    public static void l(java.lang.String str, java.lang.Object... objArr) {
        if (!com.beetalk.sdk.A0.f13092c) {
            java.lang.String g9 = g(str, objArr);
            android.util.Log.w(f13369b, g9);
            k("W", f13369b, g9);
        }
        if (d(str, objArr).contains("UnknownFormatConversionException")) {
            i("OK", new java.lang.Object[0]);
        }
    }
}
