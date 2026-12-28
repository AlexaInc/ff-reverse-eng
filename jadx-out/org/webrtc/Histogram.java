package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
class Histogram {
    private final long handle;

    private Histogram(long j9) {
        this.handle = j9;
    }

    public static org.webrtc.Histogram createCounts(java.lang.String str, int i9, int i10, int i11) {
        return new org.webrtc.Histogram(nativeCreateCounts(str, i9, i10, i11));
    }

    public static org.webrtc.Histogram createEnumeration(java.lang.String str, int i9) {
        return new org.webrtc.Histogram(nativeCreateEnumeration(str, i9));
    }

    private static native void nativeAddSample(long j9, int i9);

    private static native long nativeCreateCounts(java.lang.String str, int i9, int i10, int i11);

    private static native long nativeCreateEnumeration(java.lang.String str, int i9);

    public void addSample(int i9) {
        nativeAddSample(this.handle, i9);
    }
}
