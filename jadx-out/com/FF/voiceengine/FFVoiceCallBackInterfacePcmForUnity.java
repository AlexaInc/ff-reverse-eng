package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface FFVoiceCallBackInterfacePcmForUnity {
    void onPcmDataMix(int i9, int i10, int i11, com.FF.voiceengine.FFVoicePcmDataForUnity fFVoicePcmDataForUnity);

    void onPcmDataRecord(int i9, int i10, int i11, com.FF.voiceengine.FFVoicePcmDataForUnity fFVoicePcmDataForUnity);

    void onPcmDataRemote(int i9, int i10, int i11, com.FF.voiceengine.FFVoicePcmDataForUnity fFVoicePcmDataForUnity);
}
