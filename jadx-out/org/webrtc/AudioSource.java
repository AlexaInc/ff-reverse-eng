package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class AudioSource extends org.webrtc.MediaSource {
    public AudioSource(long j9) {
        super(j9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateConstraints$0(org.webrtc.MediaConstraints mediaConstraints) {
        nativeUpdateConstraints(getNativeAudioSource(), mediaConstraints);
    }

    private static native void nativeUpdateConstraints(long j9, org.webrtc.MediaConstraints mediaConstraints);

    long getNativeAudioSource() {
        return getNativeMediaSource();
    }

    public void updateConstraints(final org.webrtc.MediaConstraints mediaConstraints) {
        if (mediaConstraints == null) {
            throw new java.lang.IllegalArgumentException("MediaConstraints may not be null.");
        }
        runWithReference(new java.lang.Runnable() { // from class: org.webrtc.a
            @Override // java.lang.Runnable
            public final void run() {
                org.webrtc.AudioSource.this.lambda$updateConstraints$0(mediaConstraints);
            }
        });
    }
}
