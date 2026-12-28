package com.FF.voiceengine;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface FFVoiceCallBackInterfacePcm {
    void onPcmDataMix(int i5, int i6, int i7, byte[] bArr);

    void onPcmDataRecord(int i5, int i6, int i7, byte[] bArr);

    void onPcmDataRemote(int i5, int i6, int i7, byte[] bArr);
}
