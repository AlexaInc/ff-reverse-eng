package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public interface FFVoiceCallBackInterface {
    void onBroadcast(int i9, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4);

    void onEvent(int i9, int i10, java.lang.String str, java.lang.Object obj);

    void onMemberChange(java.lang.String str, com.FF.voiceengine.MemberChange[] memberChangeArr, boolean z9);

    void onRequestRestAPI(int i9, int i10, java.lang.String str, java.lang.String str2);
}
