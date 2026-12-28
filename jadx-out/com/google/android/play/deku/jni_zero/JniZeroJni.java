package com.google.android.play.deku.jni_zero;

/* loaded from: /home/user/ff_apk/classes.dex */
class JniZeroJni implements com.google.android.play.deku.jni_zero.JniZero.a {
    JniZeroJni() {
    }

    public static com.google.android.play.deku.jni_zero.JniZero.a b() {
        return new com.google.android.play.deku.jni_zero.JniZeroJni();
    }

    private static native void nativeSetJniClassLoader(java.lang.Object obj);

    @Override // com.google.android.play.deku.jni_zero.JniZero.a
    public void a(java.lang.ClassLoader classLoader) {
        nativeSetJniClassLoader(classLoader);
    }
}
