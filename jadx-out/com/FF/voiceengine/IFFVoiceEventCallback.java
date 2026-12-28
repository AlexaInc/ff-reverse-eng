package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class IFFVoiceEventCallback {
    public static com.FF.voiceengine.FFVoiceCallBackInterface callBack;
    public static com.FF.voiceengine.FFVoiceCallBackInterfacePcm mCallbackPcm;
    public static com.FF.voiceengine.FFVoiceCallBackInterfacePcmForUnity mCallbackPcmForUntiy;

    public static void onBroadcast(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        com.FF.voiceengine.FFVoiceCallBackInterface fFVoiceCallBackInterface = callBack;
        if (fFVoiceCallBackInterface != null) {
            fFVoiceCallBackInterface.onBroadcast(i9, str, str2, str3, str4);
        }
    }

    public static void onEvent(int i9, int i10, java.lang.String str, java.lang.String str2) {
        com.FF.voiceengine.FFVoiceCallBackInterface fFVoiceCallBackInterface = callBack;
        if (fFVoiceCallBackInterface != null) {
            fFVoiceCallBackInterface.onEvent(i9, i10, str, str2);
        }
    }

    public static void onEventByte(int i9, int i10, java.lang.String str, byte[] bArr) {
        if (callBack != null) {
            callBack.onEvent(i9, i10, str, new java.lang.String(bArr));
        }
    }

    public static void onMemberChange(java.lang.String str, java.lang.String str2, boolean z9) {
        if (callBack != null) {
            try {
                org.json.JSONArray optJSONArray = new org.json.JSONObject(str2).optJSONArray("memchange");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    com.FF.voiceengine.MemberChange[] memberChangeArr = new com.FF.voiceengine.MemberChange[length];
                    for (int i9 = 0; i9 < length; i9++) {
                        com.FF.voiceengine.MemberChange memberChange = new com.FF.voiceengine.MemberChange();
                        memberChangeArr[i9] = memberChange;
                        memberChange.userID = optJSONArray.optJSONObject(i9).optString("userid");
                        memberChangeArr[i9].isJoin = optJSONArray.optJSONObject(i9).optBoolean("isJoin");
                    }
                    callBack.onMemberChange(str, memberChangeArr, z9);
                }
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    public static void onPcmDataMix(int i9, int i10, int i11, byte[] bArr) {
        com.FF.voiceengine.FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm = mCallbackPcm;
        if (fFVoiceCallBackInterfacePcm != null) {
            fFVoiceCallBackInterfacePcm.onPcmDataMix(i9, i10, i11, bArr);
            return;
        }
        com.FF.voiceengine.FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity = mCallbackPcmForUntiy;
        if (fFVoiceCallBackInterfacePcmForUnity != null) {
            fFVoiceCallBackInterfacePcmForUnity.onPcmDataMix(i9, i10, i11, new com.FF.voiceengine.FFVoicePcmDataForUnity(bArr));
        }
    }

    public static void onPcmDataRecord(int i9, int i10, int i11, byte[] bArr) {
        com.FF.voiceengine.FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm = mCallbackPcm;
        if (fFVoiceCallBackInterfacePcm != null) {
            fFVoiceCallBackInterfacePcm.onPcmDataRecord(i9, i10, i11, bArr);
            return;
        }
        com.FF.voiceengine.FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity = mCallbackPcmForUntiy;
        if (fFVoiceCallBackInterfacePcmForUnity != null) {
            fFVoiceCallBackInterfacePcmForUnity.onPcmDataRecord(i9, i10, i11, new com.FF.voiceengine.FFVoicePcmDataForUnity(bArr));
        }
    }

    public static void onPcmDataRemote(int i9, int i10, int i11, byte[] bArr) {
        com.FF.voiceengine.FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm = mCallbackPcm;
        if (fFVoiceCallBackInterfacePcm != null) {
            fFVoiceCallBackInterfacePcm.onPcmDataRemote(i9, i10, i11, bArr);
            return;
        }
        com.FF.voiceengine.FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity = mCallbackPcmForUntiy;
        if (fFVoiceCallBackInterfacePcmForUnity != null) {
            fFVoiceCallBackInterfacePcmForUnity.onPcmDataRemote(i9, i10, i11, new com.FF.voiceengine.FFVoicePcmDataForUnity(bArr));
        }
    }

    public static void onRequestRestAPI(int i9, int i10, java.lang.String str, java.lang.String str2) {
        com.FF.voiceengine.FFVoiceCallBackInterface fFVoiceCallBackInterface = callBack;
        if (fFVoiceCallBackInterface != null) {
            fFVoiceCallBackInterface.onRequestRestAPI(i9, i10, str, str2);
        }
    }
}
