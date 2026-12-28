package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
class JniHelper {
    JniHelper() {
    }

    @org.webrtc.CalledByNative
    static java.lang.Object getKey(java.util.Map.Entry entry) {
        return entry.getKey();
    }

    @org.webrtc.CalledByNative
    static byte[] getStringBytes(java.lang.String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (java.io.UnsupportedEncodingException unused) {
            throw new java.lang.RuntimeException("ISO-8859-1 is unsupported");
        }
    }

    @org.webrtc.CalledByNative
    static java.lang.Object getStringClass() {
        return java.lang.String.class;
    }

    @org.webrtc.CalledByNative
    static java.lang.Object getValue(java.util.Map.Entry entry) {
        return entry.getValue();
    }
}
