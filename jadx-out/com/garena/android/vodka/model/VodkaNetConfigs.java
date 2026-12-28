package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public class VodkaNetConfigs {
    private static final java.lang.String COMPLEX_AUDIO_CONFIG_PREFIX = com.garena.android.vodka.model.unity.ChannelEnvType.COMPLEX.getValue() + "_AUDIO_";

    @com.garena.android.vodka.model.ConfigKey("EVENT_REPORT_ADDRESS")
    private java.lang.String eventReportAddress;

    @com.garena.android.vodka.model.ConfigKey("REPORT_ADDRESS")
    private java.lang.String reportAddress;
    private final java.util.Map<java.lang.String, java.lang.String> complexConfigOverrides = new java.util.HashMap();

    @com.garena.android.vodka.model.ConfigKey("EVENT_REPORT_ENABLE")
    private boolean eventReportEnable = true;

    @com.garena.android.vodka.model.ConfigKey("EVENT_REPORT_INTERNAL")
    private int eventReportInternal = com.appff.haptic.base.Utils.MAX_DURATION;

    @com.garena.android.vodka.model.ConfigKey("REPORT_ENABLE")
    private boolean reportEnable = true;

    @com.garena.android.vodka.model.ConfigKey("LOG_NAME")
    private java.lang.String logName = "vodka_sdk";

    @com.garena.android.vodka.model.ConfigKey("LOG_LEVEL")
    private int logLevel = com.garena.android.vodka.model.VodkaLogLevel.Info.getValue();

    @com.garena.android.vodka.model.ConfigKey("LOG_MAX_FILE_MB")
    private int logMaxFileMb = 20;

    @com.garena.android.vodka.model.ConfigKey("TCP_TIMEOUT")
    private int tcpTimeout = 5000;

    @com.garena.android.vodka.model.ConfigKey("TCP_RETRIES")
    private int tcpRetries = 8;

    @com.garena.android.vodka.model.ConfigKey("TCP_RETRY_DELAY_MS")
    private int tcpRetryDelayMs = com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;

    @com.garena.android.vodka.model.ConfigKey("TCP_MAX_RETRY_DELAY_MS")
    private int tcpMaxRetryDelayMs = com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER;

    @com.garena.android.vodka.model.ConfigKey("TCP_HEARTBEAT_INTERNAL")
    private int tcpHeartbeatInternal = 3000;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_DATA_CHANNEL_PING_INTERVAL_MS")
    private int audioDataChannelPingIntervalMs = 15000;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_ICE_PARAM")
    private java.lang.String audioIceParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"2500", "5000", "5", "50", "10000", "2500", "0", "1"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_ICE_RECOVERY_PARAM")
    private java.lang.String audioIceRecoveryParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"5000", "5000", "1000", "2"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_ICE_BUNDLE_POLICY")
    private int audioIceBundlePolicy = 1;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_DTLS_PARAM")
    private java.lang.String audioDtlsParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"50", "1500", "86400000", "4"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_AEC_ALG")
    private com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg audioAecAlg = com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg.AEC3;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_AGC_ALG")
    private com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg audioAgcAlg = com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg.AGC2;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_NS_ALG")
    private com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg audioNsAlg = com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg.WEBRTC;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_AEC3_PARAM")
    private java.lang.String audioGoogAEC3Param = "";

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_AEC3_NEW_PARAM")
    private java.lang.String audioGoogAEC3NewParam = com.garena.android.vodka.model.VodkaAEC3Config.AUDIO_GOOG_AEC3_NEW_PARAM;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_AEC3_APPEND_DELAY_MS")
    private int audioAec3AppendDelayMs = 0;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_AEC3_LOCAL_DELAY_CACHE_ENABLE")
    private boolean audioAec3LocalDelayCacheEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_FIXED_GAIN")
    private int audioFixedGain = 200;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_FIXED_GAIN_CEILING")
    private int audioFixedGainCeiling = 100;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_INITIAL_CAPTURE_MUTE_MS")
    private int audioInitialCaptureMuteMs = 0;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_NOISE_SUPPRESSION")
    private boolean audioGoogNoiseSuppression = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_NOISE_SUPPRESSION_LEVEL")
    private com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel audioGoogNoiseSuppressionLevel = com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel.MODERATE;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_RNN_NOISE_SUPPRESSION")
    private boolean audioGoogRnnNoiseSuppression = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_RNN_NOISE_SUPPRESSION_PARAMS")
    private java.lang.String audioGoogRnnNoiseSuppressionParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"0", "0.85", "0.05", "200"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_HOWLING_SUPPRESSION")
    private boolean audioGoogHowlingSuppression = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_HOWLING_SUPPRESSION_PARAMS")
    private java.lang.String audioGoogHowlingSuppressionParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"8", "0.20", "0.25", "30", "60", com.appsflyer.unity.BuildConfig.VERSION_NAME, "1500"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_TRANSIENT_SUPPRESSION")
    private boolean audioGoogTransientSuppression = true;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_TRANSIENT_SUPPRESSION_PARAMS")
    private java.lang.String audioGoogTransientSuppressionParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"0.03", "5", "3"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_MIC_TOUCH_DETECTOR")
    private boolean audioGoogMicTouchDetector = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_MIC_TOUCH_DETECTOR_PARAMS")
    private java.lang.String audioGoogMicTouchDetectorParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"0.1", "80", "200", "0.15", "0.25", "0.45", "2000", "80", "0.6"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_HIGHPASS_FILTER")
    private boolean audioGoogHighpassFilter = true;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_CAPTURE_LOW_PASS_FILTER")
    private boolean audioGoogCaptureLowPassFilter = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_CAPTURE_LOW_PASS_FILTER_HZ")
    private int audioGoogCaptureLowPassFilterHz = 6000;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_AUTO_GAIN_CONTROL")
    private boolean audioGoogAutoGainControl = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_AUTO_GAIN_CONTROL2")
    private boolean audioGoogAutoGainControl2 = true;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_AUTO_GAIN_CONTROL2_PARAMS")
    private java.lang.String audioGoogAutoGainControl2Params = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"1", "0", "5", "15", "8", "20", "-60"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_CAPTURE_LEVEL_ADJUSTMENT")
    private boolean audioGoogCaptureLevelAdjustment = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_CAPTURE_LEVEL_ADJUSTMENT_PARAMS")
    private java.lang.String audioGoogCaptureLevelAdjustmentParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"1.4", com.appsflyer.unity.BuildConfig.VERSION_NAME, "0", "255"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_GOOG_SPEEX_DSP_PARAMS")
    private java.lang.String audioGoogSpeexDspParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"0", "0", "0", "-25", "24000", "30", "200"});

    @com.garena.android.vodka.model.ConfigKey(com.garena.android.vodka.model.VodkaConst.ADMIN_AUDIO_OPUS_SAMPLE_RATE)
    private int audioOpusSampleRate = 16000;

    @com.garena.android.vodka.model.ConfigKey(com.garena.android.vodka.model.VodkaConst.ADMIN_AUDIO_OPUS_OUTPUT_SAMPLE_RATE)
    private int audioOpusOutputSampleRate = 16000;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_OPUS_COMPLEXITY")
    private int audioOpusComplexity = 5;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_OPUS_EXTERNAL_VAD_DTX_ENABLE")
    private boolean audioOpusExternalVadDtxEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_RECORDING_DURATION")
    private int audioBufferDuration = 60000;
    private final int audioChannelCount = 1;
    private final int audioFrameSizeMs = 10;
    private final int audioBitRate = 16000;
    private final int audioPayloadType = 111;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_RTP_HEADER_EXTENSIONS")
    private java.lang.String audioRtpHeaderExtensions = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"0", "0", "0"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_REMOTE_SPEAKING_COUNT_INFO")
    private java.lang.String audioRemoteSpeakingCountInfo = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"3", "7"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_SDP_COMPRESS_ENABLE")
    private boolean audioSdpCompressEnable = true;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_OPUS_SDP_PARAMS")
    private java.lang.String audioOpusSdpParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"20", "48000", "24000", "0", "0", "0", "1", "-1"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_BUILTIN_VAD_PARAMS")
    private java.lang.String audioBuiltinVadParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"3", "10", "6", "35"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_SPEAKING_VAD_PARAMS")
    private java.lang.String audioSpeakingVadParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"10", "45", "500"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_PCM_DUMP_ENABLE")
    private boolean audioPcmDumpEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_JITTER_BUFFER_PARAMS")
    private java.lang.String audioJitterBufferParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"25", "0", "600", "0", "10000"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_DYNAMIC_FEC_ENABLE")
    private boolean audioDynamicFecEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_DYNAMIC_FEC_PARAMS")
    private java.lang.String audioDynamicFecParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"5", "2", "0"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_UPLINK_LOSS_SIM_ENABLE")
    private boolean audioUplinkLossSimEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_UPLINK_LOSS_SIM_PARAMS")
    private java.lang.String audioUplinkLossSimParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"10", "1"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_AECM_PARAM")
    private java.lang.String audioAecmParam = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"2", "0"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_PLAYOUT_BUFFER_SIZE_FACTOR")
    private float audioPlayoutBufferSizeFactor = 1.5f;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_DEVICE_PERIODIC_STATS_ENABLE")
    private boolean audioDevicePeriodicStatsEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_TRACK_ATTRIBUTE_CACHE_ENABLE")
    private boolean audioTrackAttributeCacheEnable = true;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_OPENSLES_MODE")
    private int audioOpenSLESMode = 0;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_OPENSLES_PERFORMANCE_MODE")
    private int audioOpenSLESPerformanceMode = 1;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_RECORD_SOURCE")
    private int audioRecordSource = 7;

    @com.garena.android.vodka.model.ConfigKey("STATS_SKIP_MEMBER_THRESHOLD")
    private int statsSkipMemberThreshold = 0;

    @com.garena.android.vodka.model.ConfigKey("RTP_PACKET_LOG_ENABLE")
    private boolean rtpPacketLogEnable = false;

    @com.garena.android.vodka.model.ConfigKey("THREAD_WATCHDOG_ENABLE")
    private boolean threadWatchdogEnable = false;

    @com.garena.android.vodka.model.ConfigKey("THREAD_WATCHDOG_PARAMS")
    private java.lang.String threadWatchdogParams = com.garena.android.vodka.model.a.a("#", new java.lang.CharSequence[]{"1000", "3000", "5000"});

    @com.garena.android.vodka.model.ConfigKey("AUDIO_ENCODER_QUEUE_DROP_ENABLE")
    private boolean audioEncoderQueueDropEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_ENCODER_QUEUE_DROP_PARAMS")
    private java.lang.String audioEncoderQueueDropParams = "300";

    @com.garena.android.vodka.model.ConfigKey("AUDIO_HEAP_TRIM_ENABLE")
    private boolean audioHeapTrimEnable = false;

    @com.garena.android.vodka.model.ConfigKey("AUDIO_HEAP_TRIM_PARAMS")
    private java.lang.String audioHeapTrimParams = "10000";

    @com.garena.android.vodka.model.ConfigKey("AUDIO_WEBRTC_LOG_SEVERITY")
    private int audioWebRtcLogSeverity = 2;

    /* renamed from: com.garena.android.vodka.model.VodkaNetConfigs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$garena$android$vodka$model$unity$ChannelEnvType;

        static {
            int[] iArr = new int[com.garena.android.vodka.model.unity.ChannelEnvType.values().length];
            $SwitchMap$com$garena$android$vodka$model$unity$ChannelEnvType = iArr;
            try {
                iArr[com.garena.android.vodka.model.unity.ChannelEnvType.COMPLEX.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$garena$android$vodka$model$unity$ChannelEnvType[com.garena.android.vodka.model.unity.ChannelEnvType.SIMPLE.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    public enum AudioAecAlg {
        AEC3(0),
        HARDWARE(1),
        AECM(2),
        SPEEXDSP(3),
        AEC3_NEW(4),
        NONE(5);

        private final int id;

        AudioAecAlg(int i9) {
            this.id = i9;
        }

        public static com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg fromId(int i9) {
            for (com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg audioAecAlg : values()) {
                if (audioAecAlg.id == i9) {
                    return audioAecAlg;
                }
            }
            return AEC3;
        }

        public int getId() {
            return this.id;
        }
    }

    public enum AudioAgcAlg {
        AGC2(0),
        AGC1(1),
        SPEEXDSP(2),
        NONE(3);

        private final int id;

        AudioAgcAlg(int i9) {
            this.id = i9;
        }

        public static com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg fromId(int i9) {
            for (com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg audioAgcAlg : values()) {
                if (audioAgcAlg.id == i9) {
                    return audioAgcAlg;
                }
            }
            return AGC2;
        }

        public int getId() {
            return this.id;
        }
    }

    public enum AudioNoiseSuppressionLevel {
        LOW(0),
        MODERATE(1),
        HIGH(2),
        VERY_HIGH(3);

        private final int value;

        AudioNoiseSuppressionLevel(int i9) {
            this.value = i9;
        }

        public static com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel fromValue(int i9) {
            for (com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel audioNoiseSuppressionLevel : values()) {
                if (audioNoiseSuppressionLevel.value == i9) {
                    return audioNoiseSuppressionLevel;
                }
            }
            return VERY_HIGH;
        }

        public int getValue() {
            return this.value;
        }
    }

    public enum AudioNsAlg {
        WEBRTC(0),
        HARDWARE(1),
        RNNOISE(2),
        SPEEXDSP(3),
        NONE(4),
        WEBRTC_RNNOISE(5);

        private final int id;

        AudioNsAlg(int i9) {
            this.id = i9;
        }

        public static com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg fromId(int i9) {
            for (com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg audioNsAlg : values()) {
                if (audioNsAlg.id == i9) {
                    return audioNsAlg;
                }
            }
            return WEBRTC;
        }

        public int getId() {
            return this.id;
        }
    }

    public enum AudioVadMode {
        NORMAL(0),
        LOW_BITRATE(1),
        AGGRESSIVE(2),
        VERY_AGGRESSIVE(3);

        private final int value;

        AudioVadMode(int i9) {
            this.value = i9;
        }

        public static com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode fromValue(int i9) {
            for (com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode audioVadMode : values()) {
                if (audioVadMode.value == i9) {
                    return audioVadMode;
                }
            }
            return AGGRESSIVE;
        }

        public int getValue() {
            return this.value;
        }
    }

    private void applyComplexConfigOverrides() {
        if (this.complexConfigOverrides.isEmpty()) {
            return;
        }
        int i9 = 0;
        for (java.lang.reflect.Field field : com.garena.android.vodka.model.VodkaNetConfigs.class.getDeclaredFields()) {
            com.garena.android.vodka.model.ConfigKey configKey = (com.garena.android.vodka.model.ConfigKey) field.getAnnotation(com.garena.android.vodka.model.ConfigKey.class);
            if (configKey != null) {
                java.lang.String value = configKey.value();
                if (this.complexConfigOverrides.containsKey(value) && applyConfigValue(field, value, this.complexConfigOverrides.get(value))) {
                    i9++;
                }
            }
        }
        O8.a.a("Applied %d %s complex config overrides", java.lang.Integer.valueOf(i9), COMPLEX_AUDIO_CONFIG_PREFIX);
    }

    private void applyConfigMap(java.util.Map<java.lang.String, protocommon.Common.SDK.Value> map) {
        protocommon.Common.SDK.Value value;
        for (java.lang.reflect.Field field : com.garena.android.vodka.model.VodkaNetConfigs.class.getDeclaredFields()) {
            com.garena.android.vodka.model.ConfigKey configKey = (com.garena.android.vodka.model.ConfigKey) field.getAnnotation(com.garena.android.vodka.model.ConfigKey.class);
            if (configKey != null) {
                java.lang.String value2 = configKey.value();
                if (map.containsKey(value2) && (value = map.get(value2)) != null) {
                    applyConfigValue(field, value2, value.getValue());
                }
            }
        }
    }

    private boolean applyConfigValue(java.lang.reflect.Field field, java.lang.String str, java.lang.String str2) {
        field.setAccessible(true);
        try {
            java.lang.Class<?> type = field.getType();
            if (type == java.lang.Boolean.TYPE) {
                field.setBoolean(this, parseBooleanConfigValue(str2));
            } else if (type == java.lang.Integer.TYPE) {
                field.setInt(this, java.lang.Integer.parseInt(str2));
            } else if (type == java.lang.Float.TYPE) {
                field.setFloat(this, java.lang.Float.parseFloat(str2));
            } else if (type == java.lang.String.class) {
                if (android.text.TextUtils.isEmpty(str2)) {
                    return false;
                }
                field.set(this, str2);
            } else if (type.isEnum()) {
                java.lang.Object resolveEnum = resolveEnum(type, java.lang.Integer.parseInt(str2));
                if (resolveEnum == null) {
                    return false;
                }
                field.set(this, resolveEnum);
            }
            return true;
        } catch (java.lang.Exception e9) {
            O8.a.i(e9, "Failed to parse config key '%s' for field '%s'", str, field.getName());
            return false;
        }
    }

    public static java.lang.String audioOpenSLESPerformanceModeName(int i9) {
        return i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? "UNKNOWN" : "POWER_SAVING" : "LATENCY_EFFECTS" : "LATENCY" : "NONE";
    }

    public static java.lang.String audioRecordSourceName(int i9) {
        switch (i9) {
            case 0:
                return "DEFAULT";
            case 1:
                return "MIC";
            case 2:
                return "VOICE_UPLINK";
            case 3:
                return "VOICE_DOWNLINK";
            case 4:
                return "VOICE_CALL";
            case 5:
                return "CAMCORDER";
            case 6:
                return "VOICE_RECOGNITION";
            case 7:
                return "VOICE_COMMUNICATION";
            case 8:
                return "REMOTE_SUBMIX";
            case 9:
                return "UNPROCESSED";
            case 10:
                return "VOICE_PERFORMANCE";
            default:
                return "UNKNOWN";
        }
    }

    private static int boolIntAt(java.lang.String[] strArr, int i9, int i10) {
        int intAt = intAt(strArr, i9, i10);
        return (intAt == 0 || intAt == 1) ? intAt : i10;
    }

    private void collectComplexConfigOverrides(java.util.Map<java.lang.String, protocommon.Common.SDK.Value> map) {
        this.complexConfigOverrides.clear();
        for (java.util.Map.Entry<java.lang.String, protocommon.Common.SDK.Value> entry : map.entrySet()) {
            java.lang.String baseComplexConfigKey = toBaseComplexConfigKey(entry.getKey());
            if (baseComplexConfigKey != null && entry.getValue() != null) {
                this.complexConfigOverrides.put(baseComplexConfigKey, entry.getValue().getValue());
            }
        }
        if (this.complexConfigOverrides.isEmpty()) {
            return;
        }
        O8.a.a("Collected %d %s complex config overrides: %s", java.lang.Integer.valueOf(this.complexConfigOverrides.size()), COMPLEX_AUDIO_CONFIG_PREFIX, this.complexConfigOverrides.keySet());
    }

    private static float floatAt(java.lang.String[] strArr, int i9, float f9) {
        if (strArr != null && i9 < strArr.length) {
            try {
                return java.lang.Float.parseFloat(strArr[i9].trim());
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        return f9;
    }

    private static float floatInRangeAt(java.lang.String[] strArr, int i9, float f9, float f10, float f11) {
        float floatAt = floatAt(strArr, i9, f9);
        return (java.lang.Float.isNaN(floatAt) || java.lang.Float.isInfinite(floatAt) || floatAt < f10 || floatAt > f11) ? f9 : floatAt;
    }

    public static java.lang.String formatAudioIceBundlePolicy(int i9) {
        return i9 != 0 ? i9 != 2 ? "MAXBUNDLE" : "MAXCOMPAT" : "BALANCED";
    }

    public static java.lang.String formatAudioIceCandidateNetworkPolicy(int i9) {
        return i9 == 1 ? "LOW_COST" : "ALL";
    }

    public static java.lang.String formatAudioIceContinualGatheringPolicy(int i9) {
        return i9 == 0 ? "GATHER_ONCE" : "GATHER_CONTINUALLY";
    }

    public static java.lang.String formatAudioOpenSLESPerformanceMode(int i9) {
        return audioOpenSLESPerformanceModeName(i9) + "(" + i9 + ")";
    }

    public static java.lang.String formatAudioOpusSignalType(int i9) {
        if (i9 == -1) {
            return "AUTO";
        }
        if (i9 == 0) {
            return "VOICE";
        }
        if (i9 == 1) {
            return "MUSIC";
        }
        return "UNKNOWN(" + i9 + ")";
    }

    public static java.lang.String formatAudioRecordSource(int i9) {
        return audioRecordSourceName(i9) + "(" + i9 + ")";
    }

    private static java.lang.String formatConfigValue(java.lang.Object obj) {
        return obj == null ? "" : obj instanceof java.lang.Boolean ? ((java.lang.Boolean) obj).booleanValue() ? "1" : "0" : obj instanceof com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg ? java.lang.String.valueOf(((com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg) obj).getId()) : obj instanceof com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg ? java.lang.String.valueOf(((com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg) obj).getId()) : obj instanceof com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg ? java.lang.String.valueOf(((com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg) obj).getId()) : obj instanceof com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode ? java.lang.String.valueOf(((com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode) obj).getValue()) : obj instanceof com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel ? java.lang.String.valueOf(((com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel) obj).getValue()) : java.lang.String.valueOf(obj);
    }

    private static java.lang.String formatKeyValueParams(java.util.Map<java.lang.String, java.lang.String> map) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.util.Map.Entry<java.lang.String, java.lang.String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append('#');
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    public static java.lang.String formatWebRtcLogSeverity(int i9) {
        return webRtcLogSeverityName(i9) + "(" + i9 + ")";
    }

    private boolean hasConfigKey(java.lang.String str) {
        for (java.lang.reflect.Field field : com.garena.android.vodka.model.VodkaNetConfigs.class.getDeclaredFields()) {
            com.garena.android.vodka.model.ConfigKey configKey = (com.garena.android.vodka.model.ConfigKey) field.getAnnotation(com.garena.android.vodka.model.ConfigKey.class);
            if (configKey != null && configKey.value().equals(str)) {
                return true;
            }
        }
        return false;
    }

    private static int intAt(java.lang.String[] strArr, int i9, int i10) {
        if (strArr != null && i9 < strArr.length) {
            try {
                return java.lang.Integer.parseInt(strArr[i9].trim());
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        return i10;
    }

    private static int intInRangeAt(java.lang.String[] strArr, int i9, int i10, int i11, int i12) {
        int intAt = intAt(strArr, i9, i10);
        return (intAt < i11 || intAt > i12) ? i10 : intAt;
    }

    private boolean isDebugLogEnabled() {
        return getLogLevel() <= com.garena.android.vodka.model.VodkaLogLevel.Debug.getValue();
    }

    public static boolean isValidAudioOpenSLESPerformanceMode(int i9) {
        return i9 >= 0 && i9 <= 3;
    }

    public static boolean isValidAudioRecordSource(int i9) {
        return i9 >= 0 && i9 <= 10;
    }

    private void normalizeAudioConfigDependencies() {
        if (this.audioAecAlg == com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg.AEC3_NEW) {
            this.audioGoogAEC3Param = this.audioGoogAEC3NewParam;
        }
    }

    private static java.lang.Integer optionalPositiveIntAt(java.lang.String[] strArr, int i9, int i10, int i11) {
        int intAt = intAt(strArr, i9, -1);
        if (intAt < i10 || intAt > i11) {
            return null;
        }
        return java.lang.Integer.valueOf(intAt);
    }

    private static java.util.List<java.lang.String> parseAddressList(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return java.util.Collections.EMPTY_LIST;
        }
        java.lang.String[] split = str.split(",");
        java.util.ArrayList arrayList = new java.util.ArrayList(split.length);
        for (java.lang.String str2 : split) {
            if (!android.text.TextUtils.isEmpty(str2)) {
                java.lang.String trim = str2.trim();
                if (!android.text.TextUtils.isEmpty(trim)) {
                    arrayList.add(trim);
                }
            }
        }
        return j$.util.DesugarCollections.unmodifiableList(arrayList);
    }

    private static boolean parseBooleanConfigValue(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            return false;
        }
        java.lang.String trim = str.trim();
        if ("1".equals(trim)) {
            return true;
        }
        if ("0".equals(trim)) {
            return false;
        }
        return java.lang.Boolean.parseBoolean(trim);
    }

    private static java.util.Map<java.lang.String, java.lang.String> parseKeyValueParams(java.lang.String str) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.String str2 : splitParams(str)) {
            int indexOf = str2.indexOf(61);
            if (indexOf > 0 && indexOf != str2.length() - 1) {
                java.lang.String trim = str2.substring(0, indexOf).trim();
                java.lang.String trim2 = str2.substring(indexOf + 1).trim();
                if (!android.text.TextUtils.isEmpty(trim) && !android.text.TextUtils.isEmpty(trim2)) {
                    linkedHashMap.put(trim, trim2);
                }
            }
        }
        return linkedHashMap;
    }

    private void resetToDefaults() {
        this.complexConfigOverrides.clear();
        com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs = new com.garena.android.vodka.model.VodkaNetConfigs();
        for (java.lang.reflect.Field field : com.garena.android.vodka.model.VodkaNetConfigs.class.getDeclaredFields()) {
            if (field.getAnnotation(com.garena.android.vodka.model.ConfigKey.class) != null) {
                field.setAccessible(true);
                try {
                    field.set(this, field.get(vodkaNetConfigs));
                } catch (java.lang.IllegalAccessException e9) {
                    O8.a.i(e9, "Failed to reset field '%s' to default", field.getName());
                }
            }
        }
    }

    private static java.lang.Object resolveEnum(java.lang.Class<?> cls, int i9) {
        if (cls == com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg.class) {
            return com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg.fromId(i9);
        }
        if (cls == com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg.class) {
            return com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg.fromId(i9);
        }
        if (cls == com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg.class) {
            return com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg.fromId(i9);
        }
        if (cls == com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.class) {
            return com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.fromValue(i9);
        }
        if (cls == com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel.class) {
            return com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel.fromValue(i9);
        }
        return null;
    }

    private int sanitizeAec3AppendDelayMs(int i9) {
        if (i9 < 0 || i9 > 500) {
            return 0;
        }
        return i9;
    }

    private java.lang.String sanitizeAecmParam(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return intInRangeAt(splitParams, 0, 2, 0, 4) + "#" + intInRangeAt(splitParams, 1, 0, 0, com.google.protobuf.Reader.READ_DONE);
    }

    private int sanitizeAudioBufferDuration(int i9) {
        if (i9 <= 0 || i9 > 300000) {
            return 60000;
        }
        return i9;
    }

    private java.lang.String sanitizeAudioDtlsParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        int intInRangeAt = intInRangeAt(splitParams, 0, 50, 1, 60000, false);
        int intInRangeAt2 = intInRangeAt(splitParams, 1, 1500, 1, 60000, false);
        int i9 = intInRangeAt2 < intInRangeAt ? intInRangeAt : intInRangeAt2;
        int intInRangeAt3 = intInRangeAt(splitParams, 2, 86400000, 60000, 86400000, false);
        return intInRangeAt + "#" + i9 + "#" + (intInRangeAt3 < i9 ? i9 : intInRangeAt3) + "#" + intInRangeAt(splitParams, 3, 4, 1, 128, false);
    }

    private java.lang.String sanitizeAudioEncoderQueueDropParams(java.lang.String str) {
        int i9 = 300;
        int intAt = intAt(splitParams(str), 0, 300);
        if (intAt < 50 || intAt > 5000) {
            O8.a.h("Invalid AUDIO_ENCODER_QUEUE_DROP_PARAMS maxLatencyMs=%d, fallback to 300", java.lang.Integer.valueOf(intAt));
        } else {
            i9 = intAt;
        }
        return java.lang.String.valueOf(i9);
    }

    public static int sanitizeAudioFixedGain(int i9) {
        if (i9 >= 0) {
            return i9;
        }
        return 100;
    }

    public static int sanitizeAudioFixedGainCeiling(int i9) {
        if (i9 <= 0) {
            return 0;
        }
        return java.lang.Math.max(50, java.lang.Math.min(i9, 100));
    }

    private java.lang.String sanitizeAudioHeapTrimParams(java.lang.String str) {
        int i9 = 0;
        int intAt = intAt(splitParams(str), 0, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
        if (intAt != 0) {
            if (intAt < 1000 || intAt > 3600000) {
                O8.a.h("Invalid AUDIO_HEAP_TRIM_PARAMS intervalMs=%d, fallback to 10000", java.lang.Integer.valueOf(intAt));
                i9 = com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER;
            } else {
                i9 = intAt;
            }
        }
        return java.lang.String.valueOf(i9);
    }

    private int sanitizeAudioIceBundlePolicy(int i9) {
        if (i9 < 0 || i9 > 2) {
            return 1;
        }
        return i9;
    }

    private java.lang.String sanitizeAudioIceParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        int intInRangeAt = intInRangeAt(splitParams, 0, 2500, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 300000, true);
        int intInRangeAt2 = intInRangeAt(splitParams, 1, 5000, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 15000, true);
        int intInRangeAt3 = intInRangeAt(splitParams, 2, 5, 1, 100, true);
        int intInRangeAt4 = intInRangeAt(splitParams, 3, 50, 20, 60000, true);
        return intInRangeAt + "#" + intInRangeAt2 + "#" + intInRangeAt3 + "#" + ((intInRangeAt <= 0 || intInRangeAt4 <= intInRangeAt) ? intInRangeAt4 : -1) + "#" + intInRangeAt(splitParams, 4, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 300000, true) + "#" + intInRangeAt(splitParams, 5, 2500, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 300000, true) + "#" + intInRangeAt(splitParams, 6, 0, 0, 1, false) + "#" + intInRangeAt(splitParams, 7, 1, 0, 1, false);
    }

    private java.lang.String sanitizeAudioIceRecoveryParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return intInRangeAt(splitParams, 0, 5000, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 60000, false) + "#" + intInRangeAt(splitParams, 1, 5000, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 60000, false) + "#" + intInRangeAt(splitParams, 2, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 0, 60000, false) + "#" + intInRangeAt(splitParams, 3, 2, 0, 10, false);
    }

    public static int sanitizeAudioInitialCaptureMuteMs(int i9) {
        if (i9 < 0) {
            return 0;
        }
        return java.lang.Math.min(i9, 500);
    }

    private int sanitizeAudioOpenSLESMode(int i9) {
        if (i9 >= 0 && i9 <= 2) {
            return i9;
        }
        O8.a.h("Invalid AUDIO_OPENSL_ES_MODE=%d, fallback to 0", java.lang.Integer.valueOf(i9));
        return 0;
    }

    private int sanitizeAudioOpenSLESPerformanceMode(int i9) {
        if (isValidAudioOpenSLESPerformanceMode(i9)) {
            return i9;
        }
        O8.a.h("Invalid AUDIO_OPENSLES_PERFORMANCE_MODE=%d, fallback to LATENCY(1)", java.lang.Integer.valueOf(i9));
        return 1;
    }

    private int sanitizeAudioRecordSource(int i9) {
        if (isValidAudioRecordSource(i9)) {
            return i9;
        }
        O8.a.h("Invalid AUDIO_RECORD_SOURCE=%d, fallback to UNPROCESSED(%d)", java.lang.Integer.valueOf(i9), 9);
        return 9;
    }

    private java.lang.String sanitizeAutoGainControl2Params(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return boolIntAt(splitParams, 0, 1) + "#" + boolIntAt(splitParams, 1, 0) + "#" + floatInRangeAt(splitParams, 2, 5.0f, 0.0f, 80.0f) + "#" + floatInRangeAt(splitParams, 3, 15.0f, 0.0f, 80.0f) + "#" + floatInRangeAt(splitParams, 4, 8.0f, 0.0f, 80.0f) + "#" + floatInRangeAt(splitParams, 5, 20.0f, 0.5f, 40.0f) + "#" + floatInRangeAt(splitParams, 6, -60.0f, -90.0f, 0.0f);
    }

    private java.lang.String sanitizeBuiltinVadParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.fromValue(intAt(splitParams, 0, com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.AGGRESSIVE.getValue())).getValue() + "#" + sanitizeVadFrameMs(intAt(splitParams, 1, 10)) + "#" + intInRangeAt(splitParams, 2, 60, 1, com.google.protobuf.Reader.READ_DONE) + "#" + intInRangeAt(splitParams, 3, 60, 1, com.google.protobuf.Reader.READ_DONE);
    }

    private java.lang.String sanitizeCaptureLevelAdjustmentParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return floatInRangeAt(splitParams, 0, 1.4f, 0.0f, 10.0f) + "#" + floatInRangeAt(splitParams, 1, 1.0f, 0.0f, 10.0f) + "#" + boolIntAt(splitParams, 2, 0) + "#" + intInRangeAt(splitParams, 3, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE, 0, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    private int sanitizeCaptureLowPassFilterHz(int i9) {
        if (i9 < 500 || i9 > 20000) {
            return 6000;
        }
        return i9;
    }

    private java.lang.String sanitizeDynamicFecParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        int intInRangeAt = intInRangeAt(splitParams, 0, 5, 0, 100);
        int intInRangeAt2 = intInRangeAt(splitParams, 1, 2, 0, 100);
        if (intInRangeAt2 > intInRangeAt) {
            intInRangeAt2 = intInRangeAt;
        }
        return intInRangeAt + "#" + intInRangeAt2 + "#" + intInRangeAt(splitParams, 2, 0, 0, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
    }

    private java.lang.String sanitizeHowlingSuppressionParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return floatInRangeAt(splitParams, 0, 8.0f, 1.0f, 20.0f) + "#" + floatInRangeAt(splitParams, 1, 0.2f, 0.0f, 1.0f) + "#" + floatInRangeAt(splitParams, 2, 0.25f, 0.0f, 1.0f) + "#" + intInRangeAt(splitParams, 3, 30, 1, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) + "#" + intInRangeAt(splitParams, 4, 60, 1, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF) + "#" + floatInRangeAt(splitParams, 5, 1.0f, 0.5f, 3.0f) + "#" + floatInRangeAt(splitParams, 6, 1500.0f, 500.0f, 8000.0f);
    }

    private int sanitizeInitialRemoteSpeakingCount(int i9) {
        if (i9 < 1) {
            return 4;
        }
        return java.lang.Math.min(i9, 16);
    }

    private java.lang.String sanitizeJitterBufferParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return intInRangeAt(splitParams, 0, 40, 0, 100) + "#" + boolIntAt(splitParams, 1, 0) + "#" + intInRangeAt(splitParams, 2, 100, 1, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER) + "#" + intInRangeAt(splitParams, 3, 80, 0, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER) + "#" + intInRangeAt(splitParams, 4, 600, 0, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
    }

    private static java.lang.String sanitizeKeyValueParams(java.lang.String str, java.lang.String str2) {
        java.util.Map<java.lang.String, java.lang.String> parseKeyValueParams = parseKeyValueParams(str);
        return parseKeyValueParams.isEmpty() ? str2 : formatKeyValueParams(parseKeyValueParams);
    }

    private int sanitizeLogMaxFileMb(int i9) {
        if (i9 < 1 || i9 > 200) {
            return 20;
        }
        return i9;
    }

    private int sanitizeMaxRemoteSpeakingCount(int i9) {
        if (i9 <= 0) {
            return 0;
        }
        return java.lang.Math.min(i9, 16);
    }

    private java.lang.String sanitizeMicTouchDetectorParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return floatInRangeAt(splitParams, 0, 0.1f, 0.0f, 1.0f) + "#" + intInRangeAt(splitParams, 1, 80, 1, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER) + "#" + intInRangeAt(splitParams, 2, 200, 1, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER) + "#" + floatInRangeAt(splitParams, 3, 0.15f, 0.0f, 1.0f) + "#" + floatInRangeAt(splitParams, 4, 0.25f, 0.0f, 1.0f) + "#" + floatInRangeAt(splitParams, 5, 0.45f, 0.0f, 1.0f) + "#" + floatInRangeAt(splitParams, 6, 2000.0f, 0.0f, 8000.0f) + "#" + intInRangeAt(splitParams, 7, 80, 1, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER) + "#" + floatInRangeAt(splitParams, 8, 0.6f, 0.0f, 1.0f);
    }

    private int sanitizeOpusComplexity(int i9) {
        if (i9 < 0) {
            return 0;
        }
        if (i9 > 10) {
            return 10;
        }
        return i9;
    }

    private int sanitizeOpusOutputSampleRate(int i9) {
        if (i9 == 16000 || i9 == 48000) {
            return i9;
        }
        O8.a.h("Invalid AUDIO_OPUS_OUTPUT_SAMPLE_RATE=%d, fallback to 16000", java.lang.Integer.valueOf(i9));
        return 16000;
    }

    private int sanitizeOpusSampleRate(int i9) {
        if (i9 == 8000 || i9 == 16000 || i9 == 32000 || i9 == 48000) {
            return i9;
        }
        O8.a.h("Invalid AUDIO_OPUS_SAMPLE_RATE=%d, fallback to 16000", java.lang.Integer.valueOf(i9));
        return 16000;
    }

    private java.lang.String sanitizeOpusSdpParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return sanitizePtime(intAt(splitParams, 0, 20)) + "#" + intInRangeAt(splitParams, 1, 16000, 8000, 48000) + "#" + intInRangeAt(splitParams, 2, 18000, 6000, 510000) + "#" + boolIntAt(splitParams, 3, 1) + "#" + boolIntAt(splitParams, 4, 0) + "#" + boolIntAt(splitParams, 5, 0) + "#" + boolIntAt(splitParams, 6, 1) + "#" + sanitizeOpusSignalType(intAt(splitParams, 7, -1));
    }

    private int sanitizeOpusSignalType(int i9) {
        if (i9 < -1 || i9 > 1) {
            return -1;
        }
        return i9;
    }

    private float sanitizePlayoutBufferSizeFactor(float f9) {
        if (java.lang.Float.isNaN(f9) || java.lang.Float.isInfinite(f9) || f9 < 1.0f || f9 > 3.0f) {
            return 1.5f;
        }
        return f9;
    }

    private int sanitizePositiveMs(int i9, int i10) {
        return (i9 <= 0 || i9 > 300000) ? i10 : i9;
    }

    private int sanitizePtime(int i9) {
        if (i9 == 10 || i9 == 20 || i9 == 40 || i9 == 60 || i9 == 120) {
            return i9;
        }
        return 20;
    }

    private java.lang.String sanitizeRemoteSpeakingCountInfo(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return sanitizeInitialRemoteSpeakingCount(intAt(splitParams, 0, 3)) + "#" + sanitizeMaxRemoteSpeakingCount(intAt(splitParams, 1, 0));
    }

    private java.lang.String sanitizeRnnNoiseSuppressionParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return boolIntAt(splitParams, 0, 0) + "#" + floatInRangeAt(splitParams, 1, 0.85f, 0.0f, 1.0f) + "#" + floatInRangeAt(splitParams, 2, 0.05f, 0.0f, 1.0f) + "#" + intInRangeAt(splitParams, 3, 200, 0, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
    }

    private java.lang.String sanitizeRtpHeaderExtensions(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return boolIntAt(splitParams, 0, 1) + "#" + boolIntAt(splitParams, 1, 1) + "#" + boolIntAt(splitParams, 2, 1);
    }

    private void sanitizeRuntimeOverrides() {
        this.logLevel = com.garena.android.vodka.model.VodkaLogLevel.Companion.normalize(this.logLevel);
        this.logMaxFileMb = sanitizeLogMaxFileMb(this.logMaxFileMb);
        this.eventReportInternal = sanitizePositiveMs(this.eventReportInternal, 8000);
        this.tcpTimeout = sanitizeTcpTimeout(this.tcpTimeout);
        int sanitizePositiveMs = sanitizePositiveMs(this.tcpRetryDelayMs, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
        this.tcpRetryDelayMs = sanitizePositiveMs;
        this.tcpMaxRetryDelayMs = java.lang.Math.max(sanitizePositiveMs, sanitizePositiveMs(this.tcpMaxRetryDelayMs, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER));
        this.tcpHeartbeatInternal = sanitizeTcpHeartbeatInternal(this.tcpHeartbeatInternal, this.tcpTimeout);
        this.tcpRetries = java.lang.Math.max(0, this.tcpRetries);
        this.audioIceParams = sanitizeAudioIceParams(this.audioIceParams);
        this.audioIceRecoveryParams = sanitizeAudioIceRecoveryParams(this.audioIceRecoveryParams);
        this.audioDtlsParams = sanitizeAudioDtlsParams(this.audioDtlsParams);
        this.audioIceBundlePolicy = sanitizeAudioIceBundlePolicy(this.audioIceBundlePolicy);
        this.audioGoogAEC3Param = sanitizeKeyValueParams(this.audioGoogAEC3Param, "");
        this.audioGoogAEC3NewParam = sanitizeKeyValueParams(this.audioGoogAEC3NewParam, com.garena.android.vodka.model.VodkaAEC3Config.AUDIO_GOOG_AEC3_NEW_PARAM);
        this.audioGoogRnnNoiseSuppressionParams = sanitizeRnnNoiseSuppressionParams(this.audioGoogRnnNoiseSuppressionParams);
        this.audioGoogHowlingSuppressionParams = sanitizeHowlingSuppressionParams(this.audioGoogHowlingSuppressionParams);
        this.audioGoogTransientSuppressionParams = sanitizeTransientSuppressionParams(this.audioGoogTransientSuppressionParams);
        this.audioGoogMicTouchDetectorParams = sanitizeMicTouchDetectorParams(this.audioGoogMicTouchDetectorParams);
        this.audioGoogAutoGainControl2Params = sanitizeAutoGainControl2Params(this.audioGoogAutoGainControl2Params);
        this.audioGoogSpeexDspParams = sanitizeSpeexDspParams(this.audioGoogSpeexDspParams);
        this.audioOpusSampleRate = sanitizeOpusSampleRate(this.audioOpusSampleRate);
        this.audioOpusOutputSampleRate = sanitizeOpusOutputSampleRate(this.audioOpusOutputSampleRate);
        this.audioOpusComplexity = sanitizeOpusComplexity(this.audioOpusComplexity);
        this.audioBufferDuration = sanitizeAudioBufferDuration(this.audioBufferDuration);
        this.audioOpusSdpParams = sanitizeOpusSdpParams(this.audioOpusSdpParams);
        this.audioRtpHeaderExtensions = sanitizeRtpHeaderExtensions(this.audioRtpHeaderExtensions);
        this.audioRemoteSpeakingCountInfo = sanitizeRemoteSpeakingCountInfo(this.audioRemoteSpeakingCountInfo);
        this.audioBuiltinVadParams = sanitizeBuiltinVadParams(this.audioBuiltinVadParams);
        this.audioSpeakingVadParams = sanitizeSpeakingVadParams(this.audioSpeakingVadParams);
        this.audioJitterBufferParams = sanitizeJitterBufferParams(this.audioJitterBufferParams);
        this.audioDynamicFecParams = sanitizeDynamicFecParams(this.audioDynamicFecParams);
        this.audioUplinkLossSimParams = sanitizeUplinkLossSimParams(this.audioUplinkLossSimParams);
        this.audioAecmParam = sanitizeAecmParam(this.audioAecmParam);
        this.audioAec3AppendDelayMs = sanitizeAec3AppendDelayMs(this.audioAec3AppendDelayMs);
        this.audioGoogCaptureLowPassFilterHz = sanitizeCaptureLowPassFilterHz(this.audioGoogCaptureLowPassFilterHz);
        this.audioFixedGain = sanitizeAudioFixedGain(this.audioFixedGain);
        this.audioFixedGainCeiling = sanitizeAudioFixedGainCeiling(this.audioFixedGainCeiling);
        this.audioInitialCaptureMuteMs = sanitizeAudioInitialCaptureMuteMs(this.audioInitialCaptureMuteMs);
        this.audioRecordSource = sanitizeAudioRecordSource(this.audioRecordSource);
        this.audioOpenSLESMode = sanitizeAudioOpenSLESMode(this.audioOpenSLESMode);
        this.audioOpenSLESPerformanceMode = sanitizeAudioOpenSLESPerformanceMode(this.audioOpenSLESPerformanceMode);
        this.audioPlayoutBufferSizeFactor = sanitizePlayoutBufferSizeFactor(this.audioPlayoutBufferSizeFactor);
        this.audioGoogCaptureLevelAdjustmentParams = sanitizeCaptureLevelAdjustmentParams(this.audioGoogCaptureLevelAdjustmentParams);
        this.threadWatchdogParams = sanitizeThreadWatchdogParams(this.threadWatchdogParams);
        this.audioEncoderQueueDropParams = sanitizeAudioEncoderQueueDropParams(this.audioEncoderQueueDropParams);
        this.audioHeapTrimParams = sanitizeAudioHeapTrimParams(this.audioHeapTrimParams);
        this.statsSkipMemberThreshold = sanitizeStatsSkipMemberThreshold(this.statsSkipMemberThreshold);
    }

    private java.lang.String sanitizeSpeakingVadParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return intInRangeAt(splitParams, 0, 60, 1, com.google.protobuf.Reader.READ_DONE) + "#" + intInRangeAt(splitParams, 1, 60, 1, com.google.protobuf.Reader.READ_DONE) + "#" + intInRangeAt(splitParams, 2, 500, 300, 800);
    }

    private java.lang.String sanitizeSpeexDspParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return boolIntAt(splitParams, 0, 0) + "#" + boolIntAt(splitParams, 1, 0) + "#" + boolIntAt(splitParams, 2, 0) + "#" + intInRangeAt(splitParams, 3, -25, -100, 0) + "#" + floatInRangeAt(splitParams, 4, 24000.0f, 0.0f, 32768.0f) + "#" + intInRangeAt(splitParams, 5, 30, 0, 80) + "#" + intInRangeAt(splitParams, 6, 200, 20, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
    }

    private int sanitizeStatsSkipMemberThreshold(int i9) {
        if (i9 < 0) {
            return 0;
        }
        return i9;
    }

    private int sanitizeTcpHeartbeatInternal(int i9, int i10) {
        int sanitizePositiveMs = sanitizePositiveMs(i9, 3000);
        return sanitizePositiveMs < i10 ? sanitizePositiveMs : java.lang.Math.min(3000, java.lang.Math.max(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, i10 - com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF));
    }

    private int sanitizeTcpTimeout(int i9) {
        if (i9 < 2000 || i9 > 300000) {
            return 5000;
        }
        return i9;
    }

    private java.lang.String sanitizeThreadWatchdogParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        int intInRangeAt = intInRangeAt(splitParams, 0, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 200, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
        int intInRangeAt2 = intInRangeAt(splitParams, 1, 3000, 500, 60000);
        if (intInRangeAt2 <= intInRangeAt) {
            intInRangeAt2 = java.lang.Math.min(60000, intInRangeAt * 3);
        }
        return intInRangeAt + "#" + intInRangeAt2 + "#" + intInRangeAt(splitParams, 2, 5000, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 600000);
    }

    private java.lang.String sanitizeTransientSuppressionParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return floatInRangeAt(splitParams, 0, 0.08f, 0.0f, 1.0f) + "#" + floatInRangeAt(splitParams, 1, 2.0f, 0.1f, 100.0f) + "#" + intInRangeAt(splitParams, 2, 5, 0, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
    }

    private java.lang.String sanitizeUplinkLossSimParams(java.lang.String str) {
        java.lang.String[] splitParams = splitParams(str);
        return intInRangeAt(splitParams, 0, 10, 0, 100) + "#" + intInRangeAt(splitParams, 1, 1, 1, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
    }

    private int sanitizeVadFrameMs(int i9) {
        if (i9 == 10 || i9 == 20 || i9 == 30) {
            return i9;
        }
        return 10;
    }

    private java.lang.String[] splitBuiltinVadParams() {
        return splitParams(this.audioBuiltinVadParams);
    }

    private static java.lang.String[] splitParams(java.lang.String str) {
        return (str == null || str.isEmpty()) ? new java.lang.String[0] : str.split("#", -1);
    }

    private java.lang.String[] splitSpeakingVadParams() {
        return splitParams(this.audioSpeakingVadParams);
    }

    private java.lang.String toBaseComplexConfigKey(java.lang.String str) {
        if (!android.text.TextUtils.isEmpty(str)) {
            java.lang.String str2 = COMPLEX_AUDIO_CONFIG_PREFIX;
            if (str.startsWith(str2)) {
                java.lang.String substring = str.substring(str2.length());
                if (android.text.TextUtils.isEmpty(substring)) {
                    return null;
                }
                java.lang.String str3 = "AUDIO_" + substring;
                if (hasConfigKey(str3)) {
                    return str3;
                }
            }
        }
        return null;
    }

    public static java.lang.String webRtcLogSeverityName(int i9) {
        return i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "INVALID->LS_WARNING" : "LS_NONE" : "LS_ERROR" : "LS_WARNING" : "LS_INFO" : "LS_VERBOSE";
    }

    public void applyChannelEnvType(com.garena.android.vodka.model.unity.ChannelEnvType channelEnvType) {
        if (channelEnvType == null) {
            channelEnvType = com.garena.android.vodka.model.unity.ChannelEnvType.SIMPLE;
        }
        if (com.garena.android.vodka.model.VodkaNetConfigs.AnonymousClass1.$SwitchMap$com$garena$android$vodka$model$unity$ChannelEnvType[channelEnvType.ordinal()] == 1) {
            applyComplexConfigOverrides();
        }
        sanitizeRuntimeOverrides();
        normalizeAudioConfigDependencies();
        O8.a.a("Applied channel env params: %s", channelEnvType);
    }

    public com.garena.android.vodka.model.VodkaNetConfigs copy() {
        com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs = new com.garena.android.vodka.model.VodkaNetConfigs();
        for (java.lang.reflect.Field field : com.garena.android.vodka.model.VodkaNetConfigs.class.getDeclaredFields()) {
            if (field.getAnnotation(com.garena.android.vodka.model.ConfigKey.class) != null) {
                field.setAccessible(true);
                try {
                    field.set(vodkaNetConfigs, field.get(this));
                } catch (java.lang.IllegalAccessException e9) {
                    O8.a.i(e9, "Failed to copy field '%s'", field.getName());
                }
            }
        }
        vodkaNetConfigs.complexConfigOverrides.clear();
        vodkaNetConfigs.complexConfigOverrides.putAll(this.complexConfigOverrides);
        vodkaNetConfigs.sanitizeRuntimeOverrides();
        vodkaNetConfigs.normalizeAudioConfigDependencies();
        return vodkaNetConfigs;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs = (com.garena.android.vodka.model.VodkaNetConfigs) obj;
            if (this.eventReportEnable == vodkaNetConfigs.eventReportEnable && this.eventReportInternal == vodkaNetConfigs.eventReportInternal && this.reportEnable == vodkaNetConfigs.reportEnable && j$.util.Objects.equals(getLogName(), vodkaNetConfigs.getLogName()) && this.logLevel == vodkaNetConfigs.logLevel && this.logMaxFileMb == vodkaNetConfigs.logMaxFileMb && this.tcpTimeout == vodkaNetConfigs.tcpTimeout && this.tcpRetries == vodkaNetConfigs.tcpRetries && this.tcpRetryDelayMs == vodkaNetConfigs.tcpRetryDelayMs && this.tcpMaxRetryDelayMs == vodkaNetConfigs.tcpMaxRetryDelayMs && this.tcpHeartbeatInternal == vodkaNetConfigs.tcpHeartbeatInternal && this.audioDataChannelPingIntervalMs == vodkaNetConfigs.audioDataChannelPingIntervalMs && j$.util.Objects.equals(this.audioIceParams, vodkaNetConfigs.audioIceParams) && j$.util.Objects.equals(this.audioIceRecoveryParams, vodkaNetConfigs.audioIceRecoveryParams) && this.audioIceBundlePolicy == vodkaNetConfigs.audioIceBundlePolicy && j$.util.Objects.equals(this.audioDtlsParams, vodkaNetConfigs.audioDtlsParams) && this.audioAecAlg == vodkaNetConfigs.audioAecAlg && this.audioAgcAlg == vodkaNetConfigs.audioAgcAlg && this.audioNsAlg == vodkaNetConfigs.audioNsAlg && j$.util.Objects.equals(this.audioGoogAEC3Param, vodkaNetConfigs.audioGoogAEC3Param) && j$.util.Objects.equals(this.audioGoogAEC3NewParam, vodkaNetConfigs.audioGoogAEC3NewParam) && this.audioAec3AppendDelayMs == vodkaNetConfigs.audioAec3AppendDelayMs && this.audioAec3LocalDelayCacheEnable == vodkaNetConfigs.audioAec3LocalDelayCacheEnable && this.audioFixedGain == vodkaNetConfigs.audioFixedGain && this.audioFixedGainCeiling == vodkaNetConfigs.audioFixedGainCeiling && this.audioInitialCaptureMuteMs == vodkaNetConfigs.audioInitialCaptureMuteMs && this.audioGoogNoiseSuppression == vodkaNetConfigs.audioGoogNoiseSuppression && this.audioGoogNoiseSuppressionLevel == vodkaNetConfigs.audioGoogNoiseSuppressionLevel && this.audioGoogRnnNoiseSuppression == vodkaNetConfigs.audioGoogRnnNoiseSuppression && j$.util.Objects.equals(this.audioGoogRnnNoiseSuppressionParams, vodkaNetConfigs.audioGoogRnnNoiseSuppressionParams) && this.audioGoogHowlingSuppression == vodkaNetConfigs.audioGoogHowlingSuppression && j$.util.Objects.equals(this.audioGoogHowlingSuppressionParams, vodkaNetConfigs.audioGoogHowlingSuppressionParams) && this.audioGoogTransientSuppression == vodkaNetConfigs.audioGoogTransientSuppression && j$.util.Objects.equals(this.audioGoogTransientSuppressionParams, vodkaNetConfigs.audioGoogTransientSuppressionParams) && this.audioGoogMicTouchDetector == vodkaNetConfigs.audioGoogMicTouchDetector && j$.util.Objects.equals(this.audioGoogMicTouchDetectorParams, vodkaNetConfigs.audioGoogMicTouchDetectorParams) && this.audioGoogHighpassFilter == vodkaNetConfigs.audioGoogHighpassFilter && this.audioGoogCaptureLowPassFilter == vodkaNetConfigs.audioGoogCaptureLowPassFilter && this.audioGoogCaptureLowPassFilterHz == vodkaNetConfigs.audioGoogCaptureLowPassFilterHz && this.audioGoogAutoGainControl == vodkaNetConfigs.audioGoogAutoGainControl && this.audioGoogAutoGainControl2 == vodkaNetConfigs.audioGoogAutoGainControl2 && j$.util.Objects.equals(this.audioGoogAutoGainControl2Params, vodkaNetConfigs.audioGoogAutoGainControl2Params) && j$.util.Objects.equals(this.audioGoogSpeexDspParams, vodkaNetConfigs.audioGoogSpeexDspParams) && this.audioGoogCaptureLevelAdjustment == vodkaNetConfigs.audioGoogCaptureLevelAdjustment && j$.util.Objects.equals(this.audioGoogCaptureLevelAdjustmentParams, vodkaNetConfigs.audioGoogCaptureLevelAdjustmentParams) && this.audioOpusSampleRate == vodkaNetConfigs.audioOpusSampleRate && this.audioOpusOutputSampleRate == vodkaNetConfigs.audioOpusOutputSampleRate && this.audioOpusComplexity == vodkaNetConfigs.audioOpusComplexity && this.audioOpusExternalVadDtxEnable == vodkaNetConfigs.audioOpusExternalVadDtxEnable && this.audioBufferDuration == vodkaNetConfigs.audioBufferDuration && j$.util.Objects.equals(this.audioRemoteSpeakingCountInfo, vodkaNetConfigs.audioRemoteSpeakingCountInfo) && this.audioSdpCompressEnable == vodkaNetConfigs.audioSdpCompressEnable && j$.util.Objects.equals(this.audioOpusSdpParams, vodkaNetConfigs.audioOpusSdpParams) && j$.util.Objects.equals(this.audioRtpHeaderExtensions, vodkaNetConfigs.audioRtpHeaderExtensions) && this.audioPcmDumpEnable == vodkaNetConfigs.audioPcmDumpEnable && j$.util.Objects.equals(this.audioBuiltinVadParams, vodkaNetConfigs.audioBuiltinVadParams) && j$.util.Objects.equals(this.audioSpeakingVadParams, vodkaNetConfigs.audioSpeakingVadParams) && j$.util.Objects.equals(this.audioJitterBufferParams, vodkaNetConfigs.audioJitterBufferParams) && this.audioDynamicFecEnable == vodkaNetConfigs.audioDynamicFecEnable && j$.util.Objects.equals(this.audioDynamicFecParams, vodkaNetConfigs.audioDynamicFecParams) && this.audioUplinkLossSimEnable == vodkaNetConfigs.audioUplinkLossSimEnable && j$.util.Objects.equals(this.audioUplinkLossSimParams, vodkaNetConfigs.audioUplinkLossSimParams) && j$.util.Objects.equals(this.audioAecmParam, vodkaNetConfigs.audioAecmParam) && java.lang.Float.compare(this.audioPlayoutBufferSizeFactor, vodkaNetConfigs.audioPlayoutBufferSizeFactor) == 0 && this.audioDevicePeriodicStatsEnable == vodkaNetConfigs.audioDevicePeriodicStatsEnable && this.audioTrackAttributeCacheEnable == vodkaNetConfigs.audioTrackAttributeCacheEnable && this.audioOpenSLESMode == vodkaNetConfigs.audioOpenSLESMode && this.audioOpenSLESPerformanceMode == vodkaNetConfigs.audioOpenSLESPerformanceMode && this.audioRecordSource == vodkaNetConfigs.audioRecordSource && this.statsSkipMemberThreshold == vodkaNetConfigs.statsSkipMemberThreshold && this.rtpPacketLogEnable == vodkaNetConfigs.rtpPacketLogEnable && this.threadWatchdogEnable == vodkaNetConfigs.threadWatchdogEnable && j$.util.Objects.equals(this.threadWatchdogParams, vodkaNetConfigs.threadWatchdogParams) && this.audioEncoderQueueDropEnable == vodkaNetConfigs.audioEncoderQueueDropEnable && j$.util.Objects.equals(this.audioEncoderQueueDropParams, vodkaNetConfigs.audioEncoderQueueDropParams) && this.audioHeapTrimEnable == vodkaNetConfigs.audioHeapTrimEnable && j$.util.Objects.equals(this.audioHeapTrimParams, vodkaNetConfigs.audioHeapTrimParams) && this.audioWebRtcLogSeverity == vodkaNetConfigs.audioWebRtcLogSeverity && j$.util.Objects.equals(this.eventReportAddress, vodkaNetConfigs.eventReportAddress) && j$.util.Objects.equals(this.reportAddress, vodkaNetConfigs.reportAddress) && j$.util.Objects.equals(this.complexConfigOverrides, vodkaNetConfigs.complexConfigOverrides)) {
                return true;
            }
        }
        return false;
    }

    public int getAudioAec3AppendDelayMs() {
        return this.audioAec3AppendDelayMs;
    }

    public com.garena.android.vodka.model.VodkaNetConfigs.AudioAecAlg getAudioAecAlg() {
        return this.audioAecAlg;
    }

    public int getAudioAecmDelayBlocks() {
        return intAt(splitParams(this.audioAecmParam), 1, 0);
    }

    public int getAudioAecmEchoMode() {
        return intAt(splitParams(this.audioAecmParam), 0, 2);
    }

    public com.garena.android.vodka.model.VodkaNetConfigs.AudioAgcAlg getAudioAgcAlg() {
        return this.audioAgcAlg;
    }

    public int getAudioBitRate() {
        return 16000;
    }

    public int getAudioBufferDuration() {
        return this.audioBufferDuration;
    }

    public int getAudioChannelCount() {
        return 1;
    }

    public int getAudioDataChannelPingIntervalMs() {
        int i9 = this.audioDataChannelPingIntervalMs;
        if (i9 > 0) {
            return i9;
        }
        return 15000;
    }

    public java.lang.String getAudioDtlsParams() {
        return this.audioDtlsParams;
    }

    public int getAudioDynamicFecLossOffPercent() {
        return intInRangeAt(splitParams(this.audioDynamicFecParams), 1, 2, 0, 100);
    }

    public int getAudioDynamicFecLossOnPercent() {
        return intInRangeAt(splitParams(this.audioDynamicFecParams), 0, 5, 0, 100);
    }

    public int getAudioDynamicFecRttThresholdMs() {
        return intInRangeAt(splitParams(this.audioDynamicFecParams), 2, 0, 0, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
    }

    public int getAudioEncoderQueueDropMaxLatencyMs() {
        return intInRangeAt(splitParams(this.audioEncoderQueueDropParams), 0, 300, 50, 5000);
    }

    public int getAudioFixedGain() {
        return this.audioFixedGain;
    }

    public int getAudioFixedGainCeiling() {
        return this.audioFixedGainCeiling;
    }

    public int getAudioFrameSizeMs() {
        return 10;
    }

    public java.util.Map<java.lang.String, java.lang.String> getAudioGoogAEC3NewParams() {
        return parseKeyValueParams(this.audioGoogAEC3NewParam);
    }

    public java.util.Map<java.lang.String, java.lang.String> getAudioGoogAEC3Params() {
        return parseKeyValueParams(this.audioGoogAEC3Param);
    }

    public float getAudioGoogAutoGainControl2HeadroomDb() {
        return floatAt(splitParams(this.audioGoogAutoGainControl2Params), 2, 5.0f);
    }

    public float getAudioGoogAutoGainControl2InitialGainDb() {
        return floatAt(splitParams(this.audioGoogAutoGainControl2Params), 4, 8.0f);
    }

    public float getAudioGoogAutoGainControl2MaxGainChangeDbPerSec() {
        return floatAt(splitParams(this.audioGoogAutoGainControl2Params), 5, 20.0f);
    }

    public float getAudioGoogAutoGainControl2MaxGainDb() {
        return floatAt(splitParams(this.audioGoogAutoGainControl2Params), 3, 15.0f);
    }

    public float getAudioGoogAutoGainControl2MaxOutputNoiseLevelDbfs() {
        return floatAt(splitParams(this.audioGoogAutoGainControl2Params), 6, -60.0f);
    }

    public int getAudioGoogCaptureLevelAdjustmentAnalogMicGainEmulationInitialLevel() {
        return intAt(splitParams(this.audioGoogCaptureLevelAdjustmentParams), 3, com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
    }

    public float getAudioGoogCaptureLevelAdjustmentPostGainFactor() {
        return floatAt(splitParams(this.audioGoogCaptureLevelAdjustmentParams), 1, 1.0f);
    }

    public float getAudioGoogCaptureLevelAdjustmentPreGainFactor() {
        return floatAt(splitParams(this.audioGoogCaptureLevelAdjustmentParams), 0, 1.4f);
    }

    public int getAudioGoogCaptureLowPassFilterHz() {
        return this.audioGoogCaptureLowPassFilterHz;
    }

    public float getAudioGoogHowlingCutoffHz() {
        return floatAt(splitParams(this.audioGoogHowlingSuppressionParams), 6, 1500.0f);
    }

    public int getAudioGoogHowlingDampingFrames() {
        return intAt(splitParams(this.audioGoogHowlingSuppressionParams), 4, 60);
    }

    public float getAudioGoogHowlingDampingGain() {
        return floatAt(splitParams(this.audioGoogHowlingSuppressionParams), 2, 0.25f);
    }

    public int getAudioGoogHowlingFramesTrigger() {
        return intAt(splitParams(this.audioGoogHowlingSuppressionParams), 3, 30);
    }

    public float getAudioGoogHowlingMakeupGain() {
        return floatAt(splitParams(this.audioGoogHowlingSuppressionParams), 5, 1.0f);
    }

    public float getAudioGoogHowlingShiftHz() {
        return floatAt(splitParams(this.audioGoogHowlingSuppressionParams), 0, 8.0f);
    }

    public float getAudioGoogHowlingThreshold() {
        return floatAt(splitParams(this.audioGoogHowlingSuppressionParams), 1, 0.2f);
    }

    public float getAudioGoogMicTouchDetectorDuckCutoffHz() {
        return floatAt(splitParams(this.audioGoogMicTouchDetectorParams), 6, 2000.0f);
    }

    public float getAudioGoogMicTouchDetectorDuckGain() {
        return floatAt(splitParams(this.audioGoogMicTouchDetectorParams), 0, 0.1f);
    }

    public float getAudioGoogMicTouchDetectorHfRatioThreshold() {
        return floatAt(splitParams(this.audioGoogMicTouchDetectorParams), 5, 0.45f);
    }

    public int getAudioGoogMicTouchDetectorHoldMs() {
        return intAt(splitParams(this.audioGoogMicTouchDetectorParams), 1, 80);
    }

    public float getAudioGoogMicTouchDetectorPeriodicityThreshold() {
        return floatAt(splitParams(this.audioGoogMicTouchDetectorParams), 8, 0.6f);
    }

    public int getAudioGoogMicTouchDetectorReleaseMs() {
        return intAt(splitParams(this.audioGoogMicTouchDetectorParams), 2, 200);
    }

    public float getAudioGoogMicTouchDetectorRmsThreshold() {
        return floatAt(splitParams(this.audioGoogMicTouchDetectorParams), 3, 0.15f);
    }

    public int getAudioGoogMicTouchDetectorSustainMs() {
        return intAt(splitParams(this.audioGoogMicTouchDetectorParams), 7, 80);
    }

    public float getAudioGoogMicTouchDetectorZcrThreshold() {
        return floatAt(splitParams(this.audioGoogMicTouchDetectorParams), 4, 0.25f);
    }

    public com.garena.android.vodka.model.VodkaNetConfigs.AudioNoiseSuppressionLevel getAudioGoogNoiseSuppressionLevel() {
        return this.audioGoogNoiseSuppressionLevel;
    }

    public float getAudioGoogRnnNoiseSuppressionAttenuationGain() {
        return floatAt(splitParams(this.audioGoogRnnNoiseSuppressionParams), 2, 0.05f);
    }

    public int getAudioGoogRnnNoiseSuppressionGraceMs() {
        return intAt(splitParams(this.audioGoogRnnNoiseSuppressionParams), 3, 200);
    }

    public float getAudioGoogRnnNoiseSuppressionVadThreshold() {
        return floatAt(splitParams(this.audioGoogRnnNoiseSuppressionParams), 1, 0.85f);
    }

    public float getAudioGoogSpeexDspAgcLevel() {
        return floatAt(splitParams(this.audioGoogSpeexDspParams), 4, 24000.0f);
    }

    public int getAudioGoogSpeexDspAgcMaxGainDb() {
        return intAt(splitParams(this.audioGoogSpeexDspParams), 5, 30);
    }

    public int getAudioGoogSpeexDspEchoFilterMs() {
        return intAt(splitParams(this.audioGoogSpeexDspParams), 6, 200);
    }

    public int getAudioGoogSpeexDspNsSuppressDb() {
        return intAt(splitParams(this.audioGoogSpeexDspParams), 3, -25);
    }

    public float getAudioGoogTransientSuppressionAttenuationGain() {
        return floatAt(splitParams(this.audioGoogTransientSuppressionParams), 0, 0.08f);
    }

    public int getAudioGoogTransientSuppressionHoldFrames() {
        return intAt(splitParams(this.audioGoogTransientSuppressionParams), 2, 5);
    }

    public float getAudioGoogTransientSuppressionSpikeRatio() {
        return floatAt(splitParams(this.audioGoogTransientSuppressionParams), 1, 2.0f);
    }

    public int getAudioHeapTrimIntervalMs() {
        return intAt(splitParams(this.audioHeapTrimParams), 0, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
    }

    public int getAudioIceBundlePolicy() {
        return this.audioIceBundlePolicy;
    }

    public java.lang.String getAudioIceBundlePolicyName() {
        return formatAudioIceBundlePolicy(this.audioIceBundlePolicy);
    }

    public int getAudioIceCandidateNetworkPolicy() {
        return intAt(splitParams(this.audioIceParams), 6, 0);
    }

    public java.lang.String getAudioIceCandidateNetworkPolicyName() {
        return formatAudioIceCandidateNetworkPolicy(getAudioIceCandidateNetworkPolicy());
    }

    public java.lang.Integer getAudioIceCheckMinIntervalMs() {
        return optionalPositiveIntAt(splitParams(this.audioIceParams), 3, 20, 60000);
    }

    public int getAudioIceConnectionReceivingTimeoutMs() {
        return intAt(splitParams(this.audioIceParams), 0, -1);
    }

    public int getAudioIceContinualGatheringPolicy() {
        return intAt(splitParams(this.audioIceParams), 7, 1);
    }

    public java.lang.String getAudioIceContinualGatheringPolicyName() {
        return formatAudioIceContinualGatheringPolicy(getAudioIceContinualGatheringPolicy());
    }

    public long getAudioIceDisconnectedGracePeriodMs() {
        return intAt(splitParams(this.audioIceRecoveryParams), 0, 5000);
    }

    public int getAudioIceMaxRestartAttempts() {
        return intAt(splitParams(this.audioIceRecoveryParams), 3, 2);
    }

    public java.lang.String getAudioIceParams() {
        return this.audioIceParams;
    }

    public java.lang.String getAudioIceRecoveryParams() {
        return this.audioIceRecoveryParams;
    }

    public long getAudioIceRestartFailureRetryDelayMs() {
        return intAt(splitParams(this.audioIceRecoveryParams), 2, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
    }

    public long getAudioIceRestartRecoveryTimeoutMs() {
        return intAt(splitParams(this.audioIceRecoveryParams), 1, 5000);
    }

    public java.lang.Integer getAudioIceStableWritableConnectionPingIntervalMs() {
        return optionalPositiveIntAt(splitParams(this.audioIceParams), 5, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 300000);
    }

    public java.lang.Integer getAudioIceStunCandidateKeepaliveIntervalMs() {
        return optionalPositiveIntAt(splitParams(this.audioIceParams), 4, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 300000);
    }

    public java.lang.Integer getAudioIceUnwritableMinChecks() {
        return optionalPositiveIntAt(splitParams(this.audioIceParams), 2, 1, 100);
    }

    public java.lang.Integer getAudioIceUnwritableTimeoutMs() {
        return optionalPositiveIntAt(splitParams(this.audioIceParams), 1, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 300000);
    }

    public int getAudioInitialCaptureMuteMs() {
        return this.audioInitialCaptureMuteMs;
    }

    public int getAudioInitialRemoteSpeakingCount() {
        return intAt(splitParams(this.audioRemoteSpeakingCountInfo), 0, 3);
    }

    public int getAudioJitterBufferMaxDelayMs() {
        return intAt(splitParams(this.audioJitterBufferParams), 4, 600);
    }

    public int getAudioJitterBufferMaxPackets() {
        return intAt(splitParams(this.audioJitterBufferParams), 2, 100);
    }

    public int getAudioJitterBufferMinDelayMs() {
        return intAt(splitParams(this.audioJitterBufferParams), 3, 80);
    }

    public int getAudioJitterBufferPostponeDecodeLevel() {
        return intAt(splitParams(this.audioJitterBufferParams), 0, 40);
    }

    public int getAudioMaxRemoteSpeakingCount() {
        return intAt(splitParams(this.audioRemoteSpeakingCountInfo), 1, 0);
    }

    public com.garena.android.vodka.model.VodkaNetConfigs.AudioNsAlg getAudioNsAlg() {
        return this.audioNsAlg;
    }

    public int getAudioOpenSLESMode() {
        return this.audioOpenSLESMode;
    }

    public int getAudioOpenSLESPerformanceMode() {
        return this.audioOpenSLESPerformanceMode;
    }

    public int getAudioOpusComplexity() {
        return this.audioOpusComplexity;
    }

    public int getAudioOpusMaxAverageBitRate() {
        return intAt(splitParams(this.audioOpusSdpParams), 2, 18000);
    }

    public int getAudioOpusMaxPlaybackRate() {
        return intAt(splitParams(this.audioOpusSdpParams), 1, 16000);
    }

    public int getAudioOpusOutputSampleRate() {
        return this.audioOpusOutputSampleRate;
    }

    public int getAudioOpusSampleRate() {
        return this.audioOpusSampleRate;
    }

    public int getAudioOpusSignalType() {
        return intAt(splitParams(this.audioOpusSdpParams), 7, -1);
    }

    public int getAudioOpusSpropStereo() {
        return intAt(splitParams(this.audioOpusSdpParams), 4, 0);
    }

    public int getAudioOpusStereo() {
        return intAt(splitParams(this.audioOpusSdpParams), 5, 0);
    }

    public int getAudioOpusUseDtx() {
        return intAt(splitParams(this.audioOpusSdpParams), 6, 1);
    }

    public int getAudioOpusUseInbandFec() {
        return intAt(splitParams(this.audioOpusSdpParams), 3, 1);
    }

    public int getAudioPayloadType() {
        return 111;
    }

    public float getAudioPlayoutBufferSizeFactor() {
        return this.audioPlayoutBufferSizeFactor;
    }

    public int getAudioPtime() {
        return intAt(splitParams(this.audioOpusSdpParams), 0, 20);
    }

    public int getAudioRecordSource() {
        return this.audioRecordSource;
    }

    public java.lang.String getAudioRemoteSpeakingCountInfo() {
        return this.audioRemoteSpeakingCountInfo;
    }

    public java.lang.String getAudioRtpHeaderExtensions() {
        return this.audioRtpHeaderExtensions;
    }

    public int getAudioSignalingSpeakingStatusHangoverMs() {
        return intInRangeAt(splitSpeakingVadParams(), 2, 500, 300, 800);
    }

    public int getAudioSignalingVadSilenceThreshold() {
        return intInRangeAt(splitSpeakingVadParams(), 1, getAudioVadSilenceThreshold(), 1, com.google.protobuf.Reader.READ_DONE);
    }

    public int getAudioSignalingVadSpeechThreshold() {
        return intInRangeAt(splitSpeakingVadParams(), 0, getAudioVadSpeechThreshold(), 1, com.google.protobuf.Reader.READ_DONE);
    }

    public int getAudioUplinkLossSimBurstLength() {
        return intInRangeAt(splitParams(this.audioUplinkLossSimParams), 1, 1, 1, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
    }

    public int getAudioUplinkLossSimLossPercent() {
        return intInRangeAt(splitParams(this.audioUplinkLossSimParams), 0, 10, 0, 100);
    }

    public int getAudioVadFrameMs() {
        return sanitizeVadFrameMs(intAt(splitBuiltinVadParams(), 1, 10));
    }

    public com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode getAudioVadMode() {
        return com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.fromValue(intAt(splitBuiltinVadParams(), 0, com.garena.android.vodka.model.VodkaNetConfigs.AudioVadMode.AGGRESSIVE.getValue()));
    }

    public int getAudioVadSilenceThreshold() {
        return intAt(splitBuiltinVadParams(), 3, 60);
    }

    public int getAudioVadSpeechThreshold() {
        return intAt(splitBuiltinVadParams(), 2, 60);
    }

    public int getAudioWebRtcLogSeverity() {
        int i9 = this.audioWebRtcLogSeverity;
        if (i9 < 0 || i9 > 4) {
            return 2;
        }
        return i9;
    }

    public java.util.List<java.lang.String> getEventReportAddresses() {
        return parseAddressList(this.eventReportAddress);
    }

    public int getEventReportInternal() {
        return this.eventReportInternal;
    }

    public int getLogLevel() {
        return com.garena.android.vodka.model.VodkaLogLevel.Companion.normalize(this.logLevel);
    }

    public int getLogMaxFileMb() {
        return this.logMaxFileMb;
    }

    public java.lang.String getLogName() {
        return android.text.TextUtils.isEmpty(this.logName) ? "vodka_sdk" : this.logName;
    }

    public java.util.List<java.lang.String> getReportAddresses() {
        return parseAddressList(this.reportAddress);
    }

    public int getStatsSkipMemberThreshold() {
        return this.statsSkipMemberThreshold;
    }

    public int getTcpHeartbeatInternal() {
        return this.tcpHeartbeatInternal;
    }

    public int getTcpMaxRetryDelayMs() {
        return this.tcpMaxRetryDelayMs;
    }

    public int getTcpRetries() {
        return this.tcpRetries;
    }

    public int getTcpRetryDelayMs() {
        return this.tcpRetryDelayMs;
    }

    public int getTcpTimeout() {
        return this.tcpTimeout;
    }

    public int getThreadWatchdogHeartbeatMs() {
        return intInRangeAt(splitParams(this.threadWatchdogParams), 0, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 200, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);
    }

    public int getThreadWatchdogReDumpIntervalMs() {
        return intInRangeAt(splitParams(this.threadWatchdogParams), 2, 5000, com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF, 600000);
    }

    public int getThreadWatchdogStallThresholdMs() {
        return intInRangeAt(splitParams(this.threadWatchdogParams), 1, 3000, 500, 60000);
    }

    public int hashCode() {
        return j$.util.Objects.hash(this.eventReportAddress, java.lang.Boolean.valueOf(this.eventReportEnable), java.lang.Integer.valueOf(this.eventReportInternal), java.lang.Boolean.valueOf(this.reportEnable), this.reportAddress, getLogName(), java.lang.Integer.valueOf(this.logLevel), java.lang.Integer.valueOf(this.logMaxFileMb), java.lang.Integer.valueOf(this.tcpTimeout), java.lang.Integer.valueOf(this.tcpRetries), java.lang.Integer.valueOf(this.tcpRetryDelayMs), java.lang.Integer.valueOf(this.tcpMaxRetryDelayMs), java.lang.Integer.valueOf(this.tcpHeartbeatInternal), java.lang.Integer.valueOf(this.audioDataChannelPingIntervalMs), this.audioIceParams, this.audioIceRecoveryParams, java.lang.Integer.valueOf(this.audioIceBundlePolicy), this.audioDtlsParams, this.audioAecAlg, this.audioAgcAlg, this.audioNsAlg, this.audioGoogAEC3Param, this.audioGoogAEC3NewParam, java.lang.Integer.valueOf(this.audioAec3AppendDelayMs), java.lang.Boolean.valueOf(this.audioAec3LocalDelayCacheEnable), java.lang.Integer.valueOf(this.audioFixedGain), java.lang.Integer.valueOf(this.audioFixedGainCeiling), java.lang.Integer.valueOf(this.audioInitialCaptureMuteMs), java.lang.Boolean.valueOf(this.audioGoogNoiseSuppression), this.audioGoogNoiseSuppressionLevel, java.lang.Boolean.valueOf(this.audioGoogRnnNoiseSuppression), this.audioGoogRnnNoiseSuppressionParams, java.lang.Boolean.valueOf(this.audioGoogHowlingSuppression), this.audioGoogHowlingSuppressionParams, java.lang.Boolean.valueOf(this.audioGoogTransientSuppression), this.audioGoogTransientSuppressionParams, java.lang.Boolean.valueOf(this.audioGoogMicTouchDetector), this.audioGoogMicTouchDetectorParams, java.lang.Boolean.valueOf(this.audioGoogHighpassFilter), java.lang.Boolean.valueOf(this.audioGoogCaptureLowPassFilter), java.lang.Integer.valueOf(this.audioGoogCaptureLowPassFilterHz), java.lang.Boolean.valueOf(this.audioGoogAutoGainControl), java.lang.Boolean.valueOf(this.audioGoogAutoGainControl2), this.audioGoogAutoGainControl2Params, this.audioGoogSpeexDspParams, java.lang.Boolean.valueOf(this.audioGoogCaptureLevelAdjustment), this.audioGoogCaptureLevelAdjustmentParams, java.lang.Integer.valueOf(this.audioOpusSampleRate), java.lang.Integer.valueOf(this.audioOpusOutputSampleRate), java.lang.Integer.valueOf(this.audioOpusComplexity), java.lang.Boolean.valueOf(this.audioOpusExternalVadDtxEnable), java.lang.Integer.valueOf(this.audioBufferDuration), this.audioRemoteSpeakingCountInfo, java.lang.Boolean.valueOf(this.audioSdpCompressEnable), 1, 10, 16000, 111, this.audioOpusSdpParams, this.audioRtpHeaderExtensions, java.lang.Boolean.valueOf(this.audioPcmDumpEnable), this.audioBuiltinVadParams, this.audioSpeakingVadParams, this.audioJitterBufferParams, java.lang.Boolean.valueOf(this.audioDynamicFecEnable), this.audioDynamicFecParams, java.lang.Boolean.valueOf(this.audioUplinkLossSimEnable), this.audioUplinkLossSimParams, this.audioAecmParam, java.lang.Float.valueOf(this.audioPlayoutBufferSizeFactor), java.lang.Boolean.valueOf(this.audioDevicePeriodicStatsEnable), java.lang.Boolean.valueOf(this.audioTrackAttributeCacheEnable), java.lang.Integer.valueOf(this.audioOpenSLESMode), java.lang.Integer.valueOf(this.audioOpenSLESPerformanceMode), java.lang.Integer.valueOf(this.audioRecordSource), java.lang.Integer.valueOf(this.statsSkipMemberThreshold), java.lang.Boolean.valueOf(this.rtpPacketLogEnable), java.lang.Boolean.valueOf(this.threadWatchdogEnable), this.threadWatchdogParams, java.lang.Boolean.valueOf(this.audioEncoderQueueDropEnable), this.audioEncoderQueueDropParams, java.lang.Boolean.valueOf(this.audioHeapTrimEnable), this.audioHeapTrimParams, java.lang.Integer.valueOf(this.audioWebRtcLogSeverity), this.complexConfigOverrides);
    }

    public boolean isAudioAec3LocalDelayCacheEnable() {
        return this.audioAec3LocalDelayCacheEnable;
    }

    public boolean isAudioDevicePeriodicStatsEnable() {
        return this.audioDevicePeriodicStatsEnable;
    }

    public boolean isAudioDynamicFecEnabled() {
        return this.audioDynamicFecEnable;
    }

    public boolean isAudioEncoderQueueDropEnable() {
        return this.audioEncoderQueueDropEnable;
    }

    public boolean isAudioGoogAutoGainControl() {
        return this.audioGoogAutoGainControl;
    }

    public boolean isAudioGoogAutoGainControl2() {
        return this.audioGoogAutoGainControl2;
    }

    public boolean isAudioGoogAutoGainControl2AdaptiveDigitalEnabled() {
        return intAt(splitParams(this.audioGoogAutoGainControl2Params), 0, 1) == 1;
    }

    public boolean isAudioGoogAutoGainControl2InputVolumeControllerEnabled() {
        return intAt(splitParams(this.audioGoogAutoGainControl2Params), 1, 0) == 1;
    }

    public boolean isAudioGoogCaptureLevelAdjustment() {
        return this.audioGoogCaptureLevelAdjustment;
    }

    public boolean isAudioGoogCaptureLevelAdjustmentAnalogMicGainEmulationEnabled() {
        return intAt(splitParams(this.audioGoogCaptureLevelAdjustmentParams), 2, 0) == 1;
    }

    public boolean isAudioGoogCaptureLowPassFilter() {
        return this.audioGoogCaptureLowPassFilter;
    }

    public boolean isAudioGoogHighpassFilter() {
        return this.audioGoogHighpassFilter;
    }

    public boolean isAudioGoogHowlingSuppression() {
        return this.audioGoogHowlingSuppression;
    }

    public boolean isAudioGoogMicTouchDetector() {
        return this.audioGoogMicTouchDetector;
    }

    public boolean isAudioGoogNoiseSuppression() {
        return this.audioGoogNoiseSuppression;
    }

    public boolean isAudioGoogRnnNoiseSuppression() {
        return this.audioGoogRnnNoiseSuppression;
    }

    public boolean isAudioGoogRnnNoiseSuppressionVadGateEnabled() {
        return intAt(splitParams(this.audioGoogRnnNoiseSuppressionParams), 0, 0) == 1;
    }

    public boolean isAudioGoogSpeexDspAecEnabled() {
        return intAt(splitParams(this.audioGoogSpeexDspParams), 0, 0) == 1;
    }

    public boolean isAudioGoogSpeexDspAgcEnabled() {
        return intAt(splitParams(this.audioGoogSpeexDspParams), 2, 0) == 1;
    }

    public boolean isAudioGoogSpeexDspNsEnabled() {
        return intAt(splitParams(this.audioGoogSpeexDspParams), 1, 0) == 1;
    }

    public boolean isAudioGoogTransientSuppression() {
        return this.audioGoogTransientSuppression;
    }

    public boolean isAudioHeapTrimEnable() {
        return this.audioHeapTrimEnable;
    }

    public boolean isAudioJitterBufferFastAccelerate() {
        return intAt(splitParams(this.audioJitterBufferParams), 1, 0) == 1;
    }

    public boolean isAudioOpusExternalVadDtxEnable() {
        return this.audioOpusExternalVadDtxEnable;
    }

    public boolean isAudioPcmDumpEnable() {
        return this.audioPcmDumpEnable;
    }

    public boolean isAudioRtpExtensionAbsSendTimeEnabled() {
        return intAt(splitParams(this.audioRtpHeaderExtensions), 1, 1) == 1;
    }

    public boolean isAudioRtpExtensionAudioLevelEnabled() {
        return intAt(splitParams(this.audioRtpHeaderExtensions), 0, 1) == 1;
    }

    public boolean isAudioRtpExtensionTransportCcEnabled() {
        return intAt(splitParams(this.audioRtpHeaderExtensions), 2, 1) == 1;
    }

    public boolean isAudioSdpCompressEnable() {
        return this.audioSdpCompressEnable;
    }

    public boolean isAudioTrackAttributeCacheEnable() {
        return this.audioTrackAttributeCacheEnable;
    }

    public boolean isAudioUplinkLossSimEnabled() {
        return this.audioUplinkLossSimEnable;
    }

    public boolean isEventReportEnable() {
        return this.eventReportEnable;
    }

    public boolean isReportEnable() {
        return this.reportEnable;
    }

    public boolean isRtpPacketLogEnable() {
        return this.rtpPacketLogEnable;
    }

    public boolean isThreadWatchdogEnable() {
        return this.threadWatchdogEnable;
    }

    public void setAudioFixedGain(int i9) {
        this.audioFixedGain = sanitizeAudioFixedGain(i9);
    }

    public void setAudioFixedGainCeiling(int i9) {
        this.audioFixedGainCeiling = sanitizeAudioFixedGainCeiling(i9);
    }

    public void setAudioInitialCaptureMuteMs(int i9) {
        this.audioInitialCaptureMuteMs = sanitizeAudioInitialCaptureMuteMs(i9);
    }

    public void setAudioPcmDumpEnable(boolean z9) {
        this.audioPcmDumpEnable = z9;
    }

    public java.util.Map<java.lang.String, java.lang.String> toConfigValueMap() {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.reflect.Field field : com.garena.android.vodka.model.VodkaNetConfigs.class.getDeclaredFields()) {
            com.garena.android.vodka.model.ConfigKey configKey = (com.garena.android.vodka.model.ConfigKey) field.getAnnotation(com.garena.android.vodka.model.ConfigKey.class);
            if (configKey != null) {
                field.setAccessible(true);
                try {
                    linkedHashMap.put(configKey.value(), formatConfigValue(field.get(this)));
                } catch (java.lang.IllegalAccessException e9) {
                    O8.a.i(e9, "Failed to read config field '%s'", field.getName());
                }
            }
        }
        return j$.util.DesugarCollections.unmodifiableMap(linkedHashMap);
    }

    public java.lang.String toString() {
        return "VodkaNetConfigs{\n  eventReportAddress='" + this.eventReportAddress + "',\n  eventReportEnable=" + this.eventReportEnable + ",\n  eventReportInternal=" + this.eventReportInternal + ",\n  reportEnable=" + this.reportEnable + ",\n  reportAddress='" + this.reportAddress + "',\n  logName='" + getLogName() + "',\n  logLevel=" + getLogLevel() + ",\n  logMaxFileMb=" + this.logMaxFileMb + ",\n  tcpTimeout=" + this.tcpTimeout + ",\n  tcpRetries=" + this.tcpRetries + ",\n  tcpRetryDelayMs=" + this.tcpRetryDelayMs + ",\n  tcpMaxRetryDelayMs=" + this.tcpMaxRetryDelayMs + ",\n  audioDataChannelPingIntervalMs=" + getAudioDataChannelPingIntervalMs() + ",\n  audioIceParams='" + this.audioIceParams + "',\n  audioIceRecoveryParams='" + this.audioIceRecoveryParams + "',\n  audioIceBundlePolicy=" + getAudioIceBundlePolicyName() + "(" + getAudioIceBundlePolicy() + "),\n  audioDtlsParams='" + this.audioDtlsParams + "',\n  audioIceCandidateNetworkPolicy=" + getAudioIceCandidateNetworkPolicyName() + "(" + getAudioIceCandidateNetworkPolicy() + "),\n  audioIceContinualGatheringPolicy=" + getAudioIceContinualGatheringPolicyName() + "(" + getAudioIceContinualGatheringPolicy() + "),\n  audioAecAlg=" + this.audioAecAlg + ",\n  audioAgcAlg=" + this.audioAgcAlg + ",\n  audioNsAlg=" + this.audioNsAlg + ",\n  audioGoogAEC3Param='" + this.audioGoogAEC3Param + "',\n  audioGoogAEC3NewParam='" + this.audioGoogAEC3NewParam + "',\n  audioAec3AppendDelayMs=" + this.audioAec3AppendDelayMs + ",\n  audioAec3LocalDelayCacheEnable=" + this.audioAec3LocalDelayCacheEnable + ",\n  audioFixedGain=" + this.audioFixedGain + ",\n  audioFixedGainCeiling=" + this.audioFixedGainCeiling + ",\n  audioInitialCaptureMuteMs=" + this.audioInitialCaptureMuteMs + ",\n  audioAecmParam='" + this.audioAecmParam + "',\n  audioGoogNoiseSuppression=" + this.audioGoogNoiseSuppression + ",\n  audioGoogNoiseSuppressionLevel=" + this.audioGoogNoiseSuppressionLevel + ",\n  audioGoogRnnNoiseSuppression=" + this.audioGoogRnnNoiseSuppression + ",\n  audioGoogRnnNoiseSuppressionParams='" + this.audioGoogRnnNoiseSuppressionParams + "',\n  audioGoogHowlingSuppression=" + this.audioGoogHowlingSuppression + ",\n  audioGoogHowlingSuppressionParams='" + this.audioGoogHowlingSuppressionParams + "',\n  audioGoogTransientSuppression=" + this.audioGoogTransientSuppression + ",\n  audioGoogTransientSuppressionParams='" + this.audioGoogTransientSuppressionParams + "',\n  audioGoogMicTouchDetector=" + this.audioGoogMicTouchDetector + ",\n  audioGoogMicTouchDetectorParams='" + this.audioGoogMicTouchDetectorParams + "',\n  audioGoogHighpassFilter=" + this.audioGoogHighpassFilter + ",\n  audioGoogCaptureLowPassFilter=" + this.audioGoogCaptureLowPassFilter + ",\n  audioGoogCaptureLowPassFilterHz=" + this.audioGoogCaptureLowPassFilterHz + ",\n  audioGoogAutoGainControl=" + this.audioGoogAutoGainControl + ",\n  audioGoogAutoGainControl2=" + this.audioGoogAutoGainControl2 + ",\n  audioGoogAutoGainControl2Params='" + this.audioGoogAutoGainControl2Params + "',\n  audioGoogSpeexDspParams='" + this.audioGoogSpeexDspParams + "',\n  audioGoogCaptureLevelAdjustment=" + this.audioGoogCaptureLevelAdjustment + ",\n  audioGoogCaptureLevelAdjustmentParams='" + this.audioGoogCaptureLevelAdjustmentParams + "',\n  audioPtime=" + getAudioPtime() + ",\n  audioPlayloadType=111,\n  audioOpusSampleRate=" + this.audioOpusSampleRate + ",\n  audioOpusOutputSampleRate=" + this.audioOpusOutputSampleRate + ",\n  audioOpusComplexity=" + this.audioOpusComplexity + ",\n  audioOpusExternalVadDtxEnable=" + this.audioOpusExternalVadDtxEnable + ",\n  audioOpusSdpParams='" + this.audioOpusSdpParams + "',\n  audioRtpHeaderExtensions='" + this.audioRtpHeaderExtensions + "',\n  audioRemoteSpeakingCountInfo='" + this.audioRemoteSpeakingCountInfo + "',\n  audioSdpCompressEnable=" + this.audioSdpCompressEnable + ",\n  audioChannelCount=1,\n  audioFrameSizeMS=10,\n  audioBitRate=16000,\n  audioBufferDurationSeconds=" + this.audioBufferDuration + ",\n  audioBuiltinVadParams='" + this.audioBuiltinVadParams + "',\n  audioSpeakingVadParams='" + this.audioSpeakingVadParams + "',\n  audioPcmDumpEnable=" + this.audioPcmDumpEnable + ",\n  audioJitterBufferParams='" + this.audioJitterBufferParams + "',\n  audioDynamicFecEnable=" + this.audioDynamicFecEnable + ",\n  audioDynamicFecParams='" + this.audioDynamicFecParams + "',\n  audioUplinkLossSimEnable=" + this.audioUplinkLossSimEnable + ",\n  audioUplinkLossSimParams='" + this.audioUplinkLossSimParams + "',\n  audioPlayoutBufferSizeFactor=" + this.audioPlayoutBufferSizeFactor + ",\n  audioDevicePeriodicStatsEnable=" + this.audioDevicePeriodicStatsEnable + ",\n  audioTrackAttributeCacheEnable=" + this.audioTrackAttributeCacheEnable + ",\n  audioOpenSLESMode=" + this.audioOpenSLESMode + ",\n  audioOpenSLESPerformanceMode=" + formatAudioOpenSLESPerformanceMode(this.audioOpenSLESPerformanceMode) + ",\n  audioRecordSource=" + formatAudioRecordSource(this.audioRecordSource) + ",\n  statsSkipMemberThreshold=" + this.statsSkipMemberThreshold + ",\n  rtpPacketLogEnable=" + this.rtpPacketLogEnable + ",\n  threadWatchdogEnable=" + this.threadWatchdogEnable + ",\n  threadWatchdogParams='" + this.threadWatchdogParams + "',\n  audioEncoderQueueDropEnable=" + this.audioEncoderQueueDropEnable + ",\n  audioEncoderQueueDropParams='" + this.audioEncoderQueueDropParams + "',\n  audioHeapTrimEnable=" + this.audioHeapTrimEnable + ",\n  audioHeapTrimParams='" + this.audioHeapTrimParams + "',\n  audioWebRtcLogSeverity=" + formatWebRtcLogSeverity(this.audioWebRtcLogSeverity) + ",\n  complexConfigOverrides=" + this.complexConfigOverrides + "\n}";
    }

    public void updateData(protohttp.Http.CSMajorLoginResp cSMajorLoginResp) {
        if (cSMajorLoginResp == null || cSMajorLoginResp.getValuesCount() == 0) {
            O8.a.h("MajorLoginResp is null or has no config values, reset to default net configs", new java.lang.Object[0]);
            resetToDefaults();
            sanitizeRuntimeOverrides();
            normalizeAudioConfigDependencies();
            return;
        }
        resetToDefaults();
        java.util.HashMap hashMap = new java.util.HashMap();
        for (protocommon.Common.SDK.Value value : cSMajorLoginResp.getValuesList()) {
            hashMap.put(value.getName(), value);
        }
        collectComplexConfigOverrides(hashMap);
        applyConfigMap(hashMap);
        sanitizeRuntimeOverrides();
        normalizeAudioConfigDependencies();
        if (isDebugLogEnabled()) {
            O8.a.a("Net configs refreshed: %s", P2.f.q(toString()));
        }
    }

    private static int intInRangeAt(java.lang.String[] strArr, int i9, int i10, int i11, int i12, boolean z9) {
        int intAt = intAt(strArr, i9, i10);
        return (!(z9 && intAt == -1) && (intAt < i11 || intAt > i12)) ? i10 : intAt;
    }
}
