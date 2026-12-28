package com.FF.voiceengine;

import android.util.Log;
import com.FF.magicvoicemgr.IFFVoiceMagicVoiceEffectCallback;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFMagicVoiceEffectCallback implements IFFVoiceMagicVoiceEffectCallback {
    public void onMagicVoiceEffectSwitched(int i5, int i6) {
        Log.i("FFMagicVoiceEffectCallback", "prev:" + i5 + ", cur:" + i6);
        NativeEngine.callbackMagicVoiceEffectSwitch(i5, i6);
    }
}
