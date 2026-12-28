package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class api {
    public static final int RTC_BGM_TO_MIC = 1;
    public static final int RTC_BGM_TO_SPEAKER = 0;
    public static java.lang.String m_strCallbackName;

    public static void SetCallback(com.FF.voiceengine.FFVoiceCallBackInterface fFVoiceCallBackInterface) {
        com.FF.voiceengine.IFFVoiceEventCallback.callBack = fFVoiceCallBackInterface;
    }

    public static native int SetFarendVolumeLevel(int i9, int i10);

    public static native int getBackgroundMusicVolume();

    public static native int getChannelUserList(java.lang.String str, int i9, boolean z9);

    public static native int getEffectVolume();

    public static native int getMicVolume();

    public static native boolean getMicrophoneMute();

    public static native java.lang.String getSdkInfo();

    public static native float getSoundtouchPitchSemiTones();

    public static native boolean getSpeakerMute();

    public static native boolean getUseMobileNetworkEnabled();

    public static native int getUserRole();

    public static native int getVolume();

    public static int init(java.lang.String str, java.lang.String str2, int i9, java.lang.String str3) {
        return init(str, str2, i9, str3, 0);
    }

    public static native int init(java.lang.String str, java.lang.String str2, int i9, java.lang.String str3, int i10);

    public static native boolean isBackgroundMusicPlaying();

    public static native boolean isInChannel(java.lang.String str);

    public static native boolean isInited();

    public static native boolean isJoined();

    public static native int joinAIChannel(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i9, boolean z9, java.lang.String str5);

    public static native int joinChannel(java.lang.String str, java.lang.String str2, int i9, boolean z9, boolean z10, java.lang.String str3);

    public static native int kickOtherFromChannel(java.lang.String str, java.lang.String str2, int i9);

    public static native int leaveChannelAll();

    public static native int leaveChannelMultiMode(java.lang.String str);

    public static native int pauseAllEffects();

    public static native int pauseBackgroundMusic();

    public static native int pauseChannel();

    public static native int pauseEffect(int i9);

    public static native int playBackgroundMusic(java.lang.String str, boolean z9);

    public static native int playEffect(java.lang.String str, int i9);

    public static native int releaseGrabMic(java.lang.String str);

    public static boolean releaseMicSync() {
        com.FF.voiceengine.AudioRecorder.OnAudioRecorderTmp(0);
        return true;
    }

    public static native int reportUserAudio(java.lang.String str, java.lang.String str2);

    public static native int requestGrabMic(java.lang.String str, int i9, boolean z9, java.lang.String str2);

    public static native int requestInviteMic(java.lang.String str, java.lang.String str2, java.lang.String str3);

    public static native int requestRestApi(java.lang.String str, java.lang.String str2);

    public static native int responseInviteMic(java.lang.String str, boolean z9, java.lang.String str2);

    public static native int resumeAllEffects();

    public static native int resumeBackgroundMusic();

    public static native int resumeChannel();

    public static native int resumeEffect(int i9);

    public static boolean resumeMicSync() {
        com.FF.voiceengine.AudioRecorder.OnAudioRecorderTmp(1);
        return true;
    }

    public static native int sendMessage(java.lang.String str, java.lang.String str2);

    public static native int setAudioEffectType(int i9);

    public static native void setAutoSendStatus(boolean z9);

    public static native int setBackgroundMusicVolume(int i9);

    public static native int setChannelAudioMode(int i9);

    public static native int setConfig(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4);

    public static native int setEffectVolume(int i9);

    public static native int setExitCommModeWhenHeadsetPlugin(boolean z9);

    public static native int setExternalSoundCardMode(boolean z9);

    public static native int setForceDisableAEC(boolean z9);

    public static native int setForceDisableAGC(boolean z9);

    public static native int setGrabMicOption(java.lang.String str, int i9, int i10, int i11, int i12);

    public static native int setHeadsetMonitorOn(boolean z9);

    public static native int setHeadsetMonitorOn(boolean z9, boolean z10);

    public static native int setInviteMicOption(java.lang.String str, int i9, int i10);

    public static native int setListenOtherVoice(java.lang.String str, boolean z9);

    public static native int setMagicVoiceEnable(boolean z9);

    public static native void setMicVolume(int i9);

    public static native void setMicrophoneMute(boolean z9);

    public static native int setOtherMicMute(java.lang.String str, boolean z9);

    public static native int setOtherSpeakerMute(java.lang.String str, boolean z9);

    public static native int setOutputToSpeaker(boolean z9);

    public static void setPcmCallbackEnable(com.FF.voiceengine.FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm, int i9) {
        com.FF.voiceengine.IFFVoiceEventCallback.mCallbackPcm = fFVoiceCallBackInterfacePcm;
        com.FF.voiceengine.NativeEngine.setPcmCallbackEnable(i9);
    }

    public static void setPcmCallbackEnableForUnity3D(com.FF.voiceengine.FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity, int i9) {
        com.FF.voiceengine.IFFVoiceEventCallback.mCallbackPcmForUntiy = fFVoiceCallBackInterfacePcmForUnity;
        com.FF.voiceengine.NativeEngine.setPcmCallbackEnable(i9);
    }

    public static native void setPlayingTimeMs(int i9);

    public static native void setRecordingTimeMs(int i9);

    public static native int setReleaseMicWhenMute(boolean z9);

    public static native int setReportInfo(int i9, java.lang.String str);

    public static native int setReverbEnabled(boolean z9);

    public static native int setSelfVolumeLevel(int i9);

    public static void setServerPingCallback(com.FF.voiceengine.FFVoiceCallBackInterfaceServerPing fFVoiceCallBackInterfaceServerPing) {
        com.FF.voiceengine.IFFVoiceServerPingCallback.mCallbackServerPing = fFVoiceCallBackInterfaceServerPing;
    }

    public static native void setServerRegion(int i9, java.lang.String str, boolean z9);

    public static native int setSoundtouchPitchSemiTones(float f9);

    public static native void setSpeakerMute(boolean z9);

    public static native void setToken(java.lang.String str);

    public static native void setUseMobileNetworkEnabled(boolean z9);

    public static native int setUserRole(int i9);

    public static native int setUserVolume(java.lang.String str, int i9);

    public static native int setVadCallbackEnabled(boolean z9);

    public static void setVoiceStatusCallback(com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatus fFVoiceCallBackInterfaceVoiceStatus, int i9, int i10, int i11) {
        com.FF.voiceengine.IFFVoiceStatusCallback.mCallbackVoiceStatus = fFVoiceCallBackInterfaceVoiceStatus;
        com.FF.voiceengine.NativeEngine.setVoiceStatusCallbacksCdTime(i9, i10, i11);
    }

    public static void setVoiceStatusCallbackForUnity3D(com.FF.voiceengine.FFVoiceCallBackInterfaceVoiceStatusForUnity fFVoiceCallBackInterfaceVoiceStatusForUnity, int i9, int i10, int i11) {
        com.FF.voiceengine.IFFVoiceStatusCallback.mCallbackVoiceStatusForUntiy = fFVoiceCallBackInterfaceVoiceStatusForUnity;
        com.FF.voiceengine.NativeEngine.setVoiceStatusCallbacksCdTime(i9, i10, i11);
    }

    public static native void setVolume(int i9);

    public static native int setWhiteUserList(java.lang.String str, java.lang.String str2);

    public static native int speakToChannel(java.lang.String str);

    public static native int startGrabMicAction(java.lang.String str, java.lang.String str2);

    public static native int startUploadContinuousAudio(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3);

    public static native int stopAllEffects();

    public static native int stopBackgroundMusic();

    public static native int stopEffect(int i9);

    public static native int stopGrabMicAction(java.lang.String str, java.lang.String str2);

    public static native int stopInviteMic();

    public static native int stopUploadContinuousAudio();

    public static native int unInit();
}
