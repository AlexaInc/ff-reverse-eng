package com.FF.voiceengine;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class api {
    public static final int RTC_BGM_TO_MIC = 1;
    public static final int RTC_BGM_TO_SPEAKER = 0;
    public static String m_strCallbackName;

    public static void SetCallback(FFVoiceCallBackInterface fFVoiceCallBackInterface) {
        IFFVoiceEventCallback.callBack = fFVoiceCallBackInterface;
    }

    public static native int SetFarendVolumeLevel(int i5, int i6);

    public static native int getBackgroundMusicVolume();

    public static native int getChannelUserList(String str, int i5, boolean z5);

    public static native int getEffectVolume();

    public static native int getMicVolume();

    public static native boolean getMicrophoneMute();

    public static native String getSdkInfo();

    public static native float getSoundtouchPitchSemiTones();

    public static native boolean getSpeakerMute();

    public static native boolean getUseMobileNetworkEnabled();

    public static native int getUserRole();

    public static native int getVolume();

    public static int init(String str, String str2, int i5, String str3) {
        return init(str, str2, i5, str3, 0);
    }

    public static native int init(String str, String str2, int i5, String str3, int i6);

    public static native boolean isBackgroundMusicPlaying();

    public static native boolean isInChannel(String str);

    public static native boolean isInited();

    public static native boolean isJoined();

    public static native int joinAIChannel(String str, String str2, String str3, String str4, int i5, boolean z5, String str5);

    public static native int joinChannel(String str, String str2, int i5, boolean z5, boolean z6, String str3);

    public static native int kickOtherFromChannel(String str, String str2, int i5);

    public static native int leaveChannelAll();

    public static native int leaveChannelMultiMode(String str);

    public static native int pauseAllEffects();

    public static native int pauseBackgroundMusic();

    public static native int pauseChannel();

    public static native int pauseEffect(int i5);

    public static native int playBackgroundMusic(String str, boolean z5);

    public static native int playEffect(String str, int i5);

    public static native int releaseGrabMic(String str);

    public static boolean releaseMicSync() {
        AudioRecorder.OnAudioRecorderTmp(0);
        return true;
    }

    public static native int reportUserAudio(String str, String str2);

    public static native int requestGrabMic(String str, int i5, boolean z5, String str2);

    public static native int requestInviteMic(String str, String str2, String str3);

    public static native int requestRestApi(String str, String str2);

    public static native int responseInviteMic(String str, boolean z5, String str2);

    public static native int resumeAllEffects();

    public static native int resumeBackgroundMusic();

    public static native int resumeChannel();

    public static native int resumeEffect(int i5);

    public static boolean resumeMicSync() {
        AudioRecorder.OnAudioRecorderTmp(1);
        return true;
    }

    public static native int sendMessage(String str, String str2);

    public static native int setAudioEffectType(int i5);

    public static native void setAutoSendStatus(boolean z5);

    public static native int setBackgroundMusicVolume(int i5);

    public static native int setChannelAudioMode(int i5);

    public static native int setConfig(String str, String str2, String str3, String str4);

    public static native int setEffectVolume(int i5);

    public static native int setExitCommModeWhenHeadsetPlugin(boolean z5);

    public static native int setExternalSoundCardMode(boolean z5);

    public static native int setForceDisableAEC(boolean z5);

    public static native int setForceDisableAGC(boolean z5);

    public static native int setGrabMicOption(String str, int i5, int i6, int i7, int i8);

    public static native int setHeadsetMonitorOn(boolean z5);

    public static native int setHeadsetMonitorOn(boolean z5, boolean z6);

    public static native int setInviteMicOption(String str, int i5, int i6);

    public static native int setListenOtherVoice(String str, boolean z5);

    public static native int setMagicVoiceEnable(boolean z5);

    public static native void setMicVolume(int i5);

    public static native void setMicrophoneMute(boolean z5);

    public static native int setOtherMicMute(String str, boolean z5);

    public static native int setOtherSpeakerMute(String str, boolean z5);

    public static native int setOutputToSpeaker(boolean z5);

    public static void setPcmCallbackEnable(FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm, int i5) {
        IFFVoiceEventCallback.mCallbackPcm = fFVoiceCallBackInterfacePcm;
        NativeEngine.setPcmCallbackEnable(i5);
    }

    public static void setPcmCallbackEnableForUnity3D(FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity, int i5) {
        IFFVoiceEventCallback.mCallbackPcmForUntiy = fFVoiceCallBackInterfacePcmForUnity;
        NativeEngine.setPcmCallbackEnable(i5);
    }

    public static native void setPlayingTimeMs(int i5);

    public static native void setRecordingTimeMs(int i5);

    public static native int setReleaseMicWhenMute(boolean z5);

    public static native int setReportInfo(int i5, String str);

    public static native int setReverbEnabled(boolean z5);

    public static native int setSelfVolumeLevel(int i5);

    public static void setServerPingCallback(FFVoiceCallBackInterfaceServerPing fFVoiceCallBackInterfaceServerPing) {
        IFFVoiceServerPingCallback.mCallbackServerPing = fFVoiceCallBackInterfaceServerPing;
    }

    public static native void setServerRegion(int i5, String str, boolean z5);

    public static native int setSoundtouchPitchSemiTones(float f5);

    public static native void setSpeakerMute(boolean z5);

    public static native void setToken(String str);

    public static native void setUseMobileNetworkEnabled(boolean z5);

    public static native int setUserRole(int i5);

    public static native int setUserVolume(String str, int i5);

    public static native int setVadCallbackEnabled(boolean z5);

    public static void setVoiceStatusCallback(FFVoiceCallBackInterfaceVoiceStatus fFVoiceCallBackInterfaceVoiceStatus, int i5, int i6, int i7) {
        IFFVoiceStatusCallback.mCallbackVoiceStatus = fFVoiceCallBackInterfaceVoiceStatus;
        NativeEngine.setVoiceStatusCallbacksCdTime(i5, i6, i7);
    }

    public static void setVoiceStatusCallbackForUnity3D(FFVoiceCallBackInterfaceVoiceStatusForUnity fFVoiceCallBackInterfaceVoiceStatusForUnity, int i5, int i6, int i7) {
        IFFVoiceStatusCallback.mCallbackVoiceStatusForUntiy = fFVoiceCallBackInterfaceVoiceStatusForUnity;
        NativeEngine.setVoiceStatusCallbacksCdTime(i5, i6, i7);
    }

    public static native void setVolume(int i5);

    public static native int setWhiteUserList(String str, String str2);

    public static native int speakToChannel(String str);

    public static native int startGrabMicAction(String str, String str2);

    public static native int startUploadContinuousAudio(int i5, String str, String str2, String str3);

    public static native int stopAllEffects();

    public static native int stopBackgroundMusic();

    public static native int stopEffect(int i5);

    public static native int stopGrabMicAction(String str, String str2);

    public static native int stopInviteMic();

    public static native int stopUploadContinuousAudio();

    public static native int unInit();
}
