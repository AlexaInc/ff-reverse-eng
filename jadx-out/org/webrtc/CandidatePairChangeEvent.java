package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class CandidatePairChangeEvent {
    public final int estimatedDisconnectedTimeMs;
    public final int lastDataReceivedMs;
    public final org.webrtc.IceCandidate local;
    public final java.lang.String reason;
    public final org.webrtc.IceCandidate remote;

    @org.webrtc.CalledByNative
    CandidatePairChangeEvent(org.webrtc.IceCandidate iceCandidate, org.webrtc.IceCandidate iceCandidate2, int i9, java.lang.String str, int i10) {
        this.local = iceCandidate;
        this.remote = iceCandidate2;
        this.lastDataReceivedMs = i9;
        this.reason = str;
        this.estimatedDisconnectedTimeMs = i10;
    }
}
