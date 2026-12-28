package M2;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface I {
    void onAddRemoteStream(org.webrtc.MediaStream mediaStream);

    void onIceCandidate(org.webrtc.IceCandidate iceCandidate);

    void onIceRestartSdpSetSuccess(org.webrtc.SessionDescription sessionDescription);

    void onLocalSdpCreateFailure(java.lang.String str);

    void onLocalSdpSetFailure(java.lang.String str);

    void onLocalSdpSetSuccess(org.webrtc.SessionDescription sessionDescription);

    void onRemoveRemoteStream();

    void onSignalingSpeakingStart();

    void onSignalingSpeakingStop();

    void onSpeakingStart();

    void onSpeakingStop();

    void onStatusChanged(org.webrtc.PeerConnection.IceConnectionState iceConnectionState);
}
