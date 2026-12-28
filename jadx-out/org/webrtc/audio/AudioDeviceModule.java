package org.webrtc.audio;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface AudioDeviceModule {
    long getNativeAudioDeviceModulePointer();

    void release();

    void setMicrophoneMute(boolean z9);

    boolean setNoiseSuppressorEnabled(boolean z9);

    boolean setPreferredMicrophoneFieldDimension(float f9);

    void setSpeakerMute(boolean z9);
}
