package com.dts.freefireth.FFNetCommand;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class BaseUtil {
    public static void closeAllCloseable(Closeable... closeableArr) {
        if (closeableArr == null || closeableArr.length <= 0) {
            return;
        }
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
        }
    }
}
