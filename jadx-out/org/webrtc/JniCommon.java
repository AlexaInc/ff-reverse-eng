package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JniCommon {
    public static native void nativeAddRef(long j9);

    public static native java.nio.ByteBuffer nativeAllocateByteBuffer(int i9);

    public static native void nativeFreeByteBuffer(java.nio.ByteBuffer byteBuffer);

    public static native void nativeReleaseRef(long j9);
}
