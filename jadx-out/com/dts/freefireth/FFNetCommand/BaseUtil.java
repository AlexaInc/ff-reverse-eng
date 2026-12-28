package com.dts.freefireth.FFNetCommand;

/* loaded from: /home/user/ff_apk/classes.dex */
public class BaseUtil {
    public static void closeAllCloseable(java.io.Closeable... closeableArr) {
        if (closeableArr == null || closeableArr.length <= 0) {
            return;
        }
        for (java.io.Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (java.io.IOException e9) {
                    e9.printStackTrace();
                }
            }
        }
    }
}
