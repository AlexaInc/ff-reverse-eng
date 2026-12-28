package org.webrtc.audio;

/* loaded from: /home/user/ff_apk/classes3.dex */
class WebRtcAudioEffects {
    private static final java.util.UUID AOSP_ACOUSTIC_ECHO_CANCELER = java.util.UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");
    private static final java.util.UUID AOSP_NOISE_SUPPRESSOR = java.util.UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");
    private static final boolean DEBUG = false;
    private static final java.lang.String TAG = "WebRtcAudioEffectsExternal";
    private static android.media.audiofx.AudioEffect.Descriptor[] cachedEffects;
    private android.media.audiofx.AcousticEchoCanceler aec;
    private android.media.audiofx.NoiseSuppressor ns;
    private boolean shouldEnableAec;
    private boolean shouldEnableNs;

    public WebRtcAudioEffects() {
        org.webrtc.Logging.d(TAG, "ctor" + org.webrtc.audio.WebRtcAudioUtils.getThreadInfo());
    }

    private static void assertTrue(boolean z9) {
        if (!z9) {
            throw new java.lang.AssertionError("Expected condition to be true");
        }
    }

    private boolean effectTypeIsVoIP(java.util.UUID uuid) {
        if (android.media.audiofx.AudioEffect.EFFECT_TYPE_AEC.equals(uuid) && isAcousticEchoCancelerSupported()) {
            return true;
        }
        return android.media.audiofx.AudioEffect.EFFECT_TYPE_NS.equals(uuid) && isNoiseSuppressorSupported();
    }

    private static android.media.audiofx.AudioEffect.Descriptor[] getAvailableEffects() {
        android.media.audiofx.AudioEffect.Descriptor[] descriptorArr = cachedEffects;
        if (descriptorArr != null) {
            return descriptorArr;
        }
        android.media.audiofx.AudioEffect.Descriptor[] queryEffects = android.media.audiofx.AudioEffect.queryEffects();
        cachedEffects = queryEffects;
        return queryEffects;
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return isEffectTypeAvailable(android.media.audiofx.AudioEffect.EFFECT_TYPE_AEC, AOSP_ACOUSTIC_ECHO_CANCELER);
    }

    private static boolean isEffectTypeAvailable(java.util.UUID uuid, java.util.UUID uuid2) {
        android.media.audiofx.AudioEffect.Descriptor[] availableEffects = getAvailableEffects();
        if (availableEffects == null) {
            return false;
        }
        for (android.media.audiofx.AudioEffect.Descriptor descriptor : availableEffects) {
            if (descriptor.type.equals(uuid)) {
                return !r4.uuid.equals(uuid2);
            }
        }
        return false;
    }

    public static boolean isNoiseSuppressorSupported() {
        return isEffectTypeAvailable(android.media.audiofx.AudioEffect.EFFECT_TYPE_NS, AOSP_NOISE_SUPPRESSOR);
    }

    public void enable(int i9) {
        org.webrtc.Logging.d(TAG, "enable(audioSession=" + i9 + ")");
        boolean z9 = false;
        assertTrue(this.aec == null);
        assertTrue(this.ns == null);
        if (isAcousticEchoCancelerSupported()) {
            android.media.audiofx.AcousticEchoCanceler create = android.media.audiofx.AcousticEchoCanceler.create(i9);
            this.aec = create;
            if (create != null) {
                boolean enabled = create.getEnabled();
                boolean z10 = this.shouldEnableAec && isAcousticEchoCancelerSupported();
                if (this.aec.setEnabled(z10) != 0) {
                    org.webrtc.Logging.e(TAG, "Failed to set the AcousticEchoCanceler state");
                }
                org.webrtc.Logging.d(TAG, "AcousticEchoCanceler: was " + (enabled ? "enabled" : "disabled") + ", enable: " + z10 + ", is now: " + (this.aec.getEnabled() ? "enabled" : "disabled"));
            } else {
                org.webrtc.Logging.e(TAG, "Failed to create the AcousticEchoCanceler instance");
            }
        }
        if (isNoiseSuppressorSupported()) {
            android.media.audiofx.NoiseSuppressor create2 = android.media.audiofx.NoiseSuppressor.create(i9);
            this.ns = create2;
            if (create2 == null) {
                org.webrtc.Logging.e(TAG, "Failed to create the NoiseSuppressor instance");
                return;
            }
            boolean enabled2 = create2.getEnabled();
            if (this.shouldEnableNs && isNoiseSuppressorSupported()) {
                z9 = true;
            }
            if (this.ns.setEnabled(z9) != 0) {
                org.webrtc.Logging.e(TAG, "Failed to set the NoiseSuppressor state");
            }
            org.webrtc.Logging.d(TAG, "NoiseSuppressor: was " + (enabled2 ? "enabled" : "disabled") + ", enable: " + z9 + ", is now: " + (this.ns.getEnabled() ? "enabled" : "disabled"));
        }
    }

    public void release() {
        org.webrtc.Logging.d(TAG, "release");
        android.media.audiofx.AcousticEchoCanceler acousticEchoCanceler = this.aec;
        if (acousticEchoCanceler != null) {
            acousticEchoCanceler.release();
            this.aec = null;
        }
        android.media.audiofx.NoiseSuppressor noiseSuppressor = this.ns;
        if (noiseSuppressor != null) {
            noiseSuppressor.release();
            this.ns = null;
        }
    }

    public boolean setAEC(boolean z9) {
        org.webrtc.Logging.d(TAG, "setAEC(" + z9 + ")");
        if (!isAcousticEchoCancelerSupported()) {
            org.webrtc.Logging.w(TAG, "Platform AEC is not supported");
            this.shouldEnableAec = false;
            return false;
        }
        if (this.aec == null || z9 == this.shouldEnableAec) {
            this.shouldEnableAec = z9;
            return true;
        }
        org.webrtc.Logging.e(TAG, "Platform AEC state can't be modified while recording");
        return false;
    }

    public boolean setNS(boolean z9) {
        org.webrtc.Logging.d(TAG, "setNS(" + z9 + ")");
        if (!isNoiseSuppressorSupported()) {
            org.webrtc.Logging.w(TAG, "Platform NS is not supported");
            this.shouldEnableNs = false;
            return false;
        }
        if (this.ns == null || z9 == this.shouldEnableNs) {
            this.shouldEnableNs = z9;
            return true;
        }
        org.webrtc.Logging.e(TAG, "Platform NS state can't be modified while recording");
        return false;
    }

    public boolean toggleNS(boolean z9) {
        if (this.ns == null) {
            org.webrtc.Logging.e(TAG, "Attempting to enable or disable nonexistent NoiseSuppressor.");
            return false;
        }
        org.webrtc.Logging.d(TAG, "toggleNS(" + z9 + ")");
        return this.ns.setEnabled(z9) == 0;
    }
}
