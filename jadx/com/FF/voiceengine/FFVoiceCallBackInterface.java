package com.FF.voiceengine;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface FFVoiceCallBackInterface {
    void onBroadcast(int i5, String str, String str2, String str3, String str4);

    void onEvent(int i5, int i6, String str, Object obj);

    void onMemberChange(String str, MemberChange[] memberChangeArr, boolean z5);

    void onRequestRestAPI(int i5, int i6, String str, String str2);
}
