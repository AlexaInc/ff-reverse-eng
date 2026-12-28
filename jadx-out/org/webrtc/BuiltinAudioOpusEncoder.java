package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class BuiltinAudioOpusEncoder {
    public static final int MODE_AUDIO = 1;
    public static final int MODE_VOIP = 0;
    private static final java.lang.String TAG = "BuiltinAudioOpusEncoder";
    private final int channels;
    private final int frameSizeMs;
    private long nativeEncoder;
    private int rtpTimestamp;
    private final int sampleRate;

    public BuiltinAudioOpusEncoder(int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        if (isValidFrameSizeMs(i9) && isValidSampleRate(i11) && ((i12 == 1 || i12 == 2) && ((i13 == 0 || i13 == 1) && i14 >= 0 && i14 <= 10 && i15 > 0))) {
            this.frameSizeMs = i9;
            this.sampleRate = i11;
            this.channels = i12;
            try {
                long nativeCreateAudioOpusEncoder = nativeCreateAudioOpusEncoder(i9, i10, i11, i12, i13, i14, i15);
                this.nativeEncoder = nativeCreateAudioOpusEncoder;
                if (nativeCreateAudioOpusEncoder == 0) {
                    throw new java.lang.IllegalStateException("AudioOpusEncoder native create returned null handle.");
                }
                this.rtpTimestamp = 0;
                return;
            } catch (java.lang.UnsatisfiedLinkError e9) {
                throw new java.lang.IllegalStateException("AudioOpusEncoder native library is unavailable.", e9);
            }
        }
        throw new java.lang.IllegalArgumentException("Invalid Opus encoder config: frameSizeMs=" + i9 + ", sampleRate=" + i11 + ", channels=" + i12 + ", mode=" + i13 + ", complexity=" + i14 + ", bitrate=" + i15);
    }

    private void checkAudioOpusEncoderExists() {
        if (this.nativeEncoder == 0) {
            throw new java.lang.IllegalStateException("BuiltinAudioOpusEncoder has been disposed.");
        }
    }

    private static boolean isValidFrameSizeMs(int i9) {
        return i9 == 10 || i9 == 20 || i9 == 40 || i9 == 60;
    }

    private static boolean isValidSampleRate(int i9) {
        return i9 == 8000 || i9 == 16000 || i9 == 32000 || i9 == 48000;
    }

    private static native long nativeCreateAudioOpusEncoder(int i9, int i10, int i11, int i12, int i13, int i14, int i15);

    private static native void nativeDisposeAudioOpusEncoder(long j9);

    private static native byte[] nativeEncode(long j9, int i9, java.nio.ByteBuffer byteBuffer, int i10);

    private byte[] nativeEncodeSafely(java.nio.ByteBuffer byteBuffer) {
        try {
            byte[] nativeEncode = nativeEncode(this.nativeEncoder, this.rtpTimestamp, byteBuffer, byteBuffer.capacity());
            return nativeEncode == null ? new byte[0] : nativeEncode;
        } catch (java.lang.UnsatisfiedLinkError e9) {
            throw new java.lang.IllegalStateException("AudioOpusEncoder native encode is unavailable.", e9);
        }
    }

    public void dispose() {
        long j9 = this.nativeEncoder;
        if (j9 == 0) {
            return;
        }
        try {
            nativeDisposeAudioOpusEncoder(j9);
        } catch (java.lang.RuntimeException | java.lang.UnsatisfiedLinkError e9) {
            org.webrtc.Logging.w(TAG, "AudioOpusEncoder native dispose failed.", e9);
        }
        this.nativeEncoder = 0L;
    }

    public byte[] encode(short[] sArr) throws java.lang.IllegalArgumentException {
        checkAudioOpusEncoderExists();
        if (sArr == null || sArr.length == 0) {
            throw new java.lang.IllegalArgumentException("bytes is null or empty");
        }
        java.nio.ByteBuffer order = java.nio.ByteBuffer.allocateDirect(sArr.length * 2).order(java.nio.ByteOrder.nativeOrder());
        order.asShortBuffer().put(sArr);
        byte[] nativeEncodeSafely = nativeEncodeSafely(order);
        this.rtpTimestamp += ((this.frameSizeMs * this.sampleRate) * this.channels) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
        return nativeEncodeSafely;
    }

    public boolean isDisposed() {
        return this.nativeEncoder == 0;
    }

    public byte[] encode(byte[] bArr) throws java.lang.IllegalArgumentException {
        checkAudioOpusEncoderExists();
        if (bArr != null && bArr.length != 0) {
            if (bArr.length % 2 == 0) {
                java.nio.ByteBuffer order = java.nio.ByteBuffer.allocateDirect(bArr.length).order(java.nio.ByteOrder.nativeOrder());
                order.put(bArr);
                byte[] nativeEncodeSafely = nativeEncodeSafely(order);
                this.rtpTimestamp += ((this.frameSizeMs * this.sampleRate) * this.channels) / com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
                return nativeEncodeSafely;
            }
            throw new java.lang.IllegalArgumentException("len(bytes) %2 !=0");
        }
        throw new java.lang.IllegalArgumentException("bytes is null or empty");
    }
}
