package com.google.android.play.deku.jni_zero;

import com.google.android.play.deku.jni_zero.JniZero;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class JniZeroJni implements JniZero.a {
    JniZeroJni() {
    }

    public static JniZero.a b() {
        return new JniZeroJni();
    }

    private static native void nativeSetJniClassLoader(Object obj);

    @Override // com.google.android.play.deku.jni_zero.JniZero.a
    public void a(ClassLoader classLoader) {
        nativeSetJniClassLoader(classLoader);
    }
}
