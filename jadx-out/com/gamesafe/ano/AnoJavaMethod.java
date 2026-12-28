package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AnoJavaMethod {
    private static void a(java.lang.String str) {
        int length = str.split("\\|").length;
    }

    private static void b(java.lang.String str) {
        java.lang.String str2;
        if (android.os.Build.VERSION.SDK_INT < 23) {
            return;
        }
        if (str == null) {
            str2 = "*#07#:KjkKzmRdiyjr nom ipgg";
        } else {
            android.app.Activity d9 = com.gamesafe.ano.c.d();
            if (d9 != null) {
                try {
                    com.gamesafe.ano.j.a(d9.getClass(), com.gamesafe.ano.a.a("mzlpznoKzmhdnndjin"), d9, new java.lang.Class[]{java.lang.String[].class, java.lang.Integer.TYPE}, new java.lang.Object[]{new java.lang.String[]{str}, 1001});
                    return;
                } catch (java.lang.Throwable unused) {
                    com.gamesafe.ano.b.a(com.gamesafe.ano.a.a("*#07#:KjkKzmRdiyjr diqjfz avdgzy"));
                    return;
                }
            }
            str2 = "*#07#:KjkKzmRdiyjr bzoXpmmzioVxodqdot avdgzy";
        }
        com.gamesafe.ano.b.a(com.gamesafe.ano.a.a(str2));
    }

    public static void sendCmd(java.lang.String str) {
        sendCmdEx(str);
    }

    public static int sendCmdEx(java.lang.String str) {
        if (str == null) {
            return -1;
        }
        if (str.compareTo(com.gamesafe.ano.a.a("didodvgduz")) == 0) {
            com.gamesafe.ano.c.a();
            return 0;
        }
        if (str.startsWith(com.gamesafe.ano.a.a("ho:"))) {
            com.gamesafe.ano.MainThreadDispatcher2.SendCmd(str.substring(3));
            return 0;
        }
        if (str.startsWith(com.gamesafe.ano.a.a("dia_xg:"))) {
            a(str.substring(7));
            return 0;
        }
        if (str.startsWith(com.gamesafe.ano.a.a("hnbwjs:")) || str.startsWith(com.gamesafe.ano.a.a("cdyz_hnbwjs:"))) {
            com.gamesafe.ano.h.a().a(str);
            return 0;
        }
        if (str.startsWith(com.gamesafe.ano.a.a("kjk_rdi:"))) {
            b(str.substring(8));
            return 0;
        }
        com.gamesafe.ano.b.a("*#07#:" + str);
        return 0;
    }
}
