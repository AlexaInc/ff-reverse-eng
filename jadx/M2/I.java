package M2;

import org.webrtc.IceCandidate;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface I {
    void onAddRemoteStream(MediaStream mediaStream);

    void onIceCandidate(IceCandidate iceCandidate);

    void onIceRestartSdpSetSuccess(SessionDescription sessionDescription);

    void onLocalSdpCreateFailure(String str);

    void onLocalSdpSetFailure(String str);

    void onLocalSdpSetSuccess(SessionDescription sessionDescription);

    void onRemoveRemoteStream();

    void onSignalingSpeakingStart();

    void onSignalingSpeakingStop();

    void onSpeakingStart();

    void onSpeakingStop();

    void onStatusChanged(PeerConnection.IceConnectionState iceConnectionState);
}
