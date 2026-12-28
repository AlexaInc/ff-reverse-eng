package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface RefCounted {
    @org.webrtc.CalledByNative
    void release();

    @org.webrtc.CalledByNative
    void retain();
}
