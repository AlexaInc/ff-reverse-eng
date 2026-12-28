package org.webrtc.audio;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JavaAudioDeviceModule implements org.webrtc.audio.AudioDeviceModule {
    public static final int OPENSLES_PERFORMANCE_MODE_LATENCY = 1;
    public static final int OPENSLES_PERFORMANCE_MODE_LATENCY_EFFECTS = 2;
    public static final int OPENSLES_PERFORMANCE_MODE_NONE = 0;
    public static final int OPENSLES_PERFORMANCE_MODE_POWER_SAVING = 3;
    private static final java.lang.String TAG = "JavaAudioDeviceModule";
    private final org.webrtc.audio.WebRtcAudioRecord audioInput;
    private final android.media.AudioManager audioManager;
    private final org.webrtc.audio.WebRtcAudioTrackManager audioOutput;
    private final android.content.Context context;
    private final int inputSampleRate;
    private long nativeAudioDeviceModule;
    private final java.lang.Object nativeLock;
    private final int openSLESMode;
    private final int openSLESPerformanceMode;
    private final int outputSampleRate;
    private final boolean useStereoInput;
    private final boolean useStereoOutput;

    public interface Aec3NearendDebugEventCallback {
        void onWebRtcAec3NearendDebugEvent(boolean z9);
    }

    public interface Agc1VadDebugEventCallback {
        void onWebRtcAgc1VadDebugEvent(boolean z9);
    }

    public interface Agc2VadDebugEventCallback {
        void onWebRtcAgc2VadDebugEvent(boolean z9);
    }

    public interface AudioRecordErrorCallback {
        void onWebRtcAudioRecordError(java.lang.String str);

        void onWebRtcAudioRecordInitError(java.lang.String str);

        void onWebRtcAudioRecordStartError(org.webrtc.audio.JavaAudioDeviceModule.AudioRecordStartErrorCode audioRecordStartErrorCode, java.lang.String str);
    }

    public enum AudioRecordStartErrorCode {
        AUDIO_RECORD_START_EXCEPTION,
        AUDIO_RECORD_START_STATE_MISMATCH
    }

    public interface AudioRecordStateCallback {
        void onWebRtcAudioRecordStart();

        void onWebRtcAudioRecordStop();
    }

    public interface AudioTrackErrorCallback {
        void onWebRtcAudioTrackError(java.lang.String str);

        void onWebRtcAudioTrackInitError(java.lang.String str);

        void onWebRtcAudioTrackStartError(org.webrtc.audio.JavaAudioDeviceModule.AudioTrackStartErrorCode audioTrackStartErrorCode, java.lang.String str);
    }

    public enum AudioTrackStartErrorCode {
        AUDIO_TRACK_START_EXCEPTION,
        AUDIO_TRACK_START_STATE_MISMATCH
    }

    public interface AudioTrackStateCallback {
        void onWebRtcAudioTrackStart();

        void onWebRtcAudioTrackStop();
    }

    public static class Builder {
        private org.webrtc.audio.JavaAudioDeviceModule.Aec3NearendDebugEventCallback aec3NearendDebugEventCallback;
        private org.webrtc.audio.JavaAudioDeviceModule.Agc1VadDebugEventCallback agc1VadDebugEventCallback;
        private org.webrtc.audio.JavaAudioDeviceModule.Agc2VadDebugEventCallback agc2VadDebugEventCallback;
        private android.media.AudioAttributes audioAttributes;
        private int audioFormat;
        private final android.media.AudioManager audioManager;
        private org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback;
        private org.webrtc.audio.JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback;
        private int audioSource;
        private boolean audioTrackAttributeCacheEnabled;
        private org.webrtc.audio.JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback;
        private org.webrtc.audio.JavaAudioDeviceModule.AudioTrackStateCallback audioTrackStateCallback;
        private final android.content.Context context;
        private boolean delayEstimationEnabled;
        private boolean enableVolumeLogger;
        private int initialCaptureMuteMs;
        private int inputSampleRate;
        private int openSLESMode;
        private int openSLESPerformanceMode;
        private int outputSampleRate;
        private org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback;
        private java.util.concurrent.ScheduledExecutorService scheduler;
        private boolean useHardwareAcousticEchoCanceler;
        private boolean useHardwareNoiseSuppressor;
        private boolean useLowLatency;
        private boolean useStereoInput;
        private boolean useStereoOutput;

        public org.webrtc.audio.JavaAudioDeviceModule createAudioDeviceModule() {
            org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "createAudioDeviceModule");
            if (this.useHardwareNoiseSuppressor) {
                org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "HW NS will be used.");
            } else {
                if (org.webrtc.audio.JavaAudioDeviceModule.isBuiltInNoiseSuppressorSupported()) {
                    org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "Overriding default behavior; now using WebRTC NS!");
                }
                org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "HW NS will not be used.");
            }
            if (this.useHardwareAcousticEchoCanceler) {
                org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "HW AEC will be used.");
            } else {
                if (org.webrtc.audio.JavaAudioDeviceModule.isBuiltInAcousticEchoCancelerSupported()) {
                    org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "Overriding default behavior; now using WebRTC AEC!");
                }
                org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "HW AEC will not be used.");
            }
            if (this.useLowLatency && android.os.Build.VERSION.SDK_INT >= 26) {
                org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "Low latency mode will be used.");
            }
            org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "OpenSLES mode: " + this.openSLESMode);
            int i9 = this.openSLESPerformanceMode;
            org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "OpenSLES performance mode: " + i9 + " (" + org.webrtc.audio.JavaAudioDeviceModule.openSLESPerformanceModeToString(i9) + ")");
            boolean z9 = this.audioTrackAttributeCacheEnabled;
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("Dual WebRtcAudioTrack output enabled: ");
            sb.append(z9);
            org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, sb.toString());
            if (this.openSLESMode == 2) {
                org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "Full OpenSLES mode: both input and output use native OpenSL ES");
                return new org.webrtc.audio.JavaAudioDeviceModule(this.context, this.audioManager, null, null, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput, 2, this.openSLESPerformanceMode);
            }
            java.util.concurrent.ScheduledExecutorService scheduledExecutorService = this.scheduler;
            if (scheduledExecutorService == null) {
                scheduledExecutorService = org.webrtc.audio.WebRtcAudioRecord.newDefaultScheduler();
            }
            org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = new org.webrtc.audio.WebRtcAudioRecord(this.context, scheduledExecutorService, this.audioManager, this.audioSource, this.audioFormat, this.audioRecordErrorCallback, this.audioRecordStateCallback, this.samplesReadyCallback, this.aec3NearendDebugEventCallback, this.agc1VadDebugEventCallback, this.agc2VadDebugEventCallback, this.useHardwareAcousticEchoCanceler, this.useHardwareNoiseSuppressor);
            webRtcAudioRecord.setDelayEstimationEnabled(this.delayEstimationEnabled);
            webRtcAudioRecord.setInitialCaptureMuteMs(this.initialCaptureMuteMs);
            if (this.openSLESMode == 1) {
                return new org.webrtc.audio.JavaAudioDeviceModule(this.context, this.audioManager, webRtcAudioRecord, null, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput, 1, this.openSLESPerformanceMode);
            }
            final org.webrtc.audio.WebRtcAudioTrackManager webRtcAudioTrackManager = new org.webrtc.audio.WebRtcAudioTrackManager(this.context, this.audioManager, this.audioAttributes, this.audioTrackErrorCallback, this.audioTrackStateCallback, this.useLowLatency, this.enableVolumeLogger, this.audioTrackAttributeCacheEnabled);
            webRtcAudioTrackManager.setDelayEstimationEnabled(this.delayEstimationEnabled);
            org.webrtc.audio.JavaAudioDeviceModule javaAudioDeviceModule = new org.webrtc.audio.JavaAudioDeviceModule(this.context, this.audioManager, webRtcAudioRecord, webRtcAudioTrackManager, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput, 0, this.openSLESPerformanceMode);
            webRtcAudioRecord.setPlayoutDelayProvider(new org.webrtc.audio.WebRtcAudioRecord.PlayoutDelayProvider() { // from class: org.webrtc.audio.b
                @Override // org.webrtc.audio.WebRtcAudioRecord.PlayoutDelayProvider
                public final int getEstimatedPlayoutPendingDelayMs() {
                    return org.webrtc.audio.WebRtcAudioTrackManager.this.getEstimatedPlayoutPendingDelayMs();
                }
            });
            return javaAudioDeviceModule;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAec3NearendDebugEventCallback(org.webrtc.audio.JavaAudioDeviceModule.Aec3NearendDebugEventCallback aec3NearendDebugEventCallback) {
            this.aec3NearendDebugEventCallback = aec3NearendDebugEventCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAgc1VadDebugEventCallback(org.webrtc.audio.JavaAudioDeviceModule.Agc1VadDebugEventCallback agc1VadDebugEventCallback) {
            this.agc1VadDebugEventCallback = agc1VadDebugEventCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAgc2VadDebugEventCallback(org.webrtc.audio.JavaAudioDeviceModule.Agc2VadDebugEventCallback agc2VadDebugEventCallback) {
            this.agc2VadDebugEventCallback = agc2VadDebugEventCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioAttributes(android.media.AudioAttributes audioAttributes) {
            this.audioAttributes = audioAttributes;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioFormat(int i9) {
            this.audioFormat = i9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioRecordErrorCallback(org.webrtc.audio.JavaAudioDeviceModule.AudioRecordErrorCallback audioRecordErrorCallback) {
            this.audioRecordErrorCallback = audioRecordErrorCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioRecordStateCallback(org.webrtc.audio.JavaAudioDeviceModule.AudioRecordStateCallback audioRecordStateCallback) {
            this.audioRecordStateCallback = audioRecordStateCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioSource(int i9) {
            this.audioSource = i9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioTrackAttributeCacheEnabled(boolean z9) {
            this.audioTrackAttributeCacheEnabled = z9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioTrackErrorCallback(org.webrtc.audio.JavaAudioDeviceModule.AudioTrackErrorCallback audioTrackErrorCallback) {
            this.audioTrackErrorCallback = audioTrackErrorCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setAudioTrackStateCallback(org.webrtc.audio.JavaAudioDeviceModule.AudioTrackStateCallback audioTrackStateCallback) {
            this.audioTrackStateCallback = audioTrackStateCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setDelayEstimationEnabled(boolean z9) {
            this.delayEstimationEnabled = z9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setEnableVolumeLogger(boolean z9) {
            this.enableVolumeLogger = z9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setInitialCaptureMuteMs(int i9) {
            this.initialCaptureMuteMs = java.lang.Math.max(0, i9);
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setInputSampleRate(int i9) {
            org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "Input sample rate overridden to: " + i9);
            this.inputSampleRate = i9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setOpenSLESMode(int i9) {
            this.openSLESMode = org.webrtc.audio.JavaAudioDeviceModule.sanitizeOpenSLESMode(i9);
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setOpenSLESPerformanceMode(int i9) {
            this.openSLESPerformanceMode = org.webrtc.audio.JavaAudioDeviceModule.sanitizeOpenSLESPerformanceMode(i9);
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setOutputSampleRate(int i9) {
            org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "Output sample rate overridden to: " + i9);
            this.outputSampleRate = i9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setSampleRate(int i9) {
            org.webrtc.Logging.d(org.webrtc.audio.JavaAudioDeviceModule.TAG, "Input/Output sample rate overridden to: " + i9);
            this.inputSampleRate = i9;
            this.outputSampleRate = i9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setSamplesReadyCallback(org.webrtc.audio.JavaAudioDeviceModule.SamplesReadyCallback samplesReadyCallback) {
            this.samplesReadyCallback = samplesReadyCallback;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setScheduler(java.util.concurrent.ScheduledExecutorService scheduledExecutorService) {
            this.scheduler = scheduledExecutorService;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setUseHardwareAcousticEchoCanceler(boolean z9) {
            if (z9 && !org.webrtc.audio.JavaAudioDeviceModule.isBuiltInAcousticEchoCancelerSupported()) {
                org.webrtc.Logging.e(org.webrtc.audio.JavaAudioDeviceModule.TAG, "HW AEC not supported");
                z9 = false;
            }
            this.useHardwareAcousticEchoCanceler = z9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setUseHardwareNoiseSuppressor(boolean z9) {
            if (z9 && !org.webrtc.audio.JavaAudioDeviceModule.isBuiltInNoiseSuppressorSupported()) {
                org.webrtc.Logging.e(org.webrtc.audio.JavaAudioDeviceModule.TAG, "HW NS not supported");
                z9 = false;
            }
            this.useHardwareNoiseSuppressor = z9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setUseLowLatency(boolean z9) {
            this.useLowLatency = z9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setUseStereoInput(boolean z9) {
            this.useStereoInput = z9;
            return this;
        }

        public org.webrtc.audio.JavaAudioDeviceModule.Builder setUseStereoOutput(boolean z9) {
            this.useStereoOutput = z9;
            return this;
        }

        private Builder(android.content.Context context) {
            this.audioSource = 7;
            this.audioFormat = 2;
            this.useHardwareAcousticEchoCanceler = org.webrtc.audio.JavaAudioDeviceModule.isBuiltInAcousticEchoCancelerSupported();
            this.useHardwareNoiseSuppressor = org.webrtc.audio.JavaAudioDeviceModule.isBuiltInNoiseSuppressorSupported();
            this.delayEstimationEnabled = true;
            this.initialCaptureMuteMs = 0;
            if (context == null) {
                throw new java.lang.IllegalArgumentException("context is null");
            }
            android.content.Context applicationContext = context.getApplicationContext();
            context = applicationContext != null ? applicationContext : context;
            this.context = context;
            android.media.AudioManager audioManager = (android.media.AudioManager) context.getSystemService(org.webrtc.MediaStreamTrack.AUDIO_TRACK_KIND);
            this.audioManager = audioManager;
            this.inputSampleRate = org.webrtc.audio.WebRtcAudioManager.getSampleRate(audioManager);
            this.outputSampleRate = org.webrtc.audio.WebRtcAudioManager.getSampleRate(audioManager);
            this.useLowLatency = false;
            this.enableVolumeLogger = true;
            this.openSLESMode = 0;
            this.openSLESPerformanceMode = 1;
        }
    }

    public interface SamplesReadyCallback {
        void onWebRtcAudioRecordSamplesReady(org.webrtc.audio.JavaAudioDeviceModule.AudioSamples audioSamples);
    }

    public interface SpeakerDetectorCallback {
        void onSpeakingStateChanged(boolean z9);
    }

    public static final class SpeakerDetectorConfig {
        public final org.webrtc.audio.JavaAudioDeviceModule.SpeakerDetectorCallback callback;
        public final int silenceThreshold;
        public final int speechThreshold;

        public SpeakerDetectorConfig(int i9, int i10, org.webrtc.audio.JavaAudioDeviceModule.SpeakerDetectorCallback speakerDetectorCallback) {
            this.speechThreshold = i9;
            this.silenceThreshold = i10;
            this.callback = speakerDetectorCallback;
        }
    }

    public static org.webrtc.audio.JavaAudioDeviceModule.Builder builder(android.content.Context context) {
        return new org.webrtc.audio.JavaAudioDeviceModule.Builder(context);
    }

    public static boolean isBuiltInAcousticEchoCancelerSupported() {
        return org.webrtc.audio.WebRtcAudioEffects.isAcousticEchoCancelerSupported();
    }

    public static boolean isBuiltInNoiseSuppressorSupported() {
        return org.webrtc.audio.WebRtcAudioEffects.isNoiseSuppressorSupported();
    }

    private static boolean isValidSampleRate(int i9) {
        return i9 == 8000 || i9 == 16000 || i9 == 32000 || i9 == 48000;
    }

    private static native long nativeCreateAudioDeviceModule(android.content.Context context, android.media.AudioManager audioManager, org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord, org.webrtc.audio.WebRtcAudioTrackManager webRtcAudioTrackManager, int i9, int i10, boolean z9, boolean z10);

    private static native long nativeCreateAudioDeviceModuleWithFullOpenSLES(android.content.Context context, android.media.AudioManager audioManager, int i9, int i10, boolean z9, boolean z10, int i11);

    private static native long nativeCreateAudioDeviceModuleWithOpenSLESOutput(android.content.Context context, android.media.AudioManager audioManager, org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord, int i9, int i10, boolean z9, boolean z10, int i11);

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.String openSLESPerformanceModeToString(int i9) {
        return i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? "UNKNOWN" : "POWER_SAVING" : "LATENCY_EFFECTS" : "LATENCY" : "NONE";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int sanitizeOpenSLESMode(int i9) {
        if (i9 >= 0 && i9 <= 2) {
            return i9;
        }
        org.webrtc.Logging.w(TAG, "Invalid OpenSLES mode: " + i9 + ", fallback to Java audio mode");
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int sanitizeOpenSLESPerformanceMode(int i9) {
        if (i9 == 0 || i9 == 1 || i9 == 2 || i9 == 3) {
            return i9;
        }
        org.webrtc.Logging.w(TAG, "Invalid OpenSLES performance mode: " + i9 + ", fallback to LATENCY");
        return 1;
    }

    public void disableReportCacheRecording() {
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord == null) {
            return;
        }
        webRtcAudioRecord.disableReportCacheRecording();
    }

    public void enableReportCacheRecording(int i9) {
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord == null) {
            org.webrtc.Logging.w(TAG, "enableReportCacheRecording ignored: full OpenSLES mode");
        } else {
            webRtcAudioRecord.enableReportCacheRecording(i9);
        }
    }

    public int exportCachedPcm(java.nio.ByteBuffer byteBuffer) {
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord == null) {
            return 0;
        }
        return webRtcAudioRecord.exportCachedPcm(byteBuffer);
    }

    public int getAec3StableDelayBlocks() {
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord == null) {
            return -1;
        }
        try {
            return webRtcAudioRecord.getAec3StableDelayBlocks();
        } catch (java.lang.RuntimeException | java.lang.UnsatisfiedLinkError e9) {
            org.webrtc.Logging.e(TAG, "getAec3StableDelayBlocks failed: " + e9.getMessage());
            return -1;
        }
    }

    public int getCachedPcmSize() {
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord == null) {
            return 0;
        }
        return webRtcAudioRecord.getCachedPcmSize();
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public long getNativeAudioDeviceModulePointer() {
        long j9;
        synchronized (this.nativeLock) {
            try {
                if (this.nativeAudioDeviceModule == 0) {
                    try {
                        int i9 = this.openSLESMode;
                        if (i9 == 1) {
                            this.nativeAudioDeviceModule = nativeCreateAudioDeviceModuleWithOpenSLESOutput(this.context, this.audioManager, this.audioInput, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput, this.openSLESPerformanceMode);
                        } else if (i9 != 2) {
                            this.nativeAudioDeviceModule = nativeCreateAudioDeviceModule(this.context, this.audioManager, this.audioInput, this.audioOutput, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput);
                        } else {
                            this.nativeAudioDeviceModule = nativeCreateAudioDeviceModuleWithFullOpenSLES(this.context, this.audioManager, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput, this.openSLESPerformanceMode);
                        }
                        if (this.nativeAudioDeviceModule == 0) {
                            throw new java.lang.IllegalStateException("Native audio device module create returned null handle.");
                        }
                    } catch (java.lang.RuntimeException e9) {
                        e = e9;
                        throw new java.lang.IllegalStateException("Failed to create native audio device module.", e);
                    } catch (java.lang.UnsatisfiedLinkError e10) {
                        e = e10;
                        throw new java.lang.IllegalStateException("Failed to create native audio device module.", e);
                    }
                }
                j9 = this.nativeAudioDeviceModule;
            } finally {
            }
        }
        return j9;
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void release() {
        synchronized (this.nativeLock) {
            long j9 = this.nativeAudioDeviceModule;
            if (j9 != 0) {
                try {
                    org.webrtc.JniCommon.nativeReleaseRef(j9);
                } catch (java.lang.RuntimeException | java.lang.UnsatisfiedLinkError e9) {
                    org.webrtc.Logging.w(TAG, "Failed to release native audio device module.", e9);
                }
                this.nativeAudioDeviceModule = 0L;
            }
        }
    }

    public void selfStartRecording(int i9, int i10) {
        if (this.audioInput == null) {
            org.webrtc.Logging.w(TAG, "selfStartRecording ignored: full OpenSLES mode");
            return;
        }
        if (isValidSampleRate(i9) && (i10 == 1 || i10 == 2)) {
            try {
                this.audioInput.selfStartRecording(i9, i10);
                return;
            } catch (java.lang.RuntimeException e9) {
                org.webrtc.Logging.w(TAG, "selfStartRecording failed.", e9);
                return;
            }
        }
        org.webrtc.Logging.w(TAG, "selfStartRecording ignored: invalid sampleRate=" + i9 + ", channels=" + i10);
    }

    public void selfStopRecording() {
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord == null) {
            org.webrtc.Logging.w(TAG, "selfStopRecording ignored: full OpenSLES mode");
            return;
        }
        try {
            webRtcAudioRecord.selfStopRecording();
        } catch (java.lang.RuntimeException e9) {
            org.webrtc.Logging.w(TAG, "selfStopRecording failed.", e9);
        }
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void setMicrophoneMute(boolean z9) {
        org.webrtc.Logging.d(TAG, "setMicrophoneMute: " + z9);
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord != null) {
            webRtcAudioRecord.setMicrophoneMute(z9);
        } else {
            org.webrtc.Logging.w(TAG, "setMicrophoneMute ignored: full OpenSLES mode");
        }
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public boolean setNoiseSuppressorEnabled(boolean z9) {
        org.webrtc.Logging.d(TAG, "setNoiseSuppressorEnabled: " + z9);
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord != null) {
            return webRtcAudioRecord.setNoiseSuppressorEnabled(z9);
        }
        org.webrtc.Logging.w(TAG, "setNoiseSuppressorEnabled ignored: full OpenSLES mode");
        return false;
    }

    public void setPreferredInputDevice(android.media.AudioDeviceInfo audioDeviceInfo) {
        int id;
        java.lang.Object valueOf;
        if (this.audioInput == null) {
            org.webrtc.Logging.w(TAG, "setPreferredInputDevice ignored: full OpenSLES mode");
            return;
        }
        if (audioDeviceInfo == null) {
            valueOf = "default";
        } else {
            id = audioDeviceInfo.getId();
            valueOf = java.lang.Integer.valueOf(id);
        }
        org.webrtc.Logging.d(TAG, "setPreferredInputDevice: " + java.lang.String.valueOf(valueOf));
        this.audioInput.setPreferredDevice(audioDeviceInfo);
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public /* synthetic */ boolean setPreferredMicrophoneFieldDimension(float f9) {
        return org.webrtc.audio.AbstractC3086a.b(this, f9);
    }

    public void setSpeakerDetector(boolean z9, int i9, int i10, int i11, int i12, org.webrtc.audio.JavaAudioDeviceModule.SpeakerDetectorConfig[] speakerDetectorConfigArr) {
        org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord = this.audioInput;
        if (webRtcAudioRecord == null) {
            org.webrtc.Logging.w(TAG, "setSpeakerDetector ignored: full OpenSLES mode");
        } else if (z9 && (speakerDetectorConfigArr == null || speakerDetectorConfigArr.length == 0)) {
            org.webrtc.Logging.w(TAG, "setSpeakerDetector ignored: configs must not be null or empty when enabled");
        } else {
            webRtcAudioRecord.setSpeakerDetector(z9, i9, i10, i11, i12, speakerDetectorConfigArr);
        }
    }

    @Override // org.webrtc.audio.AudioDeviceModule
    public void setSpeakerMute(boolean z9) {
        org.webrtc.Logging.d(TAG, "setSpeakerMute: " + z9);
        org.webrtc.audio.WebRtcAudioTrackManager webRtcAudioTrackManager = this.audioOutput;
        if (webRtcAudioTrackManager != null) {
            webRtcAudioTrackManager.setSpeakerMute(z9);
            return;
        }
        org.webrtc.Logging.w(TAG, "setSpeakerMute ignored: OpenSLES mode=" + this.openSLESMode);
    }

    public boolean switchPlayout(boolean z9) {
        org.webrtc.Logging.d(TAG, "switchPlayout: isMusic=" + z9);
        org.webrtc.audio.WebRtcAudioTrackManager webRtcAudioTrackManager = this.audioOutput;
        if (webRtcAudioTrackManager != null) {
            return webRtcAudioTrackManager.switchPlayout(z9);
        }
        org.webrtc.Logging.w(TAG, "switchPlayout ignored: OpenSLES mode=" + this.openSLESMode);
        return false;
    }

    private JavaAudioDeviceModule(android.content.Context context, android.media.AudioManager audioManager, org.webrtc.audio.WebRtcAudioRecord webRtcAudioRecord, org.webrtc.audio.WebRtcAudioTrackManager webRtcAudioTrackManager, int i9, int i10, boolean z9, boolean z10, int i11, int i12) {
        this.nativeLock = new java.lang.Object();
        this.context = context;
        this.audioManager = audioManager;
        this.audioInput = webRtcAudioRecord;
        this.audioOutput = webRtcAudioTrackManager;
        this.inputSampleRate = i9;
        this.outputSampleRate = i10;
        this.useStereoInput = z9;
        this.useStereoOutput = z10;
        this.openSLESMode = i11;
        this.openSLESPerformanceMode = i12;
    }

    public static class AudioSamples {
        private final int audioFormat;
        private final int channelCount;
        private final byte[] data;
        private final java.nio.ByteBuffer dataBuffer;
        private int dataSizeBytes;
        private final int sampleRate;

        public AudioSamples(int i9, int i10, int i11, byte[] bArr) {
            this.audioFormat = i9;
            this.channelCount = i10;
            this.sampleRate = i11;
            this.data = bArr;
            this.dataBuffer = java.nio.ByteBuffer.wrap(bArr).asReadOnlyBuffer();
            this.dataSizeBytes = bArr.length;
        }

        public int getAudioFormat() {
            return this.audioFormat;
        }

        public int getChannelCount() {
            return this.channelCount;
        }

        public byte[] getData() {
            byte[] bArr = this.data;
            if (bArr != null && this.dataSizeBytes == bArr.length) {
                return bArr;
            }
            java.nio.ByteBuffer asReadOnlyBuffer = this.dataBuffer.asReadOnlyBuffer();
            byte[] bArr2 = new byte[this.dataSizeBytes];
            asReadOnlyBuffer.get(bArr2);
            return bArr2;
        }

        public java.nio.ByteBuffer getDataBuffer() {
            return this.dataBuffer;
        }

        public int getDataSize() {
            return this.dataSizeBytes;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }

        void setDataSize(int i9) {
            this.dataSizeBytes = java.lang.Math.min(java.lang.Math.max(0, i9), this.dataBuffer.capacity());
        }

        public AudioSamples(int i9, int i10, int i11, java.nio.ByteBuffer byteBuffer) {
            this.audioFormat = i9;
            this.channelCount = i10;
            this.sampleRate = i11;
            this.data = null;
            this.dataBuffer = byteBuffer.asReadOnlyBuffer();
            this.dataSizeBytes = byteBuffer.capacity();
        }
    }
}
