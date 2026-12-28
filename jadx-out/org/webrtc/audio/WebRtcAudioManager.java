package org.webrtc.audio;

/* loaded from: /home/user/ff_apk/classes3.dex */
class WebRtcAudioManager {
    private static final int BITS_PER_SAMPLE = 16;
    private static final int DEFAULT_FRAME_PER_BUFFER = 256;
    private static final int DEFAULT_SAMPLE_RATE_HZ = 16000;
    private static final java.lang.String TAG = "WebRtcAudioManagerExternal";

    WebRtcAudioManager() {
    }

    @org.webrtc.CalledByNative
    static android.media.AudioManager getAudioManager(android.content.Context context) {
        return (android.media.AudioManager) context.getSystemService(org.webrtc.MediaStreamTrack.AUDIO_TRACK_KIND);
    }

    @org.webrtc.CalledByNative
    static int getInputBufferSize(android.content.Context context, android.media.AudioManager audioManager, int i9, int i10) {
        return isLowLatencyInputSupported(context) ? getLowLatencyFramesPerBuffer(audioManager) : getMinInputFrameSize(i9, i10);
    }

    private static int getLowLatencyFramesPerBuffer(android.media.AudioManager audioManager) {
        java.lang.String property = audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        return property == null ? DEFAULT_FRAME_PER_BUFFER : java.lang.Integer.parseInt(property);
    }

    private static int getMinInputFrameSize(int i9, int i10) {
        return android.media.AudioRecord.getMinBufferSize(i9, i10 == 1 ? 16 : 12, 2) / (i10 * 2);
    }

    private static int getMinOutputFrameSize(int i9, int i10) {
        return android.media.AudioTrack.getMinBufferSize(i9, i10 == 1 ? 4 : 12, 2) / (i10 * 2);
    }

    @org.webrtc.CalledByNative
    static int getOutputBufferSize(android.content.Context context, android.media.AudioManager audioManager, int i9, int i10) {
        return isLowLatencyOutputSupported(context) ? getLowLatencyFramesPerBuffer(audioManager) : getMinOutputFrameSize(i9, i10);
    }

    @org.webrtc.CalledByNative
    static int getSampleRate(android.media.AudioManager audioManager) {
        if (org.webrtc.audio.WebRtcAudioUtils.runningOnEmulator()) {
            org.webrtc.Logging.d(TAG, "Running emulator, overriding sample rate to 8 kHz.");
            return 8000;
        }
        int sampleRateForApiLevel = getSampleRateForApiLevel(audioManager);
        org.webrtc.Logging.d(TAG, "Sample rate is set to " + sampleRateForApiLevel + " Hz");
        return sampleRateForApiLevel;
    }

    private static int getSampleRateForApiLevel(android.media.AudioManager audioManager) {
        java.lang.String property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        return property == null ? DEFAULT_SAMPLE_RATE_HZ : java.lang.Integer.parseInt(property);
    }

    @org.webrtc.CalledByNative
    static boolean isLowLatencyInputSupported(android.content.Context context) {
        return isLowLatencyOutputSupported(context);
    }

    @org.webrtc.CalledByNative
    static boolean isLowLatencyOutputSupported(android.content.Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }
}
