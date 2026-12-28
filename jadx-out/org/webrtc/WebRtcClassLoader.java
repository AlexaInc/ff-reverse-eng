package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
class WebRtcClassLoader {
    WebRtcClassLoader() {
    }

    @org.webrtc.CalledByNative
    static java.lang.Object getClassLoader() {
        java.lang.ClassLoader classLoader = org.webrtc.WebRtcClassLoader.class.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        throw new java.lang.RuntimeException("Failed to get WebRTC class loader.");
    }
}
