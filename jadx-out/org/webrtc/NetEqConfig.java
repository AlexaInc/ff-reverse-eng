package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class NetEqConfig {
    private static final int DEFAULT_POSTPONE_DECODING_LEVEL = 10;
    private static final java.lang.String TAG = "NetEqConfig";

    public static int getPostponeDecodingLevel() {
        try {
            return nativeGetPostponeDecodingLevel();
        } catch (java.lang.RuntimeException | java.lang.UnsatisfiedLinkError e9) {
            org.webrtc.Logging.w(TAG, "Failed to get NetEQ postpone decoding level.", e9);
            return 10;
        }
    }

    private static native int nativeGetPostponeDecodingLevel();

    private static native void nativeSetPostponeDecodingLevel(int i9);

    public static void setPostponeDecodingLevel(int i9) {
        try {
            nativeSetPostponeDecodingLevel(java.lang.Math.max(0, java.lang.Math.min(100, i9)));
        } catch (java.lang.RuntimeException | java.lang.UnsatisfiedLinkError e9) {
            org.webrtc.Logging.w(TAG, "Failed to set NetEQ postpone decoding level.", e9);
        }
    }
}
