package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class BuiltinAudioEncoderFactoryFactory implements org.webrtc.AudioEncoderFactoryFactory {
    private static native long nativeCreateBuiltinAudioEncoderFactory();

    @Override // org.webrtc.AudioEncoderFactoryFactory
    public long createNativeAudioEncoderFactory() {
        return nativeCreateBuiltinAudioEncoderFactory();
    }
}
