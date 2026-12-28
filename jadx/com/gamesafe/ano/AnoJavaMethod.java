package com.gamesafe.ano;

import android.app.Activity;
import android.os.Build;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AnoJavaMethod {
    private static void a(String str) {
        int length = str.split("\\|").length;
    }

    private static void b(String str) {
        String str2;
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        if (str == null) {
            str2 = "*#07#:KjkKzmRdiyjr nom ipgg";
        } else {
            Activity d5 = c.d();
            if (d5 != null) {
                try {
                    j.a(d5.getClass(), a.a("mzlpznoKzmhdnndjin"), d5, new Class[]{String[].class, Integer.TYPE}, new Object[]{new String[]{str}, 1001});
                    return;
                } catch (Throwable unused) {
                    b.a(a.a("*#07#:KjkKzmRdiyjr diqjfz avdgzy"));
                    return;
                }
            }
            str2 = "*#07#:KjkKzmRdiyjr bzoXpmmzioVxodqdot avdgzy";
        }
        b.a(a.a(str2));
    }

    public static void sendCmd(String str) {
        sendCmdEx(str);
    }

    public static int sendCmdEx(String str) {
        if (str == null) {
            return -1;
        }
        if (str.compareTo(a.a("didodvgduz")) == 0) {
            c.a();
            return 0;
        }
        if (str.startsWith(a.a("ho:"))) {
            MainThreadDispatcher2.SendCmd(str.substring(3));
            return 0;
        }
        if (str.startsWith(a.a("dia_xg:"))) {
            a(str.substring(7));
            return 0;
        }
        if (str.startsWith(a.a("hnbwjs:")) || str.startsWith(a.a("cdyz_hnbwjs:"))) {
            h.a().a(str);
            return 0;
        }
        if (str.startsWith(a.a("kjk_rdi:"))) {
            b(str.substring(8));
            return 0;
        }
        b.a("*#07#:" + str);
        return 0;
    }
}
