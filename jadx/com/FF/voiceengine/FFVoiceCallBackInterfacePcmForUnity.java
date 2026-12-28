package com.FF.voiceengine;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface FFVoiceCallBackInterfacePcmForUnity {
    void onPcmDataMix(int i5, int i6, int i7, FFVoicePcmDataForUnity fFVoicePcmDataForUnity);

    void onPcmDataRecord(int i5, int i6, int i7, FFVoicePcmDataForUnity fFVoicePcmDataForUnity);

    void onPcmDataRemote(int i5, int i6, int i7, FFVoicePcmDataForUnity fFVoicePcmDataForUnity);
}
