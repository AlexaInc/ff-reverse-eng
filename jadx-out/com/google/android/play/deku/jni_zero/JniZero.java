package com.google.android.play.deku.jni_zero;

/* loaded from: /home/user/ff_apk/classes.dex */
public class JniZero {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static boolean sInitialized;
    private static java.lang.ClassLoader sPendingJniClassLoader;

    interface a {
        void a(java.lang.ClassLoader classLoader);
    }

    private static void crashIfMultiplexingMisaligned(long j9, long j10) {
        try {
            long j11 = java.lang.Class.forName("J.N").getField("WHOLE_HASH").getLong(null);
            long j12 = java.lang.Class.forName("J.N").getField("PRIORITY_HASH").getLong(null);
            if (j11 != j9 && j11 != j10 && j12 != j9) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(j9).length() + 55 + java.lang.String.valueOf(j10).length() + 7 + java.lang.String.valueOf(j11).length() + 4 + java.lang.String.valueOf(j12).length());
                sb.append("JNI Zero multiplexing hashes do not align. Native: ");
                sb.append(j9);
                sb.append(" or ");
                sb.append(j10);
                sb.append(" Java: ");
                sb.append(j11);
                sb.append(" or ");
                sb.append(j12);
                throw new java.lang.RuntimeException(sb.toString());
            }
        } catch (java.lang.ReflectiveOperationException unused) {
        }
    }

    private static java.lang.Object[] init() {
        sInitialized = true;
        java.lang.ClassLoader classLoader = sPendingJniClassLoader;
        if (classLoader != null) {
            sPendingJniClassLoader = null;
        } else {
            classLoader = com.google.android.play.deku.jni_zero.JniZero.class.getClassLoader();
        }
        return new java.lang.Object[]{java.util.Collections.EMPTY_LIST, java.util.Collections.EMPTY_MAP, classLoader};
    }

    public static void setJniClassLoader(@androidx.annotation.NonNull java.lang.ClassLoader classLoader) {
        if (sInitialized) {
            com.google.android.play.deku.jni_zero.JniZeroJni.b().a(classLoader);
        } else {
            sPendingJniClassLoader = classLoader;
        }
    }
}
