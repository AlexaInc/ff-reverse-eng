package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RtpTransceiver {
    private org.webrtc.RtpReceiver cachedReceiver;
    private org.webrtc.RtpSender cachedSender;
    private volatile long nativeRtpTransceiver;

    public enum RtpTransceiverDirection {
        SEND_RECV(0),
        SEND_ONLY(1),
        RECV_ONLY(2),
        INACTIVE(3),
        STOPPED(4);

        private final int nativeIndex;

        RtpTransceiverDirection(int i9) {
            this.nativeIndex = i9;
        }

        @org.webrtc.CalledByNative("RtpTransceiverDirection")
        static org.webrtc.RtpTransceiver.RtpTransceiverDirection fromNativeIndex(int i9) {
            for (org.webrtc.RtpTransceiver.RtpTransceiverDirection rtpTransceiverDirection : values()) {
                if (rtpTransceiverDirection.getNativeIndex() == i9) {
                    return rtpTransceiverDirection;
                }
            }
            throw new java.lang.IllegalArgumentException("Uknown native RtpTransceiverDirection type" + i9);
        }

        @org.webrtc.CalledByNative("RtpTransceiverDirection")
        int getNativeIndex() {
            return this.nativeIndex;
        }
    }

    public static final class RtpTransceiverInit {
        private final org.webrtc.RtpTransceiver.RtpTransceiverDirection direction;
        private final java.util.List<org.webrtc.RtpParameters.Encoding> sendEncodings;
        private final java.util.List<java.lang.String> streamIds;

        public RtpTransceiverInit() {
            this(org.webrtc.RtpTransceiver.RtpTransceiverDirection.SEND_RECV);
        }

        @org.webrtc.CalledByNative("RtpTransceiverInit")
        int getDirectionNativeIndex() {
            return this.direction.getNativeIndex();
        }

        @org.webrtc.CalledByNative("RtpTransceiverInit")
        java.util.List<org.webrtc.RtpParameters.Encoding> getSendEncodings() {
            return new java.util.ArrayList(this.sendEncodings);
        }

        @org.webrtc.CalledByNative("RtpTransceiverInit")
        java.util.List<java.lang.String> getStreamIds() {
            return new java.util.ArrayList(this.streamIds);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public RtpTransceiverInit(org.webrtc.RtpTransceiver.RtpTransceiverDirection r2) {
            /*
                r1 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.<init>(r2, r0, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.webrtc.RtpTransceiver.RtpTransceiverInit.<init>(org.webrtc.RtpTransceiver$RtpTransceiverDirection):void");
        }

        public RtpTransceiverInit(org.webrtc.RtpTransceiver.RtpTransceiverDirection rtpTransceiverDirection, java.util.List<java.lang.String> list) {
            this(rtpTransceiverDirection, list, java.util.Collections.EMPTY_LIST);
        }

        public RtpTransceiverInit(org.webrtc.RtpTransceiver.RtpTransceiverDirection rtpTransceiverDirection, java.util.List<java.lang.String> list, java.util.List<org.webrtc.RtpParameters.Encoding> list2) {
            this.direction = rtpTransceiverDirection;
            this.streamIds = new java.util.ArrayList(list);
            this.sendEncodings = new java.util.ArrayList(list2);
        }
    }

    @org.webrtc.CalledByNative
    protected RtpTransceiver(long j9) {
        this.nativeRtpTransceiver = j9;
        this.cachedSender = nativeGetSender(j9);
        this.cachedReceiver = nativeGetReceiver(j9);
    }

    private static native org.webrtc.RtpTransceiver.RtpTransceiverDirection nativeCurrentDirection(long j9);

    private static native org.webrtc.RtpTransceiver.RtpTransceiverDirection nativeDirection(long j9);

    private static native org.webrtc.MediaStreamTrack.MediaType nativeGetMediaType(long j9);

    private static native java.lang.String nativeGetMid(long j9);

    private static native org.webrtc.RtpReceiver nativeGetReceiver(long j9);

    private static native org.webrtc.RtpSender nativeGetSender(long j9);

    private static native org.webrtc.RtcError nativeSetCodecPreferences(long j9, java.util.List<org.webrtc.RtpCapabilities.CodecCapability> list);

    private static native boolean nativeSetDirection(long j9, org.webrtc.RtpTransceiver.RtpTransceiverDirection rtpTransceiverDirection);

    private static native void nativeStopInternal(long j9);

    private static native void nativeStopStandard(long j9);

    private static native boolean nativeStopped(long j9);

    private long retainNativeHandle() {
        long j9;
        synchronized (this) {
            try {
                j9 = this.nativeRtpTransceiver;
                if (j9 == 0) {
                    throw new java.lang.IllegalStateException("RtpTransceiver has been disposed.");
                }
                org.webrtc.JniCommon.nativeAddRef(j9);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return j9;
    }

    @org.webrtc.CalledByNative
    public synchronized void dispose() {
        long j9 = this.nativeRtpTransceiver;
        if (j9 == 0) {
            return;
        }
        this.nativeRtpTransceiver = 0L;
        this.cachedSender.dispose();
        this.cachedReceiver.dispose();
        org.webrtc.JniCommon.nativeReleaseRef(j9);
    }

    public org.webrtc.RtpTransceiver.RtpTransceiverDirection getCurrentDirection() {
        long retainNativeHandle = retainNativeHandle();
        try {
            return nativeCurrentDirection(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public org.webrtc.RtpTransceiver.RtpTransceiverDirection getDirection() {
        long retainNativeHandle = retainNativeHandle();
        try {
            return nativeDirection(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public org.webrtc.MediaStreamTrack.MediaType getMediaType() {
        long retainNativeHandle = retainNativeHandle();
        try {
            return nativeGetMediaType(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public java.lang.String getMid() {
        long retainNativeHandle = retainNativeHandle();
        try {
            return nativeGetMid(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public org.webrtc.RtpReceiver getReceiver() {
        return this.cachedReceiver;
    }

    public org.webrtc.RtpSender getSender() {
        return this.cachedSender;
    }

    public boolean isStopped() {
        long retainNativeHandle = retainNativeHandle();
        try {
            return nativeStopped(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public org.webrtc.RtcError setCodecPreferences(java.util.List<org.webrtc.RtpCapabilities.CodecCapability> list) {
        long retainNativeHandle = retainNativeHandle();
        try {
            return nativeSetCodecPreferences(retainNativeHandle, list);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public boolean setDirection(org.webrtc.RtpTransceiver.RtpTransceiverDirection rtpTransceiverDirection) {
        long retainNativeHandle = retainNativeHandle();
        try {
            return nativeSetDirection(retainNativeHandle, rtpTransceiverDirection);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public void stop() {
        long retainNativeHandle = retainNativeHandle();
        try {
            nativeStopInternal(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public void stopInternal() {
        long retainNativeHandle = retainNativeHandle();
        try {
            nativeStopInternal(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }

    public void stopStandard() {
        long retainNativeHandle = retainNativeHandle();
        try {
            nativeStopStandard(retainNativeHandle);
        } finally {
            org.webrtc.JniCommon.nativeReleaseRef(retainNativeHandle);
        }
    }
}
