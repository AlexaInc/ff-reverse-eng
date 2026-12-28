package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class CallSessionFileRotatingLogSink {
    private long nativeSink;

    public CallSessionFileRotatingLogSink(java.lang.String str, int i9, org.webrtc.Logging.Severity severity) {
        if (str == null) {
            throw new java.lang.IllegalArgumentException("dirPath may not be null.");
        }
        this.nativeSink = nativeAddSink(str, i9, severity.ordinal());
    }

    public static byte[] getLogData(java.lang.String str) {
        if (str != null) {
            return nativeGetLogData(str);
        }
        throw new java.lang.IllegalArgumentException("dirPath may not be null.");
    }

    private static native long nativeAddSink(java.lang.String str, int i9, int i10);

    private static native void nativeDeleteSink(long j9);

    private static native byte[] nativeGetLogData(java.lang.String str);

    public void dispose() {
        long j9 = this.nativeSink;
        if (j9 != 0) {
            nativeDeleteSink(j9);
            this.nativeSink = 0L;
        }
    }
}
