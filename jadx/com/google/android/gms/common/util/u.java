package com.google.android.gms.common.util;

import com.FF.voiceengine.FFVoiceConst;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class u {
    public static int a(int i5) {
        if (i5 == -1) {
            return -1;
        }
        return i5 / FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF;
    }
}
