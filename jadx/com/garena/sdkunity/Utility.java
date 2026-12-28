package com.garena.sdkunity;

import com.beetalk.sdk.C0755s;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Utility {
    public static C0755s.i getProvider(int i5) {
        if (i5 == 1) {
            return C0755s.i.GARENA;
        }
        if (i5 == 8) {
            return C0755s.i.GOOGLE;
        }
        if (i5 == 11) {
            return C0755s.i.TWITTER;
        }
        if (i5 == 13) {
            return C0755s.i.EMAIL;
        }
        if (i5 == 3) {
            return C0755s.i.FACEBOOK;
        }
        if (i5 == 4) {
            return C0755s.i.GUEST;
        }
        if (i5 != 5) {
            return null;
        }
        return C0755s.i.VK;
    }
}
