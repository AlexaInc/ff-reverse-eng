package U2;

import com.FF.voiceengine.FFVoiceConst;
import java.util.Date;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(String str) {
        char c5;
        if (str == null || str.isEmpty()) {
            return -100;
        }
        switch (str.hashCode()) {
            case -1672531121:
                if (str.equals("ANDROID_CLIENT_TRANSIENT_ERROR")) {
                    c5 = 0;
                    break;
                }
                c5 = 65535;
                break;
            case -1624984272:
                if (str.equals("ANDROID_PLAY_SERVICES_NOT_FOUND")) {
                    c5 = 1;
                    break;
                }
                c5 = 65535;
                break;
            case -1480752309:
                if (str.equals("ANDROID_APP_NOT_OWNED")) {
                    c5 = 2;
                    break;
                }
                c5 = 65535;
                break;
            case -286807353:
                if (str.equals("ANDROID_CANNOT_BIND_TO_SERVICE")) {
                    c5 = 3;
                    break;
                }
                c5 = 65535;
                break;
            case -212078603:
                if (str.equals("ANDROID_PLAY_SERVICES_VERSION_OUTDATED")) {
                    c5 = 4;
                    break;
                }
                c5 = 65535;
                break;
            case 273333895:
                if (str.equals("ANDROID_NETWORK_ERROR")) {
                    c5 = 5;
                    break;
                }
                c5 = 65535;
                break;
            case 912653757:
                if (str.equals("ANDROID_PLAY_STORE_NOT_FOUND")) {
                    c5 = 6;
                    break;
                }
                c5 = 65535;
                break;
            case 1822383816:
                if (str.equals("ANDROID_PLAY_STORE_VERSION_OUTDATED")) {
                    c5 = 7;
                    break;
                }
                c5 = 65535;
                break;
            case 1912148632:
                if (str.equals("API_NOT_AVAILABLE")) {
                    c5 = '\b';
                    break;
                }
                c5 = 65535;
                break;
            case 2100283652:
                if (str.equals("ANDROID_SDK_VERSION_OUTDATED")) {
                    c5 = '\t';
                    break;
                }
                c5 = 65535;
                break;
            default:
                c5 = 65535;
                break;
        }
        switch (c5) {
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

    public static String b(int i5) {
        if (i5 == -100) {
            return "ANDROID_INTERNAL_ERROR";
        }
        switch (i5) {
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_TOO_MANY_CHANNELS /* -10 */:
                return "ANDROID_SDK_VERSION_OUTDATED";
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_WRONG_CHANNEL_MODE /* -9 */:
                return "ANDROID_APP_NOT_OWNED";
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_NOT_ALLOWED_MOBILE_NETWROK /* -8 */:
                return "ANDROID_CLIENT_TRANSIENT_ERROR";
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_WRONG_STATE /* -7 */:
                return "ANDROID_PLAY_SERVICES_VERSION_OUTDATED";
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_CHANNEL_NOT_EXIST /* -6 */:
                return "ANDROID_PLAY_STORE_VERSION_OUTDATED";
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_CHANNEL_EXIST /* -5 */:
                return "ANDROID_CANNOT_BIND_TO_SERVICE";
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_NOT_INIT /* -4 */:
                return "ANDROID_PLAY_SERVICES_NOT_FOUND";
            case FFVoiceConst.FFVoiceErrorCode.FFVoice_ERROR_ALREADY_INIT /* -3 */:
                return "ANDROID_NETWORK_ERROR";
            case -2:
                return "ANDROID_PLAY_STORE_NOT_FOUND";
            case -1:
                return "API_NOT_AVAILABLE";
            default:
                return "ERROR_CODE_" + i5;
        }
    }

    public static long c(Date date) {
        if (date != null) {
            return date.getTime();
        }
        return -1L;
    }

    public static int d(Integer num) {
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
