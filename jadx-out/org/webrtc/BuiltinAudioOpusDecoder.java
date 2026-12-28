package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class BuiltinAudioOpusDecoder {
    private long nativeDecoder;

    public BuiltinAudioOpusDecoder(int i9, int i10) {
        this.nativeDecoder = nativeCreateAudioOpusDecoder(i9, i10);
    }

    private void checkAudioOpusDecoderExists() {
        if (this.nativeDecoder == 0) {
            throw new java.lang.IllegalStateException("BuiltinAudioOpusDecoder has been disposed.");
        }
    }

    private static native long nativeCreateAudioOpusDecoder(int i9, int i10);

    private static native short[] nativeDecoder(long j9, java.nio.ByteBuffer byteBuffer, int i9, int i10, int i11);

    private static native void nativeDisposeAudioOpusDecoder(long j9);

    public short[] decode(byte[] bArr, int i9, int i10) {
        if (bArr.length == 0) {
            return null;
        }
        checkAudioOpusDecoderExists();
        java.nio.ByteBuffer order = java.nio.ByteBuffer.allocateDirect(bArr.length).order(java.nio.ByteOrder.nativeOrder());
        order.put(bArr);
        return nativeDecoder(this.nativeDecoder, order, bArr.length, i9, i10);
    }

    public void dispose() {
        checkAudioOpusDecoderExists();
        nativeDisposeAudioOpusDecoder(this.nativeDecoder);
        this.nativeDecoder = 0L;
    }

    public boolean isDisposed() {
        return this.nativeDecoder == 0;
    }
}
