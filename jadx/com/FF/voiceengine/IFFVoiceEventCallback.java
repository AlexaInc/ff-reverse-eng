package com.FF.voiceengine;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class IFFVoiceEventCallback {
    public static FFVoiceCallBackInterface callBack;
    public static FFVoiceCallBackInterfacePcm mCallbackPcm;
    public static FFVoiceCallBackInterfacePcmForUnity mCallbackPcmForUntiy;

    public static void onBroadcast(int i5, String str, String str2, String str3, String str4) {
        FFVoiceCallBackInterface fFVoiceCallBackInterface = callBack;
        if (fFVoiceCallBackInterface != null) {
            fFVoiceCallBackInterface.onBroadcast(i5, str, str2, str3, str4);
        }
    }

    public static void onEvent(int i5, int i6, String str, String str2) {
        FFVoiceCallBackInterface fFVoiceCallBackInterface = callBack;
        if (fFVoiceCallBackInterface != null) {
            fFVoiceCallBackInterface.onEvent(i5, i6, str, str2);
        }
    }

    public static void onEventByte(int i5, int i6, String str, byte[] bArr) {
        if (callBack != null) {
            callBack.onEvent(i5, i6, str, new String(bArr));
        }
    }

    public static void onMemberChange(String str, String str2, boolean z5) {
        if (callBack != null) {
            try {
                JSONArray optJSONArray = new JSONObject(str2).optJSONArray("memchange");
                if (optJSONArray != null) {
                    int length = optJSONArray.length();
                    MemberChange[] memberChangeArr = new MemberChange[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        MemberChange memberChange = new MemberChange();
                        memberChangeArr[i5] = memberChange;
                        memberChange.userID = optJSONArray.optJSONObject(i5).optString("userid");
                        memberChangeArr[i5].isJoin = optJSONArray.optJSONObject(i5).optBoolean("isJoin");
                    }
                    callBack.onMemberChange(str, memberChangeArr, z5);
                }
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    public static void onPcmDataMix(int i5, int i6, int i7, byte[] bArr) {
        FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm = mCallbackPcm;
        if (fFVoiceCallBackInterfacePcm != null) {
            fFVoiceCallBackInterfacePcm.onPcmDataMix(i5, i6, i7, bArr);
            return;
        }
        FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity = mCallbackPcmForUntiy;
        if (fFVoiceCallBackInterfacePcmForUnity != null) {
            fFVoiceCallBackInterfacePcmForUnity.onPcmDataMix(i5, i6, i7, new FFVoicePcmDataForUnity(bArr));
        }
    }

    public static void onPcmDataRecord(int i5, int i6, int i7, byte[] bArr) {
        FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm = mCallbackPcm;
        if (fFVoiceCallBackInterfacePcm != null) {
            fFVoiceCallBackInterfacePcm.onPcmDataRecord(i5, i6, i7, bArr);
            return;
        }
        FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity = mCallbackPcmForUntiy;
        if (fFVoiceCallBackInterfacePcmForUnity != null) {
            fFVoiceCallBackInterfacePcmForUnity.onPcmDataRecord(i5, i6, i7, new FFVoicePcmDataForUnity(bArr));
        }
    }

    public static void onPcmDataRemote(int i5, int i6, int i7, byte[] bArr) {
        FFVoiceCallBackInterfacePcm fFVoiceCallBackInterfacePcm = mCallbackPcm;
        if (fFVoiceCallBackInterfacePcm != null) {
            fFVoiceCallBackInterfacePcm.onPcmDataRemote(i5, i6, i7, bArr);
            return;
        }
        FFVoiceCallBackInterfacePcmForUnity fFVoiceCallBackInterfacePcmForUnity = mCallbackPcmForUntiy;
        if (fFVoiceCallBackInterfacePcmForUnity != null) {
            fFVoiceCallBackInterfacePcmForUnity.onPcmDataRemote(i5, i6, i7, new FFVoicePcmDataForUnity(bArr));
        }
    }

    public static void onRequestRestAPI(int i5, int i6, String str, String str2) {
        FFVoiceCallBackInterface fFVoiceCallBackInterface = callBack;
        if (fFVoiceCallBackInterface != null) {
            fFVoiceCallBackInterface.onRequestRestAPI(i5, i6, str, str2);
        }
    }
}
