package com.beetalk.sdk.helper;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;

/* renamed from: com.beetalk.sdk.helper.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0713k {

    /* renamed from: a, reason: collision with root package name */
    private static String f10285a = "";

    /* renamed from: b, reason: collision with root package name */
    public static String f10286b = "com.garena.msdk[" + X.l() + "]";

    public static void a(String str, Object... objArr) {
        if (!A0.f10009c) {
            String g5 = g(str, objArr);
            Log.d(f10286b, g5);
            k("D", f10286b, g5);
        }
        if (d(str, objArr).contains("UnknownFormatConversionException")) {
            i("OK", new Object[0]);
        }
    }

    public static void b(Exception exc) {
        int i5;
        if (A0.f10009c || exc == null) {
            return;
        }
        StackTraceElement[] stackTrace = exc.getStackTrace();
        int i6 = 0;
        while (true) {
            if (i6 >= stackTrace.length) {
                i5 = -1;
                break;
            } else {
                if (stackTrace[i6].getMethodName().compareTo("e") == 0) {
                    i5 = i6 + 1;
                    break;
                }
                i6++;
            }
        }
        if (i5 < 0) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            Log.e(f10286b, stringWriter.toString());
            k("E", f10286b, stringWriter.toString());
            return;
        }
        String className = stackTrace[i5].getClassName();
        String substring = className.substring(className.lastIndexOf(".") + 1);
        String str = "at " + className + "." + stackTrace[i5].getMethodName() + "(" + substring + ".java:" + String.valueOf(stackTrace[i5].getLineNumber()) + ")";
        Log.e(f10286b + " position", str);
        k("E", f10286b + " position", str);
    }

    public static void c(String str, Object... objArr) {
        if (!A0.f10009c) {
            String g5 = g(str, objArr);
            Log.e(f10286b, g5);
            k("E", f10286b, g5);
        }
        if (d(str, objArr).contains("UnknownFormatConversionException")) {
            i("OK", new Object[0]);
        }
    }

    private static String d(String str, Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(Locale.ENGLISH, str, objArr);
    }

    private static void e() {
        int i5;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int i6 = 0;
        while (true) {
            if (i6 >= stackTrace.length) {
                i5 = -1;
                break;
            } else {
                if (stackTrace[i6].getMethodName().compareTo("i") == 0) {
                    i5 = i6 + 1;
                    break;
                }
                i6++;
            }
        }
        if (i5 == -1) {
            Log.i(f10286b, "CANNOT GENERATE DEBUG");
            return;
        }
        String className = stackTrace[i5].getClassName();
        String substring = className.substring(className.lastIndexOf(".") + 1);
        String methodName = stackTrace[i5].getMethodName();
        String valueOf = String.valueOf(stackTrace[i5].getLineNumber());
        Log.i(f10286b + " position", "at " + className + "." + methodName + "(" + substring + ".java:" + valueOf + ")");
    }

    private static String f() {
        int i5;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        for (int i6 = 0; i6 < stackTrace.length; i6++) {
            if (stackTrace[i6].getClassName().equals(C0713k.class.getName())) {
                String methodName = stackTrace[i6].getMethodName();
                if (methodName.equals("e") || methodName.equals("w") || methodName.equals("i") || methodName.equals("d")) {
                    i5 = i6 + 1;
                    break;
                }
            }
        }
        i5 = -1;
        if (i5 == -1) {
            Log.i(f10286b, "CANNOT GENERATE DEBUG");
            return "";
        }
        StackTraceElement stackTraceElement = stackTrace[i5];
        String className = stackTraceElement.getClassName();
        return stackTraceElement.getMethodName() + "(" + className.substring(className.lastIndexOf(".") + 1) + ".java:" + stackTraceElement.getLineNumber() + "): ";
    }

    private static String g(String str, Object... objArr) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (objArr == null || objArr.length <= 0) {
            return f() + h() + t.D(str);
        }
        try {
            return f() + h() + t.D(d(str, objArr));
        } catch (Exception e5) {
            b(e5);
            return f() + h() + t.D(str);
        }
    }

    private static String h() {
        return String.format(Locale.ENGLISH, "[thread_id:%d name=%s] ", Long.valueOf(Thread.currentThread().getId()), Thread.currentThread().getName());
    }

    public static void i(String str, Object... objArr) {
        if (A0.f10009c) {
            return;
        }
        if (!A0.f10007a) {
            e();
        }
        String g5 = g(str, objArr);
        Log.i(f10286b, g5);
        k("I", f10286b, g5);
    }

    public static void j(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return;
        }
        f10285a = context.getApplicationContext().getPackageName();
    }

    private static void k(String str, String str2, String str3) {
    }

    public static void l(String str, Object... objArr) {
        if (!A0.f10009c) {
            String g5 = g(str, objArr);
            Log.w(f10286b, g5);
            k("W", f10286b, g5);
        }
        if (d(str, objArr).contains("UnknownFormatConversionException")) {
            i("OK", new Object[0]);
        }
    }
}
