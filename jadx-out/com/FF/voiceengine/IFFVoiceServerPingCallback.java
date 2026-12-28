package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class IFFVoiceServerPingCallback {
    public static com.FF.voiceengine.FFVoiceCallBackInterfaceServerPing mCallbackServerPing;

    public static void onGetServerPingComplete(java.lang.String str) {
        com.FF.voiceengine.FFVoiceCallBackInterfaceServerPing fFVoiceCallBackInterfaceServerPing = mCallbackServerPing;
        if (fFVoiceCallBackInterfaceServerPing != null) {
            fFVoiceCallBackInterfaceServerPing.onGetServerPingComplete(str);
        }
    }
}
