package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class BuiltinAudioDecoderFactoryFactory implements org.webrtc.AudioDecoderFactoryFactory {
    private static native long nativeCreateBuiltinAudioDecoderFactory();

    @Override // org.webrtc.AudioDecoderFactoryFactory
    public long createNativeAudioDecoderFactory() {
        return nativeCreateBuiltinAudioDecoderFactory();
    }
}
