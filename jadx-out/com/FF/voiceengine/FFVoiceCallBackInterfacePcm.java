package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface FFVoiceCallBackInterfacePcm {
    void onPcmDataMix(int i9, int i10, int i11, byte[] bArr);

    void onPcmDataRecord(int i9, int i10, int i11, byte[] bArr);

    void onPcmDataRemote(int i9, int i10, int i11, byte[] bArr);
}
