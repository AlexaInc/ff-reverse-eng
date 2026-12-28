package com.google.android.gms.common.util;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class l {
    public static void a(java.io.Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.io.IOException unused) {
            }
        }
    }
}
