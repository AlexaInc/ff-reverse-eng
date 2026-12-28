package org.webrtc.audio;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class WebRtcAudioUtils {
    private static final java.lang.String TAG = "WebRtcAudioUtilsExternal";

    @android.annotation.TargetApi(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF)
    public static java.lang.String audioEncodingToString(int i9) {
        if (i9 == 0) {
            return "INVALID";
        }
        switch (i9) {
            case 2:
                return "PCM_16BIT";
            case 3:
                return "PCM_8BIT";
            case 4:
                return "PCM_FLOAT";
            case 5:
            case 6:
                return "AC3";
            case 7:
                return "DTS";
            case 8:
                return "DTS_HD";
            case 9:
                return "MP3";
            default:
                return "Invalid encoding: " + i9;
        }
    }

    public static java.lang.String audioSourceToString(int i9) {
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
            default:
                return "INVALID";
            case 9:
                return "UNPROCESSED";
            case 10:
                return "VOICE_PERFORMANCE";
        }
    }

    public static java.lang.String channelMaskToString(int i9) {
        return i9 != 12 ? i9 != 16 ? "INVALID" : "IN_MONO" : "IN_STEREO";
    }

    public static java.lang.String deviceTypeToString(int i9) {
        switch (i9) {
            case 0:
                return "TYPE_UNKNOWN";
            case 1:
                return "TYPE_BUILTIN_EARPIECE";
            case 2:
                return "TYPE_BUILTIN_SPEAKER";
            case 3:
                return "TYPE_WIRED_HEADSET";
            case 4:
                return "TYPE_WIRED_HEADPHONES";
            case 5:
                return "TYPE_LINE_ANALOG";
            case 6:
                return "TYPE_LINE_DIGITAL";
            case 7:
                return "TYPE_BLUETOOTH_SCO";
            case 8:
                return "TYPE_BLUETOOTH_A2DP";
            case 9:
                return "TYPE_HDMI";
            case 10:
                return "TYPE_HDMI_ARC";
            case 11:
                return "TYPE_USB_DEVICE";
            case 12:
                return "TYPE_USB_ACCESSORY";
            case 13:
                return "TYPE_DOCK";
            case 14:
                return "TYPE_FM";
            case 15:
                return "TYPE_BUILTIN_MIC";
            case 16:
                return "TYPE_FM_TUNER";
            case 17:
                return "TYPE_TV_TUNER";
            case 18:
                return "TYPE_TELEPHONY";
            case 19:
                return "TYPE_AUX_LINE";
            case 20:
                return "TYPE_IP";
            case 21:
                return "TYPE_BUS";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                return "TYPE_USB_HEADSET";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                return "TYPE_HEARING_AID";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                return "TYPE_BUILTIN_SPEAKER_SAFE";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                return "TYPE_REMOTE_SUBMIX";
            case 26:
                return "TYPE_BLE_HEADSET";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                return "TYPE_BLE_SPEAKER";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
            default:
                return "TYPE_UNKNOWN(" + i9 + ")";
            case 29:
                return "TYPE_HDMI_EARC";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                return "TYPE_BLE_BROADCAST";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                return "TYPE_DOCK_ANALOG";
        }
    }

    public static java.lang.String getThreadInfo() {
        java.lang.Thread currentThread = java.lang.Thread.currentThread();
        return "@[name=" + currentThread.getName() + ", id=" + currentThread.getId() + "]";
    }

    private static boolean hasMicrophone(android.content.Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.microphone");
    }

    private static void logAudioDeviceInfo(java.lang.String str, android.media.AudioManager audioManager) {
        android.media.AudioDeviceInfo[] devices;
        int type;
        boolean isSource;
        int[] channelCounts;
        int[] encodings;
        int[] sampleRates;
        int id;
        int[] sampleRates2;
        int[] encodings2;
        int[] channelCounts2;
        if (android.os.Build.VERSION.SDK_INT < 23) {
            return;
        }
        devices = audioManager.getDevices(3);
        if (devices.length == 0) {
            return;
        }
        org.webrtc.Logging.d(str, "Audio Devices: ");
        for (android.media.AudioDeviceInfo audioDeviceInfo : devices) {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("  ");
            type = audioDeviceInfo.getType();
            sb.append(deviceTypeToString(type));
            isSource = audioDeviceInfo.isSource();
            sb.append(isSource ? "(in): " : "(out): ");
            channelCounts = audioDeviceInfo.getChannelCounts();
            if (channelCounts.length > 0) {
                sb.append("channels=");
                channelCounts2 = audioDeviceInfo.getChannelCounts();
                sb.append(java.util.Arrays.toString(channelCounts2));
                sb.append(", ");
            }
            encodings = audioDeviceInfo.getEncodings();
            if (encodings.length > 0) {
                sb.append("encodings=");
                encodings2 = audioDeviceInfo.getEncodings();
                sb.append(java.util.Arrays.toString(encodings2));
                sb.append(", ");
            }
            sampleRates = audioDeviceInfo.getSampleRates();
            if (sampleRates.length > 0) {
                sb.append("sample rates=");
                sampleRates2 = audioDeviceInfo.getSampleRates();
                sb.append(java.util.Arrays.toString(sampleRates2));
                sb.append(", ");
            }
            sb.append("id=");
            id = audioDeviceInfo.getId();
            sb.append(id);
            org.webrtc.Logging.d(str, sb.toString());
        }
    }

    public static void logAudioState(java.lang.String str, android.content.Context context, android.media.AudioManager audioManager) {
        logDeviceInfo(str);
        logAudioStateBasic(str, context, audioManager);
        logAudioStateVolume(str, audioManager);
        logAudioDeviceInfo(str, audioManager);
    }

    private static void logAudioStateBasic(java.lang.String str, android.content.Context context, android.media.AudioManager audioManager) {
        org.webrtc.Logging.d(str, "Audio State: audio mode: " + modeToString(audioManager.getMode()) + ", has mic: " + hasMicrophone(context) + ", mic muted: " + audioManager.isMicrophoneMute() + ", music active: " + audioManager.isMusicActive() + ", speakerphone: " + audioManager.isSpeakerphoneOn() + ", BT SCO: " + audioManager.isBluetoothScoOn());
    }

    private static void logAudioStateVolume(java.lang.String str, android.media.AudioManager audioManager) {
        boolean isStreamMute;
        int[] iArr = {0, 3, 2, 4, 5, 1};
        org.webrtc.Logging.d(str, "Audio State: ");
        boolean isVolumeFixed = audioManager.isVolumeFixed();
        org.webrtc.Logging.d(str, "  fixed volume=" + isVolumeFixed);
        if (isVolumeFixed) {
            return;
        }
        for (int i9 = 0; i9 < 6; i9++) {
            int i10 = iArr[i9];
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("  " + streamTypeToString(i10) + ": ");
            sb.append("volume=");
            sb.append(audioManager.getStreamVolume(i10));
            sb.append(", max=");
            sb.append(audioManager.getStreamMaxVolume(i10));
            if (android.os.Build.VERSION.SDK_INT >= 23) {
                sb.append(", muted=");
                isStreamMute = audioManager.isStreamMute(i10);
                sb.append(isStreamMute);
            }
            org.webrtc.Logging.d(str, sb.toString());
        }
    }

    private static void logDeviceInfo(java.lang.String str) {
        org.webrtc.Logging.d(str, "Android SDK: " + android.os.Build.VERSION.SDK_INT + ", Release: " + android.os.Build.VERSION.RELEASE + ", Brand: " + android.os.Build.BRAND + ", Device: " + android.os.Build.DEVICE + ", Id: " + android.os.Build.ID + ", Hardware: " + android.os.Build.HARDWARE + ", Manufacturer: " + android.os.Build.MANUFACTURER + ", Model: " + android.os.Build.MODEL + ", Product: " + android.os.Build.PRODUCT);
    }

    static java.lang.String modeToString(int i9) {
        return i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? "MODE_INVALID" : "MODE_IN_COMMUNICATION" : "MODE_IN_CALL" : "MODE_RINGTONE" : "MODE_NORMAL";
    }

    public static boolean runningOnEmulator() {
        java.lang.String str = android.os.Build.HARDWARE;
        return str.equals("goldfish") || str.equals("ranchu");
    }

    private static java.lang.String streamTypeToString(int i9) {
        return i9 != 0 ? i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? "STREAM_INVALID" : "STREAM_NOTIFICATION" : "STREAM_ALARM" : "STREAM_MUSIC" : "STREAM_RING" : "STREAM_SYSTEM" : "STREAM_VOICE_CALL";
    }
}
