package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class BuiltinWebrtcVad {
    private static final java.lang.String TAG = "BuiltinWebrtcVad";
    private java.nio.ByteBuffer directBuffer;
    private int frameSize;
    private long nativeVad;

    public BuiltinWebrtcVad() {
        try {
            long nativeCreateVad = nativeCreateVad();
            this.nativeVad = nativeCreateVad;
            if (nativeCreateVad == 0) {
                throw new java.lang.IllegalStateException("WebrtcVad native create returned null handle.");
            }
        } catch (java.lang.UnsatisfiedLinkError e9) {
            throw new java.lang.IllegalStateException("WebrtcVad native library is unavailable.", e9);
        }
    }

    private void checkVadExists() {
        if (this.nativeVad == 0) {
            throw new java.lang.IllegalStateException("BuiltinWebrtcVad has been disposed.");
        }
    }

    private static boolean isValidSampleRate(int i9) {
        return i9 == 8000 || i9 == 16000 || i9 == 32000 || i9 == 48000;
    }

    private static native long nativeCreateVad();

    private static native void nativeDisposeVad(long j9);

    private static native int nativeInitVad(long j9);

    private static native int nativeProcess(long j9, int i9, java.nio.ByteBuffer byteBuffer, int i10);

    private static native int nativeSetMode(long j9, int i9);

    public void dispose() {
        long j9 = this.nativeVad;
        if (j9 != 0) {
            try {
                nativeDisposeVad(j9);
            } catch (java.lang.RuntimeException | java.lang.UnsatisfiedLinkError e9) {
                org.webrtc.Logging.w(TAG, "WebrtcVad native dispose failed.", e9);
            }
            this.nativeVad = 0L;
        }
    }

    public void init(int i9, int i10) {
        checkVadExists();
        if (!isValidSampleRate(i9) || (i10 != 10 && i10 != 20 && i10 != 30)) {
            throw new java.lang.IllegalArgumentException("Invalid VAD config: sampleRate=" + i9 + ", frameMs=" + i10);
        }
        int i11 = (i9 * i10) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
        this.frameSize = i11;
        this.directBuffer = java.nio.ByteBuffer.allocateDirect(i11 * 2).order(java.nio.ByteOrder.nativeOrder());
        try {
            int nativeInitVad = nativeInitVad(this.nativeVad);
            if (nativeInitVad == 0) {
                return;
            }
            throw new java.lang.IllegalStateException("WebrtcVad init failed: " + nativeInitVad);
        } catch (java.lang.UnsatisfiedLinkError e9) {
            throw new java.lang.IllegalStateException("WebrtcVad native init is unavailable.", e9);
        }
    }

    public boolean isDisposed() {
        return this.nativeVad == 0;
    }

    public int process(int i9, byte[] bArr, int i10) {
        int i11;
        checkVadExists();
        if (this.directBuffer == null || this.frameSize <= 0) {
            throw new java.lang.IllegalStateException("BuiltinWebrtcVad has not been initialized.");
        }
        if (!isValidSampleRate(i9) || i10 <= 0 || bArr == null || bArr.length != (i11 = i10 * 2) || i11 > this.directBuffer.capacity()) {
            throw new java.lang.IllegalArgumentException("Audio frame size mismatch. Expected " + (i10 * 2) + " bytes");
        }
        this.directBuffer.put(bArr);
        try {
            return nativeProcess(this.nativeVad, i9, this.directBuffer, i10);
        } catch (java.lang.UnsatisfiedLinkError e9) {
            throw new java.lang.IllegalStateException("WebrtcVad native process is unavailable.", e9);
        }
    }

    public void setMode(int i9) {
        checkVadExists();
        if (i9 < 0 || i9 > 3) {
            throw new java.lang.IllegalArgumentException("Invalid VAD mode: " + i9);
        }
        try {
            int nativeSetMode = nativeSetMode(this.nativeVad, i9);
            if (nativeSetMode == 0) {
                return;
            }
            throw new java.lang.IllegalArgumentException("WebrtcVad setMode failed: " + nativeSetMode);
        } catch (java.lang.UnsatisfiedLinkError e9) {
            throw new java.lang.IllegalStateException("WebrtcVad native setMode is unavailable.", e9);
        }
    }
}
