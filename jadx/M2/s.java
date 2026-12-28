package M2;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import com.garena.android.vodka.diagnostics.VodkaNativeDiagnostics;
import com.garena.android.vodka.model.VodkaAEC3Config;
import com.garena.android.vodka.model.VodkaNetConfigs;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.webrtc.MediaConstraints;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.audio.JavaAudioDeviceModule;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class s {

    /* renamed from: a, reason: collision with root package name */
    private final VodkaNetConfigs f1407a;

    /* renamed from: b, reason: collision with root package name */
    private final VodkaNetConfigs.AudioAecAlg f1408b;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1412f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1413g;

    /* renamed from: i, reason: collision with root package name */
    private Integer f1415i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1416j;

    /* renamed from: v, reason: collision with root package name */
    private Boolean f1428v;

    /* renamed from: c, reason: collision with root package name */
    private VodkaNetConfigs.AudioAecAlg f1409c = VodkaNetConfigs.AudioAecAlg.AEC3;

    /* renamed from: d, reason: collision with root package name */
    private VodkaNetConfigs.AudioNsAlg f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC;

    /* renamed from: e, reason: collision with root package name */
    private VodkaNetConfigs.AudioAgcAlg f1411e = VodkaNetConfigs.AudioAgcAlg.AGC2;

    /* renamed from: h, reason: collision with root package name */
    private String f1414h = "";

    /* renamed from: k, reason: collision with root package name */
    private boolean f1417k = true;

    /* renamed from: l, reason: collision with root package name */
    private boolean f1418l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1419m = true;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1420n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1421o = true;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1422p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1423q = true;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1424r = false;

    /* renamed from: s, reason: collision with root package name */
    private int f1425s = 9;

    /* renamed from: t, reason: collision with root package name */
    private int f1426t = 0;

    /* renamed from: u, reason: collision with root package name */
    private String f1427u = "not configured";

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1429a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f1430b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f1431c;

        static {
            int[] iArr = new int[VodkaNetConfigs.AudioAecAlg.values().length];
            f1431c = iArr;
            try {
                iArr[VodkaNetConfigs.AudioAecAlg.AEC3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1431c[VodkaNetConfigs.AudioAecAlg.AEC3_NEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1431c[VodkaNetConfigs.AudioAecAlg.AECM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1431c[VodkaNetConfigs.AudioAecAlg.SPEEXDSP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1431c[VodkaNetConfigs.AudioAecAlg.HARDWARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1431c[VodkaNetConfigs.AudioAecAlg.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[VodkaNetConfigs.AudioAgcAlg.values().length];
            f1430b = iArr2;
            try {
                iArr2[VodkaNetConfigs.AudioAgcAlg.AGC1.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1430b[VodkaNetConfigs.AudioAgcAlg.AGC2.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1430b[VodkaNetConfigs.AudioAgcAlg.SPEEXDSP.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1430b[VodkaNetConfigs.AudioAgcAlg.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr3 = new int[VodkaNetConfigs.AudioNsAlg.values().length];
            f1429a = iArr3;
            try {
                iArr3[VodkaNetConfigs.AudioNsAlg.HARDWARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1429a[VodkaNetConfigs.AudioNsAlg.WEBRTC.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f1429a[VodkaNetConfigs.AudioNsAlg.RNNOISE.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f1429a[VodkaNetConfigs.AudioNsAlg.WEBRTC_RNNOISE.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f1429a[VodkaNetConfigs.AudioNsAlg.SPEEXDSP.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f1429a[VodkaNetConfigs.AudioNsAlg.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public s(VodkaNetConfigs vodkaNetConfigs, VodkaNetConfigs.AudioAecAlg audioAecAlg) {
        this.f1407a = vodkaNetConfigs;
        this.f1408b = audioAecAlg;
    }

    private static MediaConstraints.KeyValuePair A(String str, int i5) {
        return new MediaConstraints.KeyValuePair(str, String.valueOf(i5));
    }

    private static MediaConstraints.KeyValuePair B(String str, String str2) {
        return new MediaConstraints.KeyValuePair(str, str2);
    }

    private static MediaConstraints.KeyValuePair C(String str, boolean z5) {
        return new MediaConstraints.KeyValuePair(str, String.valueOf(z5));
    }

    private String D() {
        return z(Float.valueOf(this.f1407a.getAudioGoogMicTouchDetectorDuckGain()), Integer.valueOf(this.f1407a.getAudioGoogMicTouchDetectorHoldMs()), Integer.valueOf(this.f1407a.getAudioGoogMicTouchDetectorReleaseMs()), Float.valueOf(this.f1407a.getAudioGoogMicTouchDetectorRmsThreshold()), Float.valueOf(this.f1407a.getAudioGoogMicTouchDetectorZcrThreshold()), Float.valueOf(this.f1407a.getAudioGoogMicTouchDetectorHfRatioThreshold()), Float.valueOf(this.f1407a.getAudioGoogMicTouchDetectorDuckCutoffHz()), Integer.valueOf(this.f1407a.getAudioGoogMicTouchDetectorSustainMs()), Float.valueOf(this.f1407a.getAudioGoogMicTouchDetectorPeriodicityThreshold()));
    }

    private static Map E(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && !str.isEmpty()) {
            for (String str2 : str.split("#")) {
                int indexOf = str2.indexOf(61);
                if (indexOf > 0) {
                    linkedHashMap.put(str2.substring(0, indexOf).trim(), str2.substring(indexOf + 1).trim());
                }
            }
        }
        return linkedHashMap;
    }

    private boolean F() {
        try {
            return PeerConnectionFactory.isAecmSupported();
        } catch (RuntimeException | UnsatisfiedLinkError e5) {
            O8.a.f("WebRTCAlgs").p(e5, "Failed to query AECM native support", new Object[0]);
            return false;
        }
    }

    private boolean G() {
        try {
            return PeerConnectionFactory.isMicTouchDetectorSupported();
        } catch (RuntimeException | UnsatisfiedLinkError e5) {
            O8.a.f("WebRTCAlgs").p(e5, "Failed to query Mic Touch Detector native support", new Object[0]);
            return false;
        }
    }

    private boolean H() {
        try {
            return PeerConnectionFactory.isRnnNoiseSuppressionSupported();
        } catch (RuntimeException | UnsatisfiedLinkError e5) {
            O8.a.f("WebRTCAlgs").p(e5, "Failed to query RNNoise native support", new Object[0]);
            return false;
        }
    }

    private boolean I() {
        try {
            return PeerConnectionFactory.isSpeexDspSupported();
        } catch (RuntimeException | UnsatisfiedLinkError e5) {
            O8.a.f("WebRTCAlgs").p(e5, "Failed to query SpeexDSP native support", new Object[0]);
            return false;
        }
    }

    private void J() {
        Integer num;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.f1409c == VodkaNetConfigs.AudioAecAlg.AEC3_NEW ? this.f1407a.getAudioGoogAEC3NewParams() : this.f1407a.getAudioGoogAEC3Params());
        if (this.f1407a.isAudioAec3LocalDelayCacheEnable() && (num = this.f1415i) != null) {
            linkedHashMap.put("delay.default_delay", String.valueOf(num));
        }
        this.f1414h = k(linkedHashMap);
    }

    private void K(JavaAudioDeviceModule.Builder builder) {
        this.f1412f = false;
        this.f1414h = "";
        this.f1418l = false;
        this.f1417k = F();
        this.f1421o = I();
        boolean isAvailable = AcousticEchoCanceler.isAvailable();
        O8.a.f("WebRTCAlgs").o("Platform AcousticEchoCanceler available=%s, requestedAEC=%s", new Object[]{Boolean.valueOf(isAvailable), this.f1408b});
        VodkaNetConfigs.AudioAecAlg audioAecAlg = this.f1408b;
        this.f1409c = audioAecAlg;
        if (audioAecAlg == VodkaNetConfigs.AudioAecAlg.NONE) {
            builder.setUseHardwareAcousticEchoCanceler(false);
            O8.a.f("WebRTCAlgs").o("AEC mode: NONE (all hardware/software AEC disabled)", new Object[0]);
            return;
        }
        VodkaNetConfigs.AudioAecAlg audioAecAlg2 = VodkaNetConfigs.AudioAecAlg.HARDWARE;
        if (audioAecAlg == audioAecAlg2) {
            if (!isAvailable) {
                d(builder, VodkaNetConfigs.AudioAecAlg.AEC3, "AEC mode: Hardware forced but unavailable, fallback to WebRTC AEC3");
                return;
            }
            this.f1409c = audioAecAlg2;
            builder.setUseHardwareAcousticEchoCanceler(true);
            this.f1412f = true;
            O8.a.f("WebRTCAlgs").o("AEC mode: Hardware AEC (forced)", new Object[0]);
            return;
        }
        VodkaNetConfigs.AudioAecAlg audioAecAlg3 = VodkaNetConfigs.AudioAecAlg.AEC3;
        if (audioAecAlg == audioAecAlg3) {
            d(builder, audioAecAlg3, "AEC mode: WebRTC AEC3 (forced)");
            return;
        }
        VodkaNetConfigs.AudioAecAlg audioAecAlg4 = VodkaNetConfigs.AudioAecAlg.AEC3_NEW;
        if (audioAecAlg == audioAecAlg4) {
            d(builder, audioAecAlg4, "AEC mode: WebRTC AEC3_NEW (forced, low-end recommended params)");
            return;
        }
        VodkaNetConfigs.AudioAecAlg audioAecAlg5 = VodkaNetConfigs.AudioAecAlg.AECM;
        if (audioAecAlg == audioAecAlg5) {
            if (this.f1417k) {
                d(builder, audioAecAlg5, "AEC mode: AECM (forced)");
                return;
            } else {
                this.f1418l = true;
                d(builder, audioAecAlg3, "AEC mode: AECM requested but not supported by current native build; fallback to WebRTC AEC3");
                return;
            }
        }
        VodkaNetConfigs.AudioAecAlg audioAecAlg6 = VodkaNetConfigs.AudioAecAlg.SPEEXDSP;
        if (audioAecAlg != audioAecAlg6) {
            d(builder, audioAecAlg3, "AEC mode: invalid config, fallback to WebRTC AEC3");
            return;
        }
        if (!this.f1421o) {
            this.f1422p = true;
            d(builder, audioAecAlg3, "AEC mode: SpeexDSP requested but not supported by current native build; fallback to WebRTC AEC3");
        } else {
            this.f1409c = audioAecAlg6;
            builder.setUseHardwareAcousticEchoCanceler(false);
            O8.a.f("WebRTCAlgs").o("AEC mode: SpeexDSP AEC (forced)", new Object[0]);
        }
    }

    private void L() {
        int i5 = a.f1430b[this.f1407a.getAudioAgcAlg().ordinal()];
        if (i5 == 1) {
            this.f1411e = VodkaNetConfigs.AudioAgcAlg.AGC1;
            O8.a.f("WebRTCAlgs").o("AGC mode: AGC v1", new Object[0]);
            return;
        }
        if (i5 == 2) {
            this.f1411e = VodkaNetConfigs.AudioAgcAlg.AGC2;
            O8.a.f("WebRTCAlgs").o("AGC mode: AGC2", new Object[0]);
            return;
        }
        if (i5 != 3) {
            if (i5 != 4) {
                this.f1411e = VodkaNetConfigs.AudioAgcAlg.AGC2;
                O8.a.f("WebRTCAlgs").o("AGC mode: invalid config, fallback to AGC2", new Object[0]);
                return;
            } else {
                this.f1411e = VodkaNetConfigs.AudioAgcAlg.NONE;
                O8.a.f("WebRTCAlgs").o("AGC mode: NONE (disabled)", new Object[0]);
                return;
            }
        }
        if (this.f1421o) {
            this.f1411e = VodkaNetConfigs.AudioAgcAlg.SPEEXDSP;
            O8.a.f("WebRTCAlgs").o("AGC mode: SpeexDSP AGC", new Object[0]);
        } else {
            this.f1411e = VodkaNetConfigs.AudioAgcAlg.AGC2;
            this.f1422p = true;
            O8.a.f("WebRTCAlgs").o("AGC mode: SpeexDSP requested but not supported by current native build; fallback to AGC2", new Object[0]);
        }
    }

    private void M() {
        this.f1424r = false;
        this.f1423q = G();
        if (!this.f1407a.isAudioGoogMicTouchDetector() || this.f1423q) {
            return;
        }
        this.f1424r = true;
        O8.a.f("WebRTCAlgs").o("Mic Touch Detector requested but not supported by current native build; disabled", new Object[0]);
    }

    private void N(JavaAudioDeviceModule.Builder builder) {
        this.f1413g = false;
        this.f1420n = false;
        this.f1419m = H();
        this.f1421o = I();
        switch (a.f1429a[this.f1407a.getAudioNsAlg().ordinal()]) {
            case 1:
                if (!NoiseSuppressor.isAvailable()) {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC;
                    builder.setUseHardwareNoiseSuppressor(false);
                    O8.a.f("WebRTCAlgs").o("NS mode: Hardware forced but unavailable, fallback to WebRTC NS", new Object[0]);
                    break;
                } else {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.HARDWARE;
                    builder.setUseHardwareNoiseSuppressor(true);
                    this.f1413g = true;
                    O8.a.f("WebRTCAlgs").o("NS mode: Hardware NS (forced)", new Object[0]);
                    break;
                }
            case 2:
                this.f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC;
                builder.setUseHardwareNoiseSuppressor(false);
                O8.a.f("WebRTCAlgs").o("NS mode: WebRTC Wiener NS", new Object[0]);
                break;
            case 3:
                builder.setUseHardwareNoiseSuppressor(false);
                if (!this.f1419m) {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC;
                    this.f1420n = true;
                    O8.a.f("WebRTCAlgs").o("NS mode: RNNoise requested but not supported by current native build; fallback to WebRTC NS", new Object[0]);
                    break;
                } else {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.RNNOISE;
                    O8.a.f("WebRTCAlgs").o("NS mode: RNNoise", new Object[0]);
                    break;
                }
            case 4:
                builder.setUseHardwareNoiseSuppressor(false);
                if (!this.f1419m) {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC;
                    this.f1420n = true;
                    O8.a.f("WebRTCAlgs").o("NS mode: WebRTC NS + RNNoise requested but RNNoise is not supported by current native build; fallback to WebRTC NS", new Object[0]);
                    break;
                } else {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC_RNNOISE;
                    O8.a.f("WebRTCAlgs").o("NS mode: WebRTC Wiener NS + RNNoise", new Object[0]);
                    break;
                }
            case 5:
                builder.setUseHardwareNoiseSuppressor(false);
                if (!this.f1421o) {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC;
                    this.f1422p = true;
                    O8.a.f("WebRTCAlgs").o("NS mode: SpeexDSP requested but not supported by current native build; fallback to WebRTC NS", new Object[0]);
                    break;
                } else {
                    this.f1410d = VodkaNetConfigs.AudioNsAlg.SPEEXDSP;
                    O8.a.f("WebRTCAlgs").o("NS mode: SpeexDSP NS", new Object[0]);
                    break;
                }
            case 6:
                this.f1410d = VodkaNetConfigs.AudioNsAlg.NONE;
                builder.setUseHardwareNoiseSuppressor(false);
                O8.a.f("WebRTCAlgs").o("NS mode: NONE (disabled)", new Object[0]);
                break;
            default:
                this.f1410d = VodkaNetConfigs.AudioNsAlg.WEBRTC;
                builder.setUseHardwareNoiseSuppressor(false);
                O8.a.f("WebRTCAlgs").o("NS mode: invalid config, fallback to WebRTC NS", new Object[0]);
                break;
        }
    }

    private String O() {
        return z(f(this.f1407a.isAudioGoogRnnNoiseSuppressionVadGateEnabled()), Float.valueOf(this.f1407a.getAudioGoogRnnNoiseSuppressionVadThreshold()), Float.valueOf(this.f1407a.getAudioGoogRnnNoiseSuppressionAttenuationGain()), Integer.valueOf(this.f1407a.getAudioGoogRnnNoiseSuppressionGraceMs()));
    }

    private String S() {
        return z(Float.valueOf(this.f1407a.getAudioGoogTransientSuppressionAttenuationGain()), Float.valueOf(this.f1407a.getAudioGoogTransientSuppressionSpikeRatio()), Integer.valueOf(this.f1407a.getAudioGoogTransientSuppressionHoldFrames()));
    }

    private String a() {
        return z(Integer.valueOf(this.f1407a.getAudioAecmEchoMode()), Integer.valueOf(this.f1407a.getAudioAecmDelayBlocks()));
    }

    private void b(StringBuilder sb) {
        String str = this.f1414h;
        if (str == null || str.isEmpty()) {
            return;
        }
        Map E5 = E(VodkaAEC3Config.WEBRTC_DEFAULT_AUDIO_AEC3_PARAM);
        boolean z5 = false;
        for (Map.Entry entry : E(this.f1414h).entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String r5 = E5.containsKey(str2) ? (String) E5.get(str2) : r(str2);
            if (!str3.equals(r5)) {
                if (!z5) {
                    sb.append("      aec3_param overrides vs default:\n");
                    z5 = true;
                }
                String q5 = q(str2);
                sb.append("        ");
                sb.append(str2);
                sb.append(" = ");
                sb.append(str3);
                sb.append("  (default=");
                if (r5 == null) {
                    r5 = "?";
                }
                sb.append(r5);
                if (q5 != null) {
                    sb.append(", ");
                    sb.append(q5);
                }
                sb.append(")\n");
            }
        }
    }

    private void c(StringBuilder sb) {
        sb.append("        vad_gate=");
        sb.append(this.f1407a.isAudioGoogRnnNoiseSuppressionVadGateEnabled() ? "ON" : "OFF");
        sb.append("  vad_threshold=");
        sb.append(this.f1407a.getAudioGoogRnnNoiseSuppressionVadThreshold());
        sb.append("  attenuation_gain=");
        sb.append(this.f1407a.getAudioGoogRnnNoiseSuppressionAttenuationGain());
        sb.append("  grace_ms=");
        sb.append(this.f1407a.getAudioGoogRnnNoiseSuppressionGraceMs());
        sb.append("\n");
    }

    private void d(JavaAudioDeviceModule.Builder builder, VodkaNetConfigs.AudioAecAlg audioAecAlg, String str) {
        this.f1409c = audioAecAlg;
        J();
        builder.setUseHardwareAcousticEchoCanceler(false);
        O8.a.f("WebRTCAlgs").o("%s", new Object[]{str});
    }

    private String e() {
        return z(f(this.f1407a.isAudioGoogAutoGainControl2AdaptiveDigitalEnabled()), f(this.f1407a.isAudioGoogAutoGainControl2InputVolumeControllerEnabled()), Float.valueOf(this.f1407a.getAudioGoogAutoGainControl2HeadroomDb()), Float.valueOf(this.f1407a.getAudioGoogAutoGainControl2MaxGainDb()), Float.valueOf(this.f1407a.getAudioGoogAutoGainControl2InitialGainDb()), Float.valueOf(this.f1407a.getAudioGoogAutoGainControl2MaxGainChangeDbPerSec()), Float.valueOf(this.f1407a.getAudioGoogAutoGainControl2MaxOutputNoiseLevelDbfs()));
    }

    private static String f(boolean z5) {
        return z5 ? "1" : "0";
    }

    private String h() {
        return z(f(y() || (this.f1409c != VodkaNetConfigs.AudioAecAlg.NONE && this.f1407a.isAudioGoogSpeexDspAecEnabled())), f(this.f1410d == VodkaNetConfigs.AudioNsAlg.SPEEXDSP || this.f1407a.isAudioGoogSpeexDspNsEnabled()), f(this.f1411e == VodkaNetConfigs.AudioAgcAlg.SPEEXDSP || this.f1407a.isAudioGoogSpeexDspAgcEnabled()), Integer.valueOf(this.f1407a.getAudioGoogSpeexDspNsSuppressDb()), Float.valueOf(this.f1407a.getAudioGoogSpeexDspAgcLevel()), Integer.valueOf(this.f1407a.getAudioGoogSpeexDspAgcMaxGainDb()), Integer.valueOf(this.f1407a.getAudioGoogSpeexDspEchoFilterMs()));
    }

    private String i() {
        return z(Float.valueOf(this.f1407a.getAudioGoogCaptureLevelAdjustmentPreGainFactor()), Float.valueOf(this.f1407a.getAudioGoogCaptureLevelAdjustmentPostGainFactor()), f(this.f1407a.isAudioGoogCaptureLevelAdjustmentAnalogMicGainEmulationEnabled()), Integer.valueOf(this.f1407a.getAudioGoogCaptureLevelAdjustmentAnalogMicGainEmulationInitialLevel()));
    }

    private static String k(Map map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append('#');
            }
            sb.append((String) entry.getKey());
            sb.append('=');
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    private static String l(Integer num) {
        return num == null ? "default" : String.valueOf(num);
    }

    private static String q(String str) {
        str.getClass();
        switch (str) {
            case "delay.detect_pre_echo":
                return "detect pre-echo (echo path early leakage)";
            case "delay.fixed_capture_delay_samples":
                return "fixed capture-side delay (sample), >0 artificially delays capture";
            case "suppressor.normal_tuning.mask_hf.enr_suppress":
                return "high-freq ENR suppression threshold, suppress when exceeded";
            case "delay.use_external_delay_estimator":
                return "external delay estimator, skips MatchedFilter to save ~18% CPU";
            case "delay.default_delay":
                return "initial delay guess (block)";
            case "delay.delay_headroom_samples":
                return "delay headroom (sample)";
            case "suppressor.normal_tuning.mask_lf.enr_suppress":
                return "low-freq ENR suppression threshold, suppress when exceeded";
            case "ep_strength.default_len":
                return "echo path length estimate";
            case "suppressor.normal_tuning.mask_hf.enr_transparent":
                return "high-freq ENR transparent threshold, no suppression below this";
            case "suppressor.normal_tuning.mask_lf.enr_transparent":
                return "low-freq ENR transparent threshold, no suppression below this";
            case "filter.coarse.length_blocks":
                return "coarse filter length (block)";
            case "ep_strength.default_gain":
                return "echo path gain, smaller = assumes stronger echo, more aggressive suppression";
            case "delay.num_filters":
                return "number of delay candidate filters, larger = wider search but higher CPU";
            case "delay.down_sampling_factor":
                return "delay estimation down-sampling factor";
            case "filter.refined.length_blocks":
                return "refined filter length (block), each block = 4ms";
            case "delay.delay_estimate_smoothing":
                return "delay estimate smoothing coefficient";
            case "filter.coarse.rate":
                return "coarse filter update rate";
            case "delay.delay_candidate_detection_threshold":
                return "delay detection threshold, lower = more sensitive";
            default:
                return null;
        }
    }

    private static String r(String str) {
        str.getClass();
        switch (str) {
        }
        return "0.1";
    }

    private String s() {
        return z(Float.valueOf(this.f1407a.getAudioGoogHowlingShiftHz()), Float.valueOf(this.f1407a.getAudioGoogHowlingThreshold()), Float.valueOf(this.f1407a.getAudioGoogHowlingDampingGain()), Integer.valueOf(this.f1407a.getAudioGoogHowlingFramesTrigger()), Integer.valueOf(this.f1407a.getAudioGoogHowlingDampingFrames()), Float.valueOf(this.f1407a.getAudioGoogHowlingMakeupGain()), Float.valueOf(this.f1407a.getAudioGoogHowlingCutoffHz()));
    }

    private boolean t() {
        return this.f1409c == VodkaNetConfigs.AudioAecAlg.AECM;
    }

    private boolean w() {
        return this.f1407a.isAudioGoogMicTouchDetector() && this.f1423q;
    }

    private boolean y() {
        return this.f1409c == VodkaNetConfigs.AudioAecAlg.SPEEXDSP;
    }

    private static String z(Object... objArr) {
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (sb.length() > 0) {
                sb.append('#');
            }
            sb.append(obj);
        }
        return sb.toString();
    }

    public void P(Integer num) {
        if (num != null && (num.intValue() < 0 || num.intValue() > 500)) {
            num = null;
        }
        this.f1415i = num;
        VodkaNetConfigs.AudioAecAlg audioAecAlg = this.f1409c;
        if (audioAecAlg == VodkaNetConfigs.AudioAecAlg.AEC3 || audioAecAlg == VodkaNetConfigs.AudioAecAlg.AEC3_NEW) {
            J();
        }
    }

    public void Q(int i5, int i6, String str) {
        this.f1425s = i5;
        this.f1426t = i6;
        if (str == null) {
            str = "";
        }
        this.f1427u = str;
    }

    public void R(boolean z5) {
        this.f1428v = Boolean.valueOf(z5);
    }

    public MediaConstraints g(C0274i c0274i) {
        MediaConstraints mediaConstraints = new MediaConstraints();
        mediaConstraints.mandatory.add(C("googEchoCancellation", x()));
        mediaConstraints.mandatory.add(C("googEchoCancellationMobile", t()));
        mediaConstraints.mandatory.add(B("googEchoCancellationMobileParam", a()));
        mediaConstraints.mandatory.add(B("googEchoCancellationParam", x() ? this.f1414h : ""));
        mediaConstraints.mandatory.add(A("googAec3AppendDelayMs", x() ? this.f1407a.getAudioAec3AppendDelayMs() : 0));
        mediaConstraints.mandatory.add(C("googEchoCancellationNearendDebugEvent", false));
        mediaConstraints.mandatory.add(C("googHowlingSuppression", this.f1407a.isAudioGoogHowlingSuppression()));
        mediaConstraints.mandatory.add(B("googHowlingSuppressionParams", s()));
        List list = mediaConstraints.mandatory;
        VodkaNetConfigs.AudioNsAlg audioNsAlg = this.f1410d;
        list.add(C("googNoiseSuppression", audioNsAlg == VodkaNetConfigs.AudioNsAlg.WEBRTC || audioNsAlg == VodkaNetConfigs.AudioNsAlg.WEBRTC_RNNOISE));
        mediaConstraints.mandatory.add(A("googNoiseSuppressionLevel", this.f1407a.getAudioGoogNoiseSuppressionLevel().getValue()));
        List list2 = mediaConstraints.mandatory;
        VodkaNetConfigs.AudioNsAlg audioNsAlg2 = this.f1410d;
        list2.add(C("googRnnNoiseSuppression", audioNsAlg2 == VodkaNetConfigs.AudioNsAlg.RNNOISE || audioNsAlg2 == VodkaNetConfigs.AudioNsAlg.WEBRTC_RNNOISE));
        mediaConstraints.mandatory.add(B("googRnnNoiseSuppressionParams", O()));
        mediaConstraints.mandatory.add(C("googTransientSuppression", this.f1407a.isAudioGoogTransientSuppression()));
        mediaConstraints.mandatory.add(B("googTransientSuppressionParams", S()));
        mediaConstraints.mandatory.add(C("googMicTouchDetector", w()));
        mediaConstraints.mandatory.add(B("googMicTouchDetectorParams", D()));
        mediaConstraints.mandatory.add(C("googHighpassFilter", this.f1407a.isAudioGoogHighpassFilter()));
        mediaConstraints.mandatory.add(C("googCaptureLowPassFilter", this.f1407a.isAudioGoogCaptureLowPassFilter()));
        mediaConstraints.mandatory.add(A("googCaptureLowPassFilterHz", this.f1407a.getAudioGoogCaptureLowPassFilterHz()));
        mediaConstraints.mandatory.add(C("googAutoGainControl", this.f1411e == VodkaNetConfigs.AudioAgcAlg.AGC1));
        mediaConstraints.mandatory.add(C("googAutoGainControlVadDebugEvent", false));
        mediaConstraints.mandatory.add(C("googAutoGainControl2", this.f1411e == VodkaNetConfigs.AudioAgcAlg.AGC2));
        mediaConstraints.mandatory.add(C("googAutoGainControl2VadDebugEvent", false));
        mediaConstraints.mandatory.add(B("googAutoGainControl2Params", e()));
        mediaConstraints.mandatory.add(C("googCaptureLevelAdjustment", this.f1407a.isAudioGoogCaptureLevelAdjustment()));
        mediaConstraints.mandatory.add(B("googCaptureLevelAdjustmentParams", i()));
        mediaConstraints.mandatory.add(B("googSpeexDspParams", h()));
        mediaConstraints.mandatory.add(A("googFixedGain", this.f1407a.getAudioFixedGain()));
        mediaConstraints.mandatory.add(A("googFixedGainCeiling", this.f1407a.getAudioFixedGainCeiling()));
        mediaConstraints.mandatory.add(C("googOpusExternalVadDtx", this.f1407a.isAudioOpusExternalVadDtxEnable()));
        mediaConstraints.mandatory.add(C("googEncoderQueueDrop", this.f1407a.isAudioEncoderQueueDropEnable()));
        mediaConstraints.mandatory.add(A("googEncoderQueueDropMaxLatencyMs", this.f1407a.getAudioEncoderQueueDropMaxLatencyMs()));
        if (c0274i != null) {
            c0274i.c(mediaConstraints);
        }
        return mediaConstraints;
    }

    public void j(JavaAudioDeviceModule.Builder builder) {
        K(builder);
        N(builder);
        L();
        M();
        this.f1416j = false;
        if (x()) {
            String str = this.f1414h;
            this.f1416j = "true".equals(E((str == null || str.isEmpty()) ? VodkaAEC3Config.WEBRTC_DEFAULT_AUDIO_AEC3_PARAM : this.f1414h).get("delay.use_external_delay_estimator"));
        }
        builder.setDelayEstimationEnabled(this.f1416j);
        O8.a.f("WebRTCAlgs").o("Java delay estimation %s (aec=%s)", new Object[]{this.f1416j ? "ENABLED" : "DISABLED", this.f1409c});
        O8.a.f("WebRTCAlgs").o("Resolved: configuredAEC=%s, effectiveAEC=%s, NS=%s, AGC=%s, micTouch=%s", new Object[]{this.f1408b, this.f1409c, this.f1410d, this.f1411e, Boolean.valueOf(w())});
    }

    public VodkaNetConfigs.AudioAgcAlg m() {
        return this.f1411e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public String n() {
        int i5;
        String str;
        int i6;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append("========== Audio Processing Pipeline ==========\n");
        sb.append("  Enabled modules (capture path order):\n\n");
        int audioInitialCaptureMuteMs = this.f1407a.getAudioInitialCaptureMuteMs();
        if (audioInitialCaptureMuteMs > 0) {
            sb.append("  [");
            sb.append(1);
            sb.append("] Initial Capture Mute\n");
            sb.append("      Position: at WebRtcAudioRecord capture loop, before APM / native pipeline\n");
            sb.append("      Purpose: mask VOICE_COMMUNICATION mic-on pop (HAL AGC/AEC/NS not yet converged)\n");
            sb.append("      AUDIO_INITIAL_CAPTURE_MUTE_MS=");
            sb.append(audioInitialCaptureMuteMs);
            sb.append("ms  (~");
            sb.append(audioInitialCaptureMuteMs / 10);
            sb.append(" frames @ 10ms/frame)\n\n");
            i5 = 1;
        } else {
            i5 = 0;
        }
        if (this.f1407a.isAudioGoogHighpassFilter()) {
            sb.append("  [");
            i5++;
            sb.append(i5);
            sb.append("] HPF (High-Pass Filter)\n\n");
        }
        if (this.f1407a.isAudioGoogMicTouchDetector()) {
            sb.append("  [");
            i5++;
            sb.append(i5);
            sb.append("] Mic Touch Detector\n");
            if (this.f1424r) {
                sb.append("      Status: requested=ON, native_supported=OFF, effective=OFF\n");
            } else {
                sb.append("      Status: requested=ON, native_supported=");
                sb.append(this.f1423q ? "ON" : "OFF");
                sb.append(", effective=");
                sb.append(w() ? "ON" : "OFF");
                sb.append("\n");
            }
            sb.append("        duck_gain=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorDuckGain());
            sb.append("  hold_ms=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorHoldMs());
            sb.append("  release_ms=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorReleaseMs());
            sb.append("\n");
            sb.append("        rms_threshold=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorRmsThreshold());
            sb.append("  zcr_threshold=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorZcrThreshold());
            sb.append("  hf_ratio_threshold=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorHfRatioThreshold());
            sb.append("  duck_cutoff_hz=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorDuckCutoffHz());
            sb.append("\n");
            sb.append("        sustain_ms=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorSustainMs());
            sb.append("  periodicity_threshold=");
            sb.append(this.f1407a.getAudioGoogMicTouchDetectorPeriodicityThreshold());
            sb.append("\n");
            sb.append("\n");
        }
        switch (a.f1431c[this.f1409c.ordinal()]) {
            case 1:
            case 2:
                str = "OFF";
                if (this.f1409c == VodkaNetConfigs.AudioAecAlg.AEC3_NEW) {
                    sb.append("  [");
                    i5++;
                    sb.append(i5);
                    sb.append("] AEC3-NEW (Echo Cancellation, low-end recommended)\n");
                } else {
                    sb.append("  [");
                    i5++;
                    sb.append(i5);
                    sb.append("] AEC3 (Echo Cancellation)\n");
                }
                sb.append("      Mobile mode: false\n");
                sb.append("      delayEstimationEnabled: ");
                sb.append(this.f1416j);
                sb.append("\n");
                if (this.f1418l) {
                    sb.append("      Status: requested=AECM, native_supported=OFF, effective_fallback=AEC3\n");
                }
                b(sb);
                sb.append("      streamDelayMs: ADM dynamic + ");
                sb.append(this.f1407a.getAudioAec3AppendDelayMs());
                sb.append("ms\n");
                sb.append("      localDelayCache: ");
                sb.append(this.f1407a.isAudioAec3LocalDelayCacheEnable() ? "ENABLED" : "DISABLED");
                sb.append("\n");
                if (this.f1407a.isAudioAec3LocalDelayCacheEnable() && this.f1415i != null) {
                    sb.append("      delay.default_delay (cached): ");
                    sb.append(this.f1415i);
                    sb.append(" blocks\n");
                }
                sb.append("      googEchoCancellationNearendDebugEvent: false\n");
                sb.append("\n");
                break;
            case 3:
                sb.append("  [");
                int i7 = i5 + 1;
                sb.append(i7);
                sb.append("] AECM (Echo Cancellation Mobile)\n");
                sb.append("      AECM enabled: true\n");
                sb.append("      Status: requested=ON, native_supported=ON\n");
                sb.append("      Pipeline: AECM → NS (echo cancellation first, then noise suppression)\n");
                String[] strArr = {"Mild", "Medium", "Moderate", "Aggressive", "VeryAggressive"};
                int audioAecmEchoMode = this.f1407a.getAudioAecmEchoMode();
                String valueOf = (audioAecmEchoMode < 0 || audioAecmEchoMode >= 5) ? String.valueOf(audioAecmEchoMode) : strArr[audioAecmEchoMode];
                int audioAecmDelayBlocks = this.f1407a.getAudioAecmDelayBlocks();
                str = "OFF";
                sb.append("        echoMode=");
                sb.append(audioAecmEchoMode);
                sb.append(" (");
                sb.append(valueOf);
                sb.append(")");
                sb.append("  delayBlocks=");
                sb.append(audioAecmDelayBlocks);
                sb.append(audioAecmDelayBlocks <= 0 ? " (auto)" : " (fixed)");
                sb.append("\n");
                sb.append("      googEchoCancellationNearendDebugEvent: false\n");
                sb.append("\n");
                i5 = i7;
                break;
            case 4:
                sb.append("  [");
                i5++;
                sb.append(i5);
                sb.append("] SpeexDSP AEC\n");
                if (this.f1422p) {
                    sb.append("      Status: requested=ON, native_supported=OFF, effective_fallback=AEC3\n");
                } else {
                    sb.append("      echo_filter_ms=");
                    sb.append(this.f1407a.getAudioGoogSpeexDspEchoFilterMs());
                    sb.append("\n");
                }
                sb.append("\n");
                str = "OFF";
                break;
            case 5:
                sb.append("  [");
                i5++;
                sb.append(i5);
                sb.append("] Hardware AEC\n\n");
                str = "OFF";
                break;
            case 6:
                sb.append("  [");
                i5++;
                sb.append(i5);
                sb.append("] AEC NONE\n");
                sb.append("      Status: all hardware/software AEC disabled\n");
                sb.append("      googEchoCancellationNearendDebugEvent: false\n\n");
                str = "OFF";
                break;
            default:
                str = "OFF";
                break;
        }
        int i8 = a.f1429a[this.f1410d.ordinal()];
        if (i8 == 1) {
            sb.append("  [");
            i6 = i5 + 1;
            sb.append(i6);
            sb.append("] Hardware NS\n\n");
        } else if (i8 != 2) {
            int i9 = i5;
            if (i8 == 3) {
                sb.append("  [");
                i6 = i9 + 1;
                sb.append(i6);
                sb.append("] RNNoise (Neural Network NS)\n");
                if (this.f1420n) {
                    sb.append("      Status: requested=ON, native_supported=OFF, effective_fallback=WEBRTC\n");
                } else {
                    sb.append("      Status: requested=ON, native_supported=ON\n");
                    c(sb);
                }
                sb.append("\n");
            } else if (i8 == 4) {
                sb.append("  [");
                sb.append(i9 + 1);
                sb.append("] NS (Wiener Noise Suppression)\n");
                int value = this.f1407a.getAudioGoogNoiseSuppressionLevel().getValue();
                String valueOf2 = (value < 0 || value >= 4) ? String.valueOf(value) : new String[]{"Low(6dB)", "Moderate(12dB)", "High(18dB)", "VeryHigh(21dB)"}[value];
                sb.append("      Level: ");
                sb.append(value);
                sb.append(" (");
                sb.append(valueOf2);
                sb.append(")\n\n");
                sb.append("  [");
                i6 = i9 + 2;
                sb.append(i6);
                sb.append("] RNNoise (Neural Network NS)\n");
                sb.append("      Status: requested=ON, native_supported=ON\n");
                sb.append("      Pipeline: WebRTC NS output -> RNNoise\n");
                c(sb);
                sb.append("\n");
            } else if (i8 != 5) {
                i6 = i9;
            } else {
                sb.append("  [");
                i6 = i9 + 1;
                sb.append(i6);
                sb.append("] SpeexDSP NS\n");
                if (this.f1422p) {
                    sb.append("      Status: requested=ON, native_supported=OFF, effective_fallback=WEBRTC\n");
                } else {
                    sb.append("      ns_suppress_db=");
                    sb.append(this.f1407a.getAudioGoogSpeexDspNsSuppressDb());
                    sb.append("\n");
                }
                sb.append("\n");
            }
        } else {
            sb.append("  [");
            i6 = i5 + 1;
            sb.append(i6);
            sb.append("] NS (Wiener Noise Suppression)\n");
            int value2 = this.f1407a.getAudioGoogNoiseSuppressionLevel().getValue();
            String valueOf3 = (value2 < 0 || value2 >= 4) ? String.valueOf(value2) : new String[]{"Low(6dB)", "Moderate(12dB)", "High(18dB)", "VeryHigh(21dB)"}[value2];
            sb.append("      Level: ");
            sb.append(value2);
            sb.append(" (");
            sb.append(valueOf3);
            sb.append(")\n\n");
            if (this.f1420n) {
                sb.append("      Note: RNNoise requested by config, but not compiled in native lib. Fallback to WebRTC NS.\n\n");
            }
        }
        if (this.f1407a.isAudioGoogTransientSuppression()) {
            sb.append("  [");
            i6++;
            sb.append(i6);
            sb.append("] Transient Suppression\n");
            sb.append("        attenuation_gain=");
            sb.append(this.f1407a.getAudioGoogTransientSuppressionAttenuationGain());
            sb.append("  spike_ratio=");
            sb.append(this.f1407a.getAudioGoogTransientSuppressionSpikeRatio());
            sb.append("  hold_frames=");
            sb.append(this.f1407a.getAudioGoogTransientSuppressionHoldFrames());
            sb.append("\n");
            sb.append("\n");
        }
        if (this.f1407a.isAudioGoogCaptureLowPassFilter()) {
            sb.append("  [");
            i6++;
            sb.append(i6);
            sb.append("] Capture LPF (Low-Pass Filter on uplink)\n");
            sb.append("      Position: post-merge full-band capture, after AGC1, before howling suppression / AGC2\n");
            sb.append("      Cutoff: ");
            sb.append(this.f1407a.getAudioGoogCaptureLowPassFilterHz());
            sb.append(" Hz, 4th-order Butterworth (-24 dB/oct)\n");
            sb.append("      Purpose: trim high-frequency hiss / broadband noise from encoded audio\n\n");
        }
        if (this.f1407a.isAudioGoogHowlingSuppression()) {
            sb.append("  [");
            i6++;
            sb.append(i6);
            sb.append("] Howling Suppression\n");
            sb.append("      Position: post-merge full-band capture, after capture LPF, before AGC2\n");
            sb.append("        shift_hz=");
            sb.append(this.f1407a.getAudioGoogHowlingShiftHz());
            sb.append("  threshold=");
            sb.append(this.f1407a.getAudioGoogHowlingThreshold());
            sb.append("  damping_gain=");
            sb.append(this.f1407a.getAudioGoogHowlingDampingGain());
            sb.append("  frames_trigger=");
            sb.append(this.f1407a.getAudioGoogHowlingFramesTrigger());
            sb.append("\n");
            sb.append("        damping_frames=");
            sb.append(this.f1407a.getAudioGoogHowlingDampingFrames());
            sb.append("  makeup_gain=");
            sb.append(this.f1407a.getAudioGoogHowlingMakeupGain());
            sb.append("  cutoff_hz=");
            sb.append(this.f1407a.getAudioGoogHowlingCutoffHz());
            sb.append("\n");
            sb.append("\n");
        }
        int i10 = a.f1430b[this.f1411e.ordinal()];
        if (i10 == 1) {
            sb.append("  [");
            i6++;
            sb.append(i6);
            sb.append("] AGC v1 (Auto Gain Control)\n");
            sb.append("      googAutoGainControlVadDebugEvent: false\n\n");
        } else if (i10 == 2) {
            sb.append("  [");
            i6++;
            sb.append(i6);
            sb.append("] AGC2 (Auto Gain Control v2)\n");
            sb.append("        adaptive_digital=");
            sb.append(this.f1407a.isAudioGoogAutoGainControl2AdaptiveDigitalEnabled() ? "ON" : str);
            sb.append("  input_volume_ctrl=");
            sb.append(this.f1407a.isAudioGoogAutoGainControl2InputVolumeControllerEnabled() ? "ON" : str);
            sb.append("\n");
            sb.append("        headroom_db=");
            sb.append(this.f1407a.getAudioGoogAutoGainControl2HeadroomDb());
            sb.append("  max_gain_db=");
            sb.append(this.f1407a.getAudioGoogAutoGainControl2MaxGainDb());
            sb.append("  initial_gain_db=");
            sb.append(this.f1407a.getAudioGoogAutoGainControl2InitialGainDb());
            sb.append("\n");
            sb.append("        max_gain_change_db_per_sec=");
            sb.append(this.f1407a.getAudioGoogAutoGainControl2MaxGainChangeDbPerSec());
            sb.append("  max_output_noise_dbfs=");
            sb.append(this.f1407a.getAudioGoogAutoGainControl2MaxOutputNoiseLevelDbfs());
            sb.append("\n");
            sb.append("      googAutoGainControl2VadDebugEvent: false\n");
            sb.append("\n");
        } else if (i10 == 3) {
            sb.append("  [");
            i6++;
            sb.append(i6);
            sb.append("] SpeexDSP AGC (Auto Gain Control)\n");
            if (this.f1422p) {
                sb.append("      Status: requested=ON, native_supported=OFF, effective_fallback=AGC2\n");
            } else {
                sb.append("      agc_level=");
                sb.append(this.f1407a.getAudioGoogSpeexDspAgcLevel());
                sb.append("  agc_max_gain_db=");
                sb.append(this.f1407a.getAudioGoogSpeexDspAgcMaxGainDb());
                sb.append("\n");
            }
            sb.append("\n");
        }
        if (this.f1407a.isAudioGoogCaptureLevelAdjustment()) {
            sb.append("  [");
            i6++;
            sb.append(i6);
            sb.append("] Capture Level Adjustment\n");
            sb.append("        pre_gain_factor=");
            sb.append(this.f1407a.getAudioGoogCaptureLevelAdjustmentPreGainFactor());
            sb.append("  post_gain_factor=");
            sb.append(this.f1407a.getAudioGoogCaptureLevelAdjustmentPostGainFactor());
            sb.append("  amge_enabled=");
            sb.append(this.f1407a.isAudioGoogCaptureLevelAdjustmentAnalogMicGainEmulationEnabled() ? "ON" : str);
            sb.append("\n");
            sb.append("        amge_initial_level=");
            sb.append(this.f1407a.getAudioGoogCaptureLevelAdjustmentAnalogMicGainEmulationInitialLevel());
            sb.append("\n");
            sb.append("\n");
        }
        int audioFixedGain = this.f1407a.getAudioFixedGain();
        sb.append("  [");
        int i11 = i6 + 1;
        sb.append(i11);
        sb.append("] Audio Fixed Gain (pre-encode)\n");
        sb.append("      Position: after all capture processing modules, before native VAD and Opus encoder\n");
        sb.append("      AUDIO_FIXED_GAIN=");
        sb.append(audioFixedGain);
        sb.append("  actual_gain=");
        sb.append(audioFixedGain / 100.0f);
        sb.append("x");
        sb.append(audioFixedGain == 100 ? " (no-op)\n" : " (enabled)\n");
        int audioFixedGainCeiling = this.f1407a.getAudioFixedGainCeiling();
        sb.append("      AUDIO_FIXED_GAIN_CEILING=");
        sb.append(audioFixedGainCeiling);
        if (audioFixedGainCeiling > 0) {
            sb.append("  ceiling=±");
            sb.append((int) ((audioFixedGainCeiling * 32768.0f) / 100.0f));
            sb.append(" (");
            sb.append(audioFixedGainCeiling);
            sb.append("% of INT16_MAX, soft-clip via tanh)\n");
        } else {
            sb.append(" (disabled, no soft-clip)\n");
        }
        sb.append("\n");
        if (this.f1407a.isAudioPcmDumpEnable()) {
            sb.append("  [");
            i11 = i6 + 2;
            sb.append(i11);
            sb.append("] PCM Dump / Processed Capture\n");
            sb.append("      Position: after audio fixed gain, before native VAD, BGM/ref tone and Opus encoder\n");
            sb.append("      Dump node: apm_13_send_fixed_gain.pcm\n");
            sb.append("      AUDIO_RECORDING_DURATION=");
            sb.append(this.f1407a.getAudioBufferDuration());
            sb.append(" ms\n\n");
        }
        int value3 = this.f1407a.getAudioVadMode().getValue();
        String valueOf4 = (value3 < 0 || value3 >= 4) ? String.valueOf(value3) : new String[]{"Normal", "LowBitrate", "Aggressive", "VeryAggressive"}[value3];
        sb.append("  [");
        sb.append(i11 + 1);
        sb.append("] VAD (Voice Activity Detection)\n");
        sb.append("      Position: native speaker detector on processed capture after audio fixed gain\n");
        sb.append("      Mode: ");
        sb.append(value3);
        sb.append(" (");
        sb.append(valueOf4);
        sb.append(")\n");
        sb.append("      vad_frame_ms=");
        sb.append(this.f1407a.getAudioVadFrameMs());
        sb.append(" (server config)\n");
        sb.append("      speech_threshold=");
        sb.append(this.f1407a.getAudioVadSpeechThreshold());
        sb.append(" frames");
        sb.append("  silence_threshold=");
        sb.append(this.f1407a.getAudioVadSilenceThreshold());
        sb.append(" frames\n");
        sb.append("      callback_config_key=AUDIO_BUILTIN_VAD_PARAMS\n");
        sb.append("        mode: 0=Normal,1=LowBitrate,2=Aggressive,3=VeryAggressive (higher=stricter, miss-rate up, false-rate down)\n");
        sb.append("        threshold: state switches only after N consecutive frames (10ms/frame) meet the bar; callback path forwards raw native flips directly\n\n");
        sb.append("  [");
        int i12 = i11 + 2;
        sb.append(i12);
        sb.append("] VAD (Speaking Activity Detection)\n");
        sb.append("      Source: shared native VAD mode/frame, independent speaker/signaling thresholds\n");
        sb.append("      shared_mode=");
        sb.append(value3);
        sb.append(" (");
        sb.append(valueOf4);
        sb.append(")\n");
        sb.append("      shared_vad_frame_ms=");
        sb.append(this.f1407a.getAudioVadFrameMs());
        sb.append("\n");
        sb.append("      speech_threshold=");
        sb.append(this.f1407a.getAudioSignalingVadSpeechThreshold());
        sb.append(" frames");
        sb.append("  silence_threshold=");
        sb.append(this.f1407a.getAudioSignalingVadSilenceThreshold());
        sb.append(" frames\n");
        sb.append("      speaker_config_key=AUDIO_SPEAKING_VAD_PARAMS\n");
        sb.append("      signaling_speaking_status_hangover_ms=");
        sb.append(this.f1407a.getAudioSignalingSpeakingStatusHangoverMs());
        sb.append(" ms\n");
        sb.append("        target: signalingClient.syncSpeakingStatus(...)\n\n");
        if (i12 == 0) {
            sb.append("  (No audio processing modules enabled)\n\n");
        }
        sb.append("  Enabled modules (render path):\n\n");
        sb.append("  (No render path modules enabled)\n\n");
        sb.append("  ---------- Resolved Modes (after mutual exclusion) ----------\n");
        sb.append("  AEC: ");
        sb.append(this.f1409c.name());
        sb.append("  |  NS: ");
        sb.append(this.f1410d.name());
        sb.append("  |  AGC: ");
        sb.append(this.f1411e.name());
        sb.append("\n\n");
        sb.append("  Native capability: AECM_SUPPORTED=");
        sb.append(this.f1417k);
        sb.append("  RNNOISE_SUPPORTED=");
        sb.append(this.f1419m);
        sb.append("  SPEEXDSP_SUPPORTED=");
        sb.append(this.f1421o);
        sb.append("\n");
        if (this.f1418l) {
            sb.append("  Note: AECM was requested by config but not compiled into native lib.\n");
        }
        if (this.f1420n) {
            sb.append("  Note: RNNoise was requested by config but not compiled into native lib.\n");
        }
        if (this.f1422p) {
            sb.append("  Note: SpeexDSP was requested by config but not compiled into native lib.\n");
        }
        sb.append("\n");
        sb.append("  ---------- Opus / Audio Format ----------\n");
        sb.append("  AUDIO_OPUS_SAMPLE_RATE=");
        sb.append(this.f1407a.getAudioOpusSampleRate());
        sb.append(" Hz\n");
        sb.append("  AUDIO_OPUS_OUTPUT_SAMPLE_RATE=");
        sb.append(this.f1407a.getAudioOpusOutputSampleRate());
        sb.append(" Hz\n");
        sb.append("  AUDIO_OPUS_COMPLEXITY=");
        sb.append(this.f1407a.getAudioOpusComplexity());
        sb.append("\n");
        sb.append("  AUDIO_OPUS_SIGNAL_TYPE=");
        sb.append(VodkaNetConfigs.formatAudioOpusSignalType(this.f1407a.getAudioOpusSignalType()));
        sb.append("(");
        sb.append(this.f1407a.getAudioOpusSignalType());
        sb.append(")\n");
        sb.append("  AUDIO_OPUS_EXTERNAL_VAD_DTX_ENABLE=");
        sb.append(this.f1407a.isAudioOpusExternalVadDtxEnable());
        sb.append("  (native speaker-detector VAD overrides speech marker)\n");
        sb.append("  audioBitRate=");
        sb.append(this.f1407a.getAudioBitRate());
        sb.append(" bps  ");
        sb.append("audioChannelCount=");
        sb.append(this.f1407a.getAudioChannelCount());
        sb.append("  ");
        sb.append("audioFrameSizeMs=");
        sb.append(this.f1407a.getAudioFrameSizeMs());
        sb.append(" ms  ");
        sb.append("  audioPayloadType=");
        sb.append(this.f1407a.getAudioPayloadType());
        sb.append("\n");
        sb.append("  AUDIO_REMOTE_SPEAKING_COUNT_INFO=");
        sb.append(this.f1407a.getAudioRemoteSpeakingCountInfo());
        sb.append("  (initialRemoteSpeakingCount=");
        sb.append(this.f1407a.getAudioInitialRemoteSpeakingCount());
        sb.append(", maxRemoteSpeakingCount=");
        sb.append(this.f1407a.getAudioMaxRemoteSpeakingCount());
        sb.append(", excludes self)\n");
        sb.append("\n");
        sb.append("  ---------- Opus FMTP ----------\n");
        sb.append("  ptime=");
        sb.append(this.f1407a.getAudioPtime());
        sb.append("  maxplaybackrate=");
        sb.append(this.f1407a.getAudioOpusMaxPlaybackRate());
        sb.append("  maxaveragebitrate=");
        sb.append(this.f1407a.getAudioOpusMaxAverageBitRate());
        sb.append("  complexity=");
        sb.append(this.f1407a.getAudioOpusComplexity());
        sb.append("  signaltype=");
        sb.append(this.f1407a.getAudioOpusSignalType());
        sb.append("\n");
        sb.append("  useinbandfec=");
        sb.append(this.f1407a.getAudioOpusUseInbandFec());
        sb.append("  usedtx=");
        sb.append(this.f1407a.getAudioOpusUseDtx());
        sb.append("  sprop-stereo=");
        sb.append(this.f1407a.getAudioOpusSpropStereo());
        sb.append("  stereo=");
        sb.append(this.f1407a.getAudioOpusStereo());
        sb.append("\n");
        sb.append("\n  ---------- Audio RTP Header Extensions ----------\n");
        sb.append("  AUDIO_RTP_HEADER_EXTENSIONS=");
        sb.append(this.f1407a.getAudioRtpHeaderExtensions());
        sb.append("  (order: audioLevel#absSendTime#transportCc)\n");
        sb.append("  audioLevel(ssrc-audio-level)=");
        sb.append(this.f1407a.isAudioRtpExtensionAudioLevelEnabled() ? "ON" : str);
        sb.append("  absSendTime=");
        sb.append(this.f1407a.isAudioRtpExtensionAbsSendTimeEnabled() ? "ON" : str);
        sb.append("  transportCc=");
        sb.append(this.f1407a.isAudioRtpExtensionTransportCcEnabled() ? "ON" : str);
        sb.append("\n");
        sb.append("\n  ---------- Data Channel ----------\n");
        sb.append("  AUDIO_DATA_CHANNEL_PING_INTERVAL_MS=");
        sb.append(this.f1407a.getAudioDataChannelPingIntervalMs());
        sb.append("ms\n");
        sb.append("\n  ---------- NetEq Jitter Buffer ----------\n");
        sb.append("  postponeDecodeLevel=");
        sb.append(this.f1407a.getAudioJitterBufferPostponeDecodeLevel());
        sb.append("  fastAccelerate=");
        sb.append(this.f1407a.isAudioJitterBufferFastAccelerate() ? 1 : 0);
        sb.append("  maxPackets=");
        sb.append(this.f1407a.getAudioJitterBufferMaxPackets());
        sb.append("\n");
        sb.append("  minDelayMs=");
        sb.append(this.f1407a.getAudioJitterBufferMinDelayMs());
        sb.append("  maxDelayMs=");
        sb.append(this.f1407a.getAudioJitterBufferMaxDelayMs());
        sb.append("\n");
        sb.append("\n  ---------- Dynamic FEC ----------\n");
        boolean isAudioDynamicFecEnabled = this.f1407a.isAudioDynamicFecEnabled();
        sb.append("  AUDIO_DYNAMIC_FEC_ENABLE=");
        sb.append(isAudioDynamicFecEnabled);
        sb.append(" (configured; field trial: WebRTC-Audio-DynamicFec)\n");
        Boolean bool = this.f1428v;
        if (bool != null && bool.booleanValue() != isAudioDynamicFecEnabled) {
            sb.append("  [WARN] field trial LOCKED at process init: effectiveActive=");
            sb.append(this.f1428v);
            sb.append(" != configured=");
            sb.append(isAudioDynamicFecEnabled);
            sb.append(" -> RESTART app for the config to take effect\n");
        }
        if (isAudioDynamicFecEnabled) {
            sb.append("  lossOnPercent=");
            sb.append(this.f1407a.getAudioDynamicFecLossOnPercent());
            sb.append("  lossOffPercent=");
            sb.append(this.f1407a.getAudioDynamicFecLossOffPercent());
            sb.append("  rttThresholdMs=");
            sb.append(this.f1407a.getAudioDynamicFecRttThresholdMs());
            sb.append(" (0=ignore RTT)\n");
        }
        sb.append("\n  ---------- Uplink Loss Sim (TEST) ----------\n");
        boolean isAudioUplinkLossSimEnabled = this.f1407a.isAudioUplinkLossSimEnabled();
        sb.append("  AUDIO_UPLINK_LOSS_SIM_ENABLE=");
        sb.append(isAudioUplinkLossSimEnabled);
        sb.append(" (configured; field trial: WebRTC-Vodka-UplinkLossSim)\n");
        if (isAudioUplinkLossSimEnabled) {
            sb.append("  avgLossPercent=");
            sb.append(this.f1407a.getAudioUplinkLossSimLossPercent());
            sb.append("  avgBurstLength=");
            sb.append(this.f1407a.getAudioUplinkLossSimBurstLength());
            sb.append("  (Gilbert burst loss; 1=Bernoulli; needs process RESTART to (de)activate)\n");
        }
        sb.append("\n  ---------- ICE Connectivity Check ----------\n");
        sb.append("  receivingTimeoutMs=");
        sb.append(this.f1407a.getAudioIceConnectionReceivingTimeoutMs());
        sb.append("  unwritableTimeoutMs=");
        sb.append(l(this.f1407a.getAudioIceUnwritableTimeoutMs()));
        sb.append("  unwritableMinChecks=");
        sb.append(l(this.f1407a.getAudioIceUnwritableMinChecks()));
        sb.append("\n");
        sb.append("  checkMinIntervalMs=");
        sb.append(l(this.f1407a.getAudioIceCheckMinIntervalMs()));
        sb.append("  stunKeepaliveIntervalMs=");
        sb.append(l(this.f1407a.getAudioIceStunCandidateKeepaliveIntervalMs()));
        sb.append("  stableWritablePingIntervalMs=");
        sb.append(l(this.f1407a.getAudioIceStableWritableConnectionPingIntervalMs()));
        sb.append("\n");
        sb.append("  bundlePolicy=");
        sb.append(this.f1407a.getAudioIceBundlePolicyName());
        sb.append("(");
        sb.append(this.f1407a.getAudioIceBundlePolicy());
        sb.append(")  ");
        sb.append("  candidateNetworkPolicy=");
        sb.append(this.f1407a.getAudioIceCandidateNetworkPolicyName());
        sb.append("(");
        sb.append(this.f1407a.getAudioIceCandidateNetworkPolicy());
        sb.append(")  ");
        sb.append("  continualGatheringPolicy=");
        sb.append(this.f1407a.getAudioIceContinualGatheringPolicyName());
        sb.append("(");
        sb.append(this.f1407a.getAudioIceContinualGatheringPolicy());
        sb.append(")\n");
        sb.append("\n  ---------- DTLS Handshake ----------\n");
        sb.append("  AUDIO_DTLS_PARAM=");
        sb.append(this.f1407a.getAudioDtlsParams());
        sb.append("\n");
        sb.append("    order: minHandshakeTimeoutMs#maxHandshakeTimeoutMs");
        sb.append("#disabledHandshakeTimeoutMs#maxCachedClientHello\n");
        sb.append("    field trial: WebRTC-VodkaDtlsConfig\n");
        sb.append("\n  ---------- SDK ICE Recovery ----------\n");
        sb.append("  disconnectedGraceMs=");
        sb.append(this.f1407a.getAudioIceDisconnectedGracePeriodMs());
        sb.append("  restartRecoveryTimeoutMs=");
        sb.append(this.f1407a.getAudioIceRestartRecoveryTimeoutMs());
        sb.append("  restartFailureRetryDelayMs=");
        sb.append(this.f1407a.getAudioIceRestartFailureRetryDelayMs());
        sb.append("  maxRestartAttempts=");
        sb.append(this.f1407a.getAudioIceMaxRestartAttempts());
        sb.append("\n");
        sb.append("\n  ---------- Audio Device ----------\n");
        int audioOpenSLESMode = this.f1407a.getAudioOpenSLESMode();
        String[] strArr2 = {"Java (AudioRecord+AudioTrack)", "Java Input + OpenSLES Output", "Full OpenSLES"};
        if (audioOpenSLESMode < 0 || audioOpenSLESMode >= 3) {
            str2 = "Unknown(" + audioOpenSLESMode + ")";
        } else {
            str2 = strArr2[audioOpenSLESMode];
        }
        sb.append("  AUDIO_OPENSLES_MODE=");
        sb.append(audioOpenSLESMode);
        sb.append(" (");
        sb.append(str2);
        sb.append(")\n");
        sb.append("  AUDIO_DEVICE_PERIODIC_STATS_ENABLE=");
        sb.append(this.f1407a.isAudioDevicePeriodicStatsEnable());
        sb.append(" (field trial: WebRTC-AudioDevicePeriodicStats)\n");
        sb.append("  AUDIO_TRACK_ATTRIBUTE_CACHE_ENABLE=");
        sb.append(this.f1407a.isAudioTrackAttributeCacheEnable());
        sb.append(" (Java AudioTrack usage switch cache)\n");
        if (audioOpenSLESMode > 0) {
            sb.append("  AUDIO_OPENSLES_PERFORMANCE_MODE=");
            sb.append(VodkaNetConfigs.formatAudioOpenSLESPerformanceMode(this.f1407a.getAudioOpenSLESPerformanceMode()));
            sb.append("\n");
        }
        sb.append("  AUDIO_RECORD_SOURCE=");
        sb.append(VodkaNetConfigs.formatAudioRecordSource(this.f1425s));
        sb.append("\n");
        sb.append("  Resolved AudioRecord source=");
        sb.append(VodkaNetConfigs.formatAudioRecordSource(this.f1426t));
        sb.append("\n");
        sb.append("  AudioRecord source reason=");
        sb.append(this.f1427u);
        sb.append("\n");
        sb.append("\n  ---------- Stats Collection ----------\n");
        int statsSkipMemberThreshold = this.f1407a.getStatsSkipMemberThreshold();
        sb.append("  STATS_SKIP_MEMBER_THRESHOLD=");
        sb.append(statsSkipMemberThreshold);
        if (statsSkipMemberThreshold == 0) {
            str3 = " (always skip getStats)";
        } else {
            str3 = " (skip getStats when members > " + statsSkipMemberThreshold + ")";
        }
        sb.append(str3);
        sb.append("\n");
        sb.append("\n  ---------- RTP Packet Diagnostics ----------\n");
        boolean isRtpPacketLogEnable = this.f1407a.isRtpPacketLogEnable();
        sb.append("  RTP_PACKET_LOG_ENABLE=");
        sb.append(isRtpPacketLogEnable);
        sb.append(isRtpPacketLogEnable ? " (WARNING sample every 1000ms per SEND/RECV direction)" : " (disabled, zero formatting cost)");
        sb.append("\n");
        sb.append("\n  ---------- Thread-Stall Watchdog ----------\n");
        boolean isThreadWatchdogEnable = this.f1407a.isThreadWatchdogEnable();
        sb.append("  THREAD_WATCHDOG_ENABLE=");
        sb.append(isThreadWatchdogEnable);
        sb.append(isThreadWatchdogEnable ? " (monitoring signaling/worker/network threads)" : " (disabled, zero cost)");
        sb.append("\n");
        sb.append("  THREAD_WATCHDOG_PARAMS: heartbeat=");
        sb.append(this.f1407a.getThreadWatchdogHeartbeatMs());
        sb.append("ms");
        sb.append("  stallThreshold=");
        sb.append(this.f1407a.getThreadWatchdogStallThresholdMs());
        sb.append("ms");
        sb.append("  reDumpInterval=");
        sb.append(this.f1407a.getThreadWatchdogReDumpIntervalMs());
        sb.append("ms\n");
        sb.append("      (only emits on diagnostic/logging-enabled builds)\n");
        sb.append("\n  ---------- Encoder Queue Drop ----------\n");
        boolean isAudioEncoderQueueDropEnable = this.f1407a.isAudioEncoderQueueDropEnable();
        int audioEncoderQueueDropMaxLatencyMs = this.f1407a.getAudioEncoderQueueDropMaxLatencyMs();
        sb.append("  AUDIO_ENCODER_QUEUE_DROP_ENABLE=");
        sb.append(isAudioEncoderQueueDropEnable);
        sb.append(isAudioEncoderQueueDropEnable ? " (bounded backlog: drop oldest, keep newest within maxLatencyMs)" : " (disabled, unbounded PostTask, upstream default)");
        sb.append("\n");
        sb.append("  AUDIO_ENCODER_QUEUE_DROP_PARAMS: maxLatencyMs=");
        sb.append(audioEncoderQueueDropMaxLatencyMs);
        sb.append(" (~");
        sb.append(audioEncoderQueueDropMaxLatencyMs / 10);
        sb.append(" newest 10ms frames retained)");
        if (!isAudioEncoderQueueDropEnable) {
            sb.append(" (not applied while ENABLE=false)");
        }
        sb.append("\n");
        sb.append("\n  ---------- Audio Heap Trim ----------\n");
        boolean isAudioHeapTrimEnable = this.f1407a.isAudioHeapTrimEnable();
        int audioHeapTrimIntervalMs = this.f1407a.getAudioHeapTrimIntervalMs();
        sb.append("  AUDIO_HEAP_TRIM_ENABLE=");
        sb.append(isAudioHeapTrimEnable);
        sb.append(isAudioHeapTrimEnable ? " (periodic + on-leave malloc_trim(0))" : " (disabled, no trim, zero cost)");
        sb.append("\n");
        sb.append("  AUDIO_HEAP_TRIM_PARAMS: intervalMs=");
        sb.append(audioHeapTrimIntervalMs);
        if (!isAudioHeapTrimEnable) {
            sb.append(" (unused; ENABLE=false overrides)");
        } else if (audioHeapTrimIntervalMs == 0) {
            sb.append(" (periodic off; still trims on leaveChannel)");
        } else {
            sb.append(" (periodic every ");
            sb.append(audioHeapTrimIntervalMs);
            sb.append("ms; also trims on leaveChannel)");
        }
        sb.append("\n");
        int c5 = VodkaNativeDiagnostics.c(isAudioHeapTrimEnable);
        sb.append("  Native purge backend: ");
        sb.append(VodkaNativeDiagnostics.d(c5));
        if (c5 == 0) {
            sb.append("  [WARN] allocator rejects mallopt(M_PURGE) and bionic does not export malloc_trim; the trimmer is disabled entirely on this device");
        }
        sb.append("\n");
        sb.append("      (single trim typically 1~5ms; result=1 released pages, 0 nothing to release)\n");
        sb.append("      (cannot reclaim per-thread allocator state; only thread exit frees that)\n");
        sb.append("\n  ---------- WebRTC Logging ----------\n");
        int audioWebRtcLogSeverity = this.f1407a.getAudioWebRtcLogSeverity();
        sb.append("  AUDIO_WEBRTC_LOG_SEVERITY=");
        sb.append(VodkaNetConfigs.formatWebRtcLogSeverity(audioWebRtcLogSeverity));
        if (audioWebRtcLogSeverity <= 1) {
            sb.append("  [WARN] very verbose, will churn through logMaxFileMb quickly");
        }
        sb.append("\n");
        sb.append("      (threshold for org.webrtc.Logging -> SDK file log; audio device lifecycle\n");
        sb.append("       calls are Logging.d, so they need INFO(1) to show up at all)\n");
        sb.append("      (locked in at the first PeerConnectionFactory.initialize(); changing it\n");
        sb.append("       later needs a process restart, same as field trials)\n");
        sb.append("================================================\n");
        return sb.toString();
    }

    public VodkaNetConfigs.AudioAecAlg o() {
        return this.f1408b;
    }

    public String p() {
        String str = this.f1414h;
        return str == null ? "" : str;
    }

    public boolean u() {
        return this.f1412f;
    }

    public boolean v() {
        return this.f1413g;
    }

    public boolean x() {
        VodkaNetConfigs.AudioAecAlg audioAecAlg = this.f1409c;
        return audioAecAlg == VodkaNetConfigs.AudioAecAlg.AEC3 || audioAecAlg == VodkaNetConfigs.AudioAecAlg.AEC3_NEW;
    }
}
