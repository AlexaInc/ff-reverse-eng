package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class AudioTrack extends org.webrtc.MediaStreamTrack {
    public AudioTrack(long j9) {
        super(j9);
    }

    private static native void nativeSetVolume(long j9, double d9);

    long getNativeAudioTrack() {
        return getNativeMediaStreamTrack();
    }

    public void setVolume(double d9) {
        nativeSetVolume(getNativeAudioTrack(), d9);
    }
}
