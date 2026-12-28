package org.jni_zero;

@org.jni_zero.JNINamespace("jni_zero")
/* loaded from: /home/user/ff_apk/classes3.dex */
public class JniInit {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @org.jni_zero.CalledByNative
    private static void crashIfMultiplexingMisaligned(long j9, long j10) {
        try {
            long j11 = java.lang.Class.forName("J.N").getField("WHOLE_HASH").getLong(null);
            long j12 = java.lang.Class.forName("J.N").getField("PRIORITY_HASH").getLong(null);
            if (j11 != j9 && j11 != j10 && j12 != j9) {
                throw new java.lang.RuntimeException("JNI Zero multiplexing hashes do not align. Native: " + j9 + " or " + j10 + " Java: " + j11 + " or " + j12);
            }
        } catch (java.lang.ReflectiveOperationException unused) {
        }
    }

    @org.jni_zero.CalledByNative
    private static java.lang.Object[] init() {
        return new java.lang.Object[]{java.util.Collections.EMPTY_LIST, java.util.Collections.EMPTY_MAP};
    }
}
