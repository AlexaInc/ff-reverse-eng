package org.jni_zero;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JniTestInstanceHolder {
    static java.util.ArrayList<org.jni_zero.JniTestInstanceHolder> sAllOverrides;
    public java.lang.Object value;

    private JniTestInstanceHolder() {
    }

    public static synchronized org.jni_zero.JniTestInstanceHolder create() {
        org.jni_zero.JniTestInstanceHolder jniTestInstanceHolder;
        synchronized (org.jni_zero.JniTestInstanceHolder.class) {
            try {
                if (sAllOverrides == null) {
                    sAllOverrides = new java.util.ArrayList<>();
                }
                jniTestInstanceHolder = new org.jni_zero.JniTestInstanceHolder();
                sAllOverrides.add(jniTestInstanceHolder);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return jniTestInstanceHolder;
    }
}
