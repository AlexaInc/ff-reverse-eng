package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MediaSource {
    private long nativeSource;
    private final org.webrtc.RefCountDelegate refCountDelegate;

    public enum State {
        INITIALIZING,
        LIVE,
        ENDED,
        MUTED;

        @org.webrtc.CalledByNative("State")
        static org.webrtc.MediaSource.State fromNativeIndex(int i9) {
            return values()[i9];
        }
    }

    public MediaSource(final long j9) {
        this.refCountDelegate = new org.webrtc.RefCountDelegate(new java.lang.Runnable() { // from class: org.webrtc.c
            @Override // java.lang.Runnable
            public final void run() {
                org.webrtc.JniCommon.nativeReleaseRef(j9);
            }
        });
        this.nativeSource = j9;
    }

    private void checkMediaSourceExists() {
        if (this.nativeSource == 0) {
            throw new java.lang.IllegalStateException("MediaSource has been disposed.");
        }
    }

    private static native org.webrtc.MediaSource.State nativeGetState(long j9);

    public void dispose() {
        checkMediaSourceExists();
        this.refCountDelegate.release();
        this.nativeSource = 0L;
    }

    protected long getNativeMediaSource() {
        checkMediaSourceExists();
        return this.nativeSource;
    }

    public boolean isDisposed() {
        return this.nativeSource == 0;
    }

    void runWithReference(java.lang.Runnable runnable) {
        if (this.refCountDelegate.safeRetain()) {
            try {
                runnable.run();
            } finally {
                this.refCountDelegate.release();
            }
        }
    }

    public org.webrtc.MediaSource.State state() {
        checkMediaSourceExists();
        return nativeGetState(this.nativeSource);
    }
}
