package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MediaStreamTrack {
    public static final java.lang.String AUDIO_TRACK_KIND = "audio";
    public static final java.lang.String VIDEO_TRACK_KIND = "video";
    private long nativeTrack;

    public enum MediaType {
        MEDIA_TYPE_AUDIO(0),
        MEDIA_TYPE_VIDEO(1);

        private final int nativeIndex;

        MediaType(int i9) {
            this.nativeIndex = i9;
        }

        @org.webrtc.CalledByNative("MediaType")
        static org.webrtc.MediaStreamTrack.MediaType fromNativeIndex(int i9) {
            for (org.webrtc.MediaStreamTrack.MediaType mediaType : values()) {
                if (mediaType.getNative() == i9) {
                    return mediaType;
                }
            }
            throw new java.lang.IllegalArgumentException("Unknown native media type: " + i9);
        }

        @org.webrtc.CalledByNative("MediaType")
        int getNative() {
            return this.nativeIndex;
        }
    }

    public enum State {
        LIVE,
        ENDED;

        @org.webrtc.CalledByNative("State")
        static org.webrtc.MediaStreamTrack.State fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    public MediaStreamTrack(long j9) {
        if (j9 == 0) {
            throw new java.lang.IllegalArgumentException("nativeTrack may not be null");
        }
        this.nativeTrack = j9;
    }

    private void checkMediaStreamTrackExists() {
        if (this.nativeTrack == 0) {
            throw new java.lang.IllegalStateException("MediaStreamTrack has been disposed.");
        }
    }

    static org.webrtc.MediaStreamTrack createMediaStreamTrack(long j9) {
        if (j9 == 0) {
            return null;
        }
        java.lang.String nativeGetKind = nativeGetKind(j9);
        if (nativeGetKind.equals(AUDIO_TRACK_KIND)) {
            return new org.webrtc.AudioTrack(j9);
        }
        if (nativeGetKind.equals(VIDEO_TRACK_KIND)) {
            return new org.webrtc.VideoTrack(j9);
        }
        return null;
    }

    private static native boolean nativeGetEnabled(long j9);

    private static native java.lang.String nativeGetId(long j9);

    private static native java.lang.String nativeGetKind(long j9);

    private static native org.webrtc.MediaStreamTrack.State nativeGetState(long j9);

    private static native boolean nativeSetEnabled(long j9, boolean z9);

    public void dispose() {
        checkMediaStreamTrackExists();
        org.webrtc.JniCommon.nativeReleaseRef(this.nativeTrack);
        this.nativeTrack = 0L;
    }

    public boolean enabled() {
        checkMediaStreamTrackExists();
        return nativeGetEnabled(this.nativeTrack);
    }

    long getNativeMediaStreamTrack() {
        checkMediaStreamTrackExists();
        return this.nativeTrack;
    }

    public java.lang.String id() {
        checkMediaStreamTrackExists();
        return nativeGetId(this.nativeTrack);
    }

    public boolean isDisposed() {
        return this.nativeTrack == 0;
    }

    public java.lang.String kind() {
        checkMediaStreamTrackExists();
        return nativeGetKind(this.nativeTrack);
    }

    public boolean setEnabled(boolean z9) {
        checkMediaStreamTrackExists();
        return nativeSetEnabled(this.nativeTrack, z9);
    }

    public org.webrtc.MediaStreamTrack.State state() {
        checkMediaStreamTrackExists();
        return nativeGetState(this.nativeTrack);
    }
}
