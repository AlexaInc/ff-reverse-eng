package com.google.android.play.deku.jni_zero;

import androidx.annotation.NonNull;
import java.util.Collections;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class JniZero {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static boolean sInitialized;
    private static ClassLoader sPendingJniClassLoader;

    interface a {
        void a(ClassLoader classLoader);
    }

    private static void crashIfMultiplexingMisaligned(long j5, long j6) {
        try {
            long j7 = Class.forName("J.N").getField("WHOLE_HASH").getLong(null);
            long j8 = Class.forName("J.N").getField("PRIORITY_HASH").getLong(null);
            if (j7 != j5 && j7 != j6 && j8 != j5) {
                StringBuilder sb = new StringBuilder(String.valueOf(j5).length() + 55 + String.valueOf(j6).length() + 7 + String.valueOf(j7).length() + 4 + String.valueOf(j8).length());
                sb.append("JNI Zero multiplexing hashes do not align. Native: ");
                sb.append(j5);
                sb.append(" or ");
                sb.append(j6);
                sb.append(" Java: ");
                sb.append(j7);
                sb.append(" or ");
                sb.append(j8);
                throw new RuntimeException(sb.toString());
            }
        } catch (ReflectiveOperationException unused) {
        }
    }

    private static Object[] init() {
        sInitialized = true;
        ClassLoader classLoader = sPendingJniClassLoader;
        if (classLoader != null) {
            sPendingJniClassLoader = null;
        } else {
            classLoader = JniZero.class.getClassLoader();
        }
        return new Object[]{Collections.EMPTY_LIST, Collections.EMPTY_MAP, classLoader};
    }

    public static void setJniClassLoader(@NonNull ClassLoader classLoader) {
        if (sInitialized) {
            JniZeroJni.b().a(classLoader);
        } else {
            sPendingJniClassLoader = classLoader;
        }
    }
}
