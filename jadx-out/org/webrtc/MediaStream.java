package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MediaStream {
    private static final java.lang.String TAG = "MediaStream";
    private long nativeStream;
    public final java.util.List<org.webrtc.AudioTrack> audioTracks = new java.util.ArrayList();
    public final java.util.List<org.webrtc.VideoTrack> videoTracks = new java.util.ArrayList();
    public final java.util.List<org.webrtc.VideoTrack> preservedVideoTracks = new java.util.ArrayList();

    @org.webrtc.CalledByNative
    public MediaStream(long j9) {
        this.nativeStream = j9;
    }

    private void checkMediaStreamExists() {
        if (this.nativeStream == 0) {
            throw new java.lang.IllegalStateException("MediaStream has been disposed.");
        }
    }

    private static native boolean nativeAddAudioTrackToNativeStream(long j9, long j10);

    private static native boolean nativeAddVideoTrackToNativeStream(long j9, long j10);

    private static native java.lang.String nativeGetId(long j9);

    private static native boolean nativeRemoveAudioTrack(long j9, long j10);

    private static native boolean nativeRemoveVideoTrack(long j9, long j10);

    private static void removeMediaStreamTrack(java.util.List<? extends org.webrtc.MediaStreamTrack> list, long j9) {
        java.util.Iterator<? extends org.webrtc.MediaStreamTrack> it = list.iterator();
        while (it.hasNext()) {
            org.webrtc.MediaStreamTrack next = it.next();
            if (next.getNativeMediaStreamTrack() == j9) {
                next.dispose();
                it.remove();
                return;
            }
        }
        org.webrtc.Logging.e(TAG, "Couldn't not find track");
    }

    @org.webrtc.CalledByNative
    void addNativeAudioTrack(long j9) {
        this.audioTracks.add(new org.webrtc.AudioTrack(j9));
    }

    @org.webrtc.CalledByNative
    void addNativeVideoTrack(long j9) {
        this.videoTracks.add(new org.webrtc.VideoTrack(j9));
    }

    public boolean addPreservedTrack(org.webrtc.VideoTrack videoTrack) {
        checkMediaStreamExists();
        if (!nativeAddVideoTrackToNativeStream(this.nativeStream, videoTrack.getNativeVideoTrack())) {
            return false;
        }
        this.preservedVideoTracks.add(videoTrack);
        return true;
    }

    public boolean addTrack(org.webrtc.AudioTrack audioTrack) {
        checkMediaStreamExists();
        if (!nativeAddAudioTrackToNativeStream(this.nativeStream, audioTrack.getNativeAudioTrack())) {
            return false;
        }
        this.audioTracks.add(audioTrack);
        return true;
    }

    @org.webrtc.CalledByNative
    public void dispose() {
        checkMediaStreamExists();
        while (!this.audioTracks.isEmpty()) {
            org.webrtc.AudioTrack audioTrack = this.audioTracks.get(0);
            removeTrack(audioTrack);
            audioTrack.dispose();
        }
        while (!this.videoTracks.isEmpty()) {
            org.webrtc.VideoTrack videoTrack = this.videoTracks.get(0);
            removeTrack(videoTrack);
            videoTrack.dispose();
        }
        while (!this.preservedVideoTracks.isEmpty()) {
            removeTrack(this.preservedVideoTracks.get(0));
        }
        org.webrtc.JniCommon.nativeReleaseRef(this.nativeStream);
        this.nativeStream = 0L;
    }

    public java.lang.String getId() {
        checkMediaStreamExists();
        return nativeGetId(this.nativeStream);
    }

    long getNativeMediaStream() {
        checkMediaStreamExists();
        return this.nativeStream;
    }

    @org.webrtc.CalledByNative
    void removeAudioTrack(long j9) {
        removeMediaStreamTrack(this.audioTracks, j9);
    }

    public boolean removeTrack(org.webrtc.AudioTrack audioTrack) {
        checkMediaStreamExists();
        this.audioTracks.remove(audioTrack);
        return nativeRemoveAudioTrack(this.nativeStream, audioTrack.getNativeAudioTrack());
    }

    @org.webrtc.CalledByNative
    void removeVideoTrack(long j9) {
        removeMediaStreamTrack(this.videoTracks, j9);
    }

    public java.lang.String toString() {
        return "[" + getId() + ":A=" + this.audioTracks.size() + ":V=" + this.videoTracks.size() + "]";
    }

    public boolean addTrack(org.webrtc.VideoTrack videoTrack) {
        checkMediaStreamExists();
        if (!nativeAddVideoTrackToNativeStream(this.nativeStream, videoTrack.getNativeVideoTrack())) {
            return false;
        }
        this.videoTracks.add(videoTrack);
        return true;
    }

    public boolean removeTrack(org.webrtc.VideoTrack videoTrack) {
        checkMediaStreamExists();
        this.videoTracks.remove(videoTrack);
        this.preservedVideoTracks.remove(videoTrack);
        return nativeRemoveVideoTrack(this.nativeStream, videoTrack.getNativeVideoTrack());
    }
}
