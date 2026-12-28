package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b {
    public static void a(java.lang.String str) {
        try {
            byte[] bytes = str.getBytes(com.gamesafe.ano.a.a("poa-8"));
            if (bytes == null || bytes.length <= 0) {
                return;
            }
            com.gamesafe.ano.AnoSdk.onruntimeinfo(bytes, bytes.length);
        } catch (java.lang.Throwable unused) {
        }
    }

    public static void b(java.lang.String str) throws java.io.UnsupportedEncodingException {
        byte[] bytes = str.getBytes(com.gamesafe.ano.a.a("poa-8"));
        if (bytes == null || bytes.length <= 0) {
            return;
        }
        com.gamesafe.ano.AnoSdk.senddatatosvr(bytes, bytes.length);
    }

    public static java.lang.String c(java.lang.String str) {
        return com.gamesafe.ano.AnoSdk.ioctl(str);
    }

    public static void d(java.lang.String str) {
        a("*#06#:" + str);
    }
}
