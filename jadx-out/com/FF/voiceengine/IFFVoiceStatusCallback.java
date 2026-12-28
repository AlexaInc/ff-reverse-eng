package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class IFFVoiceStatusCallback {
    public static com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatus mCallbackVoiceStatus;
    public static com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatusForUnity mCallbackVoiceStatusForUntiy;

    public static void onFarendHighVoice(java.lang.String str, java.lang.String str2, int i9) {
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatus fFVoiceCallBackInterfaceVoiceStatus = mCallbackVoiceStatus;
        if (fFVoiceCallBackInterfaceVoiceStatus != null) {
            fFVoiceCallBackInterfaceVoiceStatus.onFarendHighVoice(str, str2, i9);
            return;
        }
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatusForUnity fFVoiceCallBackInterfaceVoiceStatusForUnity = mCallbackVoiceStatusForUntiy;
        if (fFVoiceCallBackInterfaceVoiceStatusForUnity != null) {
            fFVoiceCallBackInterfaceVoiceStatusForUnity.onFarendHighVoice(str, str2, i9);
        }
    }

    public static void onHighVoiceComplain(java.lang.String str, java.lang.String str2) {
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatus fFVoiceCallBackInterfaceVoiceStatus = mCallbackVoiceStatus;
        if (fFVoiceCallBackInterfaceVoiceStatus != null) {
            fFVoiceCallBackInterfaceVoiceStatus.onHighVoiceComplain(str, str2);
            return;
        }
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatusForUnity fFVoiceCallBackInterfaceVoiceStatusForUnity = mCallbackVoiceStatusForUntiy;
        if (fFVoiceCallBackInterfaceVoiceStatusForUnity != null) {
            fFVoiceCallBackInterfaceVoiceStatusForUnity.onHighVoiceComplain(str, str2);
        }
    }

    public static void onSelfLowVoice(java.lang.String str, int i9) {
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatus fFVoiceCallBackInterfaceVoiceStatus = mCallbackVoiceStatus;
        if (fFVoiceCallBackInterfaceVoiceStatus != null) {
            fFVoiceCallBackInterfaceVoiceStatus.onSelfLowVoice(str, i9);
            return;
        }
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatusForUnity fFVoiceCallBackInterfaceVoiceStatusForUnity = mCallbackVoiceStatusForUntiy;
        if (fFVoiceCallBackInterfaceVoiceStatusForUnity != null) {
            fFVoiceCallBackInterfaceVoiceStatusForUnity.onSelfLowVoice(str, i9);
        }
    }

    public static void onVoiceStatus(java.lang.String str, java.lang.String str2, com.FF.voiceengine.VoiceStatus voiceStatus) {
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatus fFVoiceCallBackInterfaceVoiceStatus = mCallbackVoiceStatus;
        if (fFVoiceCallBackInterfaceVoiceStatus != null) {
            fFVoiceCallBackInterfaceVoiceStatus.onVoiceStatus(str, str2, voiceStatus);
            return;
        }
        com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatusForUnity fFVoiceCallBackInterfaceVoiceStatusForUnity = mCallbackVoiceStatusForUntiy;
        if (fFVoiceCallBackInterfaceVoiceStatusForUnity != null) {
            fFVoiceCallBackInterfaceVoiceStatusForUnity.onVoiceStatus(str, str2, new com.FF.voiceengine.FFVoiceStatusDataForUnity(voiceStatus.volumeLevel, voiceStatus.hasEcho, voiceStatus.hasHowl));
        }
    }
}
