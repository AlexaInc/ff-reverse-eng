package U2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(java.lang.String str) {
        char c9;
        if (str == null || str.isEmpty()) {
            return -100;
        }
        switch (str.hashCode()) {
            case -1672531121:
                if (str.equals("ANDROID_CLIENT_TRANSIENT_ERROR")) {
                    c9 = 0;
                    break;
                }
                c9 = 65535;
                break;
            case -1624984272:
                if (str.equals("ANDROID_PLAY_SERVICES_NOT_FOUND")) {
                    c9 = 1;
                    break;
                }
                c9 = 65535;
                break;
            case -1480752309:
                if (str.equals("ANDROID_APP_NOT_OWNED")) {
                    c9 = 2;
                    break;
                }
                c9 = 65535;
                break;
            case -286807353:
                if (str.equals("ANDROID_CANNOT_BIND_TO_SERVICE")) {
                    c9 = 3;
                    break;
                }
                c9 = 65535;
                break;
            case -212078603:
                if (str.equals("ANDROID_PLAY_SERVICES_VERSION_OUTDATED")) {
                    c9 = 4;
                    break;
                }
                c9 = 65535;
                break;
            case 273333895:
                if (str.equals("ANDROID_NETWORK_ERROR")) {
                    c9 = 5;
                    break;
                }
                c9 = 65535;
                break;
            case 912653757:
                if (str.equals("ANDROID_PLAY_STORE_NOT_FOUND")) {
                    c9 = 6;
                    break;
                }
                c9 = 65535;
                break;
            case 1822383816:
                if (str.equals("ANDROID_PLAY_STORE_VERSION_OUTDATED")) {
                    c9 = 7;
                    break;
                }
                c9 = 65535;
                break;
            case 1912148632:
                if (str.equals("API_NOT_AVAILABLE")) {
                    c9 = '\b';
                    break;
                }
                c9 = 65535;
                break;
            case 2100283652:
                if (str.equals("ANDROID_SDK_VERSION_OUTDATED")) {
                    c9 = '\t';
                    break;
                }
                c9 = 65535;
                break;
            default:
                c9 = 65535;
                break;
        }
        switch (c9) {
            case 0:
                return -8;
            case 1:
                return -4;
            case 2:
                return -9;
            case 3:
                return -5;
            case 4:
                return -7;
            case 5:
                return -3;
            case 6:
                return -2;
            case 7:
                return -6;
            case '\b':
                return -1;
            case '\t':
                return -10;
            default:
                return -100;
        }
    }

    public static java.lang.String b(int i9) {
        if (i9 == -100) {
            return "ANDROID_INTERNAL_ERROR";
        }
        switch (i9) {
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_TOO_MANY_CHANNELS /* -10 */:
                return "ANDROID_SDK_VERSION_OUTDATED";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_WRONG_CHANNEL_MODE /* -9 */:
                return "ANDROID_APP_NOT_OWNED";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_NOT_ALLOWED_MOBILE_NETWROK /* -8 */:
                return "ANDROID_CLIENT_TRANSIENT_ERROR";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_WRONG_STATE /* -7 */:
                return "ANDROID_PLAY_SERVICES_VERSION_OUTDATED";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_CHANNEL_NOT_EXIST /* -6 */:
                return "ANDROID_PLAY_STORE_VERSION_OUTDATED";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_CHANNEL_EXIST /* -5 */:
                return "ANDROID_CANNOT_BIND_TO_SERVICE";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_NOT_INIT /* -4 */:
                return "ANDROID_PLAY_SERVICES_NOT_FOUND";
            case com.FF.voiceengine.FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_ALREADY_INIT /* -3 */:
                return "ANDROID_NETWORK_ERROR";
            case -2:
                return "ANDROID_PLAY_STORE_NOT_FOUND";
            case -1:
                return "API_NOT_AVAILABLE";
            default:
                return "ERROR_CODE_" + i9;
        }
    }

    public static long c(java.util.Date date) {
        if (date != null) {
            return date.getTime();
        }
        return -1L;
    }

    public static int d(java.lang.Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
