package com.FF.voiceengine;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FFMagicVoiceEffectCallback implements com.FF.magicvoicemgr.IFFVoiceMagicVoiceEffectCallback {
    public void onMagicVoiceEffectSwitched(int i9, int i10) {
        android.util.Log.i("FFMagicVoiceEffectCallback", "prev:" + i9 + ", cur:" + i10);
        com.FF.voiceengine.NativeEngine.callbackMagicVoiceEffectSwitch(i9, i10);
    }
}
